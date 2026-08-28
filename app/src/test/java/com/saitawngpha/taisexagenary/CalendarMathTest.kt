package com.saitawngpha.taisexagenary

import com.saitawngpha.taisexagenary.domain.calendar.LakJeng
import com.saitawngpha.taisexagenary.domain.calendar.LakNi
import com.saitawngpha.taisexagenary.domain.calendar.MyanmarCalendar
import com.saitawngpha.taisexagenary.domain.calendar.Sakkaraj
import com.saitawngpha.taisexagenary.domain.calendar.ShanDate
import com.saitawngpha.taisexagenary.domain.model.SexagenaryDay
import com.saitawngpha.taisexagenary.domain.model.SexagenaryYear
import com.saitawngpha.taisexagenary.domain.model.taiName
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies the Kotlin port reproduces the anchors the iOS app was validated
 * against (see TaiSexagenary/AGENTS.md). One drift here means the whole cycle
 * is off, so these are the load-bearing tests.
 */
class CalendarMathTest {

    @Test
    fun `year 2026 is rai-sanga, Fire Horse, position 43`() {
        val y = SexagenaryYear(2026)
        assertEquals("rai-sanga", y.taiName)
        assertEquals("丙", y.stem.chinese)
        assertEquals("午", y.branch.chinese)
        assertEquals("Fire", y.stem.element.englishName)
        assertEquals("Horse", y.branch.animal)
        assertEquals(43, y.cyclePosition + 1)
        assertEquals(1388, y.chulaSakaratYear)
        assertEquals("atthasok", y.sokName)
    }

    @Test
    fun `day 2026-08-23 is kat-sai, Earth Snake, position 6`() {
        val d = SexagenaryDay.of(2026, 8, 23)
        assertEquals("kat-sai", d.taiName)
        assertEquals("己", d.stem.chinese)
        assertEquals("巳", d.branch.chinese)
        assertEquals("Earth", d.stem.element.englishName)
        assertEquals("Snake", d.branch.animal)
        assertEquals(6, d.cyclePosition + 1)
        assertEquals(2461276, d.julianDayNumber)
    }

    @Test
    fun `Lak-Ni 2026-08-23 reproduces Me-Pi and day cycle`() {
        val jdn = SexagenaryDay.julianDayNumber(2026, 8, 23)
        val mePi = LakNi.mePiYear(2026)
        assertEquals(54, mePi.position)
        assertEquals("Khutchi", mePi.name)
        assertEquals(14, mePi.cycle)

        val day = LakNi.daySexagenary(jdn)
        assertEquals(5, day.index)
        assertEquals("Kut-Sai", day.name)
    }

    @Test
    fun `Lak Jeng T=2115 reproduces ahargana and day term`() {
        val r = LakJeng.calculate(2115)
        assertEquals(772166, r.a)
        assertEquals(28, r.index)
        assertEquals("Tao-Si", "${r.mother}-${r.child}")
        assertEquals("Tuesday", r.weekday)
    }

    @Test
    fun `Sakkaraj 2026-08-23 reproduces eras and Thai integers`() {
        val e = Sakkaraj.eras(2026, 8, 23)
        assertEquals(1388, e.cs)
        assertEquals(2570, e.beBurma)
        assertEquals(2569, e.beThai)
        assertEquals(1948, e.sakaMaha)
        assertEquals(2517, e.anjana)

        val th = Sakkaraj.thaiNewYearIntegers(1388)
        assertEquals(506980, th.ahargana)
        assertEquals(311, th.kammacabala)
        assertEquals(602, th.avoman)
    }

    @Test
    fun `Tai New Year 2120 began 20 Nov 2025 as a big watat`() {
        // CS 1388 is a big watat (385 days).
        val md = MyanmarCalendar.from(2026, 8, 24)
        assertEquals(1388, md.myanmarYear)
        assertEquals(2, md.yearType) // big watat
        assertEquals(2120, ShanDate.shanYear(md))

        val beginJdn = ShanDate.taiNewYearJDN(2120)
        assertTrue(beginJdn != null)
        val g = Sakkaraj.gregorian(fromJDN = beginJdn!!)
        assertEquals(2025, g.year)
        assertEquals(11, g.month)
        assertEquals(20, g.day)
    }
}
