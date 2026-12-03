package com.example.fianzapp.ui.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fianzapp.R
import com.example.fianzapp.domain.formatLeaseCode

/** A6, tenant: creates the lease's code once, then shows it to give to the landlord. */
@Composable
fun TenantLeaseCode(code: String?, viewModel: LeaseLinkViewModel, modifier: Modifier = Modifier) {
    val busy by viewModel.busy.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        if (code == null) {
            Text(stringResource(R.string.lease_code_create_text), style = MaterialTheme.typography.bodySmall)
            Button(onClick = viewModel::createLease, enabled = !busy, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.lease_code_create))
            }
        } else {
            Text(stringResource(R.string.lease_code_label), style = MaterialTheme.typography.labelLarge)
            Text(
                formatLeaseCode(code),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(stringResource(R.string.lease_code_give), style = MaterialTheme.typography.bodySmall)
        }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }
    }
}

/** A6, landlord: types the code the tenant gave them to join the lease. */
@Composable
fun JoinLeaseForm(viewModel: LeaseLinkViewModel, modifier: Modifier = Modifier) {
    var typed by rememberSaveable { mutableStateOf("") }
    val busy by viewModel.busy.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(stringResource(R.string.lease_join_title), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(R.string.lease_join_text), style = MaterialTheme.typography.bodySmall)
        OutlinedTextField(
            value = typed,
            onValueChange = { typed = it },
            label = { Text(stringResource(R.string.lease_code_label)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters),
            modifier = Modifier.fillMaxWidth()
        )
        error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }
        Button(
            onClick = { viewModel.join(typed) },
            enabled = typed.isNotBlank() && !busy,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.lease_join)) }
    }
}
