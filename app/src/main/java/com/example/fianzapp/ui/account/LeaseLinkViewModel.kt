package com.example.fianzapp.ui.account

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.fianzapp.R
import com.example.fianzapp.data.SettingsRepository
import com.example.fianzapp.data.remote.LANDLORD_UID
import com.example.fianzapp.data.remote.LEASES
import com.example.fianzapp.data.remote.TENANT_UID
import com.example.fianzapp.data.remote.isFirebaseConfigured
import com.example.fianzapp.domain.newLeaseCode
import com.example.fianzapp.domain.parseLeaseCode
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * A6: links the tenant and the landlord to one lease from the app, with no console.
 * The tenant creates the lease and gets a code; the landlord types the code to join.
 * firestore.rules lets each person write only their own uid.
 */
class LeaseLinkViewModel(application: Application) : AndroidViewModel(application) {

    private val settings = SettingsRepository(application)
    private val configured = isFirebaseConfigured(application)

    val tenantCode: StateFlow<String?> =
        settings.tenantLeaseCode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    val landlordCode: StateFlow<String?> =
        settings.landlordLeaseCode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _busy = MutableStateFlow(false)
    val busy: StateFlow<Boolean> = _busy.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private fun uid(): String? = if (configured) FirebaseAuth.getInstance().currentUser?.uid else null

    /** Tenant: creates leases/{code} with their own uid and no landlord yet. Only once per phone. */
    fun createLease() {
        val uid = uid() ?: return
        viewModelScope.launch {
            if (settings.tenantLeaseCode.first() != null) return@launch
            val code = newLeaseCode()
            _busy.value = true
            _error.value = null
            FirebaseFirestore.getInstance().collection(LEASES).document(code)
                .set(mapOf(TENANT_UID to uid, LANDLORD_UID to ""))
                .addOnSuccessListener { saved { settings.setTenantLeaseCode(code) } }
                .addOnFailureListener { failed(it.message ?: it.javaClass.simpleName) }
        }
    }

    /** Landlord: writes their own uid in the lease whose code they typed. */
    fun join(typed: String) {
        val uid = uid() ?: return
        val code = parseLeaseCode(typed)
        if (code == null) {
            _error.value = getApplication<Application>().getString(R.string.lease_code_invalid)
            return
        }
        _busy.value = true
        _error.value = null
        val lease = FirebaseFirestore.getInstance().collection(LEASES).document(code)
        lease.update(LANDLORD_UID, uid)
            .addOnSuccessListener { saved { settings.setLandlordLeaseCode(code) } }
            .addOnFailureListener {
                // Awkward case: this account joined before (for example, before reinstalling). The rules
                // refuse a second write, but they let the landlord read the lease, so check that.
                lease.get()
                    .addOnSuccessListener { snapshot ->
                        if (snapshot.getString(LANDLORD_UID) == uid) {
                            saved { settings.setLandlordLeaseCode(code) }
                        } else {
                            failed(getApplication<Application>().getString(R.string.lease_code_refused))
                        }
                    }
                    // A wrong code, or a lease that already has another landlord: the rules refuse both.
                    .addOnFailureListener { failed(getApplication<Application>().getString(R.string.lease_code_refused)) }
            }
    }

    private fun saved(save: suspend () -> Unit) {
        viewModelScope.launch {
            save()
            _busy.value = false
        }
    }

    private fun failed(message: String) {
        _busy.value = false
        _error.value = message
    }
}
