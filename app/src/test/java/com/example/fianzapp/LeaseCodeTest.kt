package com.example.fianzapp

import com.example.fianzapp.domain.LEASE_CODE_LENGTH
import com.example.fianzapp.domain.formatLeaseCode
import com.example.fianzapp.domain.newLeaseCode
import com.example.fianzapp.domain.parseLeaseCode
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LeaseCodeTest {

    @Test
    fun newCodeHasEightCharactersThatParseBack() {
        repeat(200) {
            val code = newLeaseCode()
            assertEquals(LEASE_CODE_LENGTH, code.length)
            assertEquals(code, parseLeaseCode(code))
        }
    }

    @Test
    fun twoCodesAreDifferent() {
        assertNotEquals(newLeaseCode(Random(1)), newLeaseCode(Random(2)))
    }

    @Test
    fun typedCodeAcceptsLowerCaseSpacesAndTheDash() {
        assertEquals("K7QM4XTB", parseLeaseCode(" k7qm-4xtb "))
        assertEquals("K7QM4XTB", parseLeaseCode("K7QM 4XTB"))
    }

    // Awkward cases: a code that is too short or too long, empty, or with a letter that is never used.
    @Test
    fun wrongCodesAreRefused() {
        assertNull(parseLeaseCode(""))
        assertNull(parseLeaseCode("K7QM4XT"))
        assertNull(parseLeaseCode("K7QM4XTBB"))
        assertNull(parseLeaseCode("K7QM4XT0"))
        assertNull(parseLeaseCode("K7QM4XTI"))
        assertNull(parseLeaseCode("K7QM4XT!"))
    }

    @Test
    fun codeIsShownInTwoHalves() {
        assertEquals("K7QM-4XTB", formatLeaseCode("K7QM4XTB"))
    }
}
