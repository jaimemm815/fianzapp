package com.example.fianzapp.domain

import java.security.SecureRandom
import kotlin.random.Random
import kotlin.random.asKotlinRandom

/*
 * A6: the code that joins the landlord to the lease. The tenant's phone creates it, and it is the
 * id of the lease's document in Firestore. The tenant gives it to the landlord, who types it.
 * Pure Kotlin, so it is tested without Android.
 */

const val LEASE_CODE_LENGTH = 8

/** No 0/O or 1/I, so a code read aloud or copied by hand is not mistyped. */
private const val LEASE_CODE_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"

/** A new random code, such as "K7QM4XTB". SecureRandom, so a code cannot be guessed from another. */
fun newLeaseCode(random: Random = SecureRandom().asKotlinRandom()): String =
    (1..LEASE_CODE_LENGTH)
        .map { LEASE_CODE_ALPHABET[random.nextInt(LEASE_CODE_ALPHABET.length)] }
        .joinToString("")

/**
 * The code that the landlord typed, cleaned up: lower case, spaces and the dash are accepted.
 * Returns null when it cannot be a code, so nothing is sent to Firestore.
 */
fun parseLeaseCode(input: String): String? {
    val code = input.uppercase().filter { !it.isWhitespace() && it != '-' }
    return code.takeIf { it.length == LEASE_CODE_LENGTH && it.all { c -> c in LEASE_CODE_ALPHABET } }
}

/** How a code is shown: "K7QM-4XTB". */
fun formatLeaseCode(code: String): String = code.chunked(LEASE_CODE_LENGTH / 2).joinToString("-")
