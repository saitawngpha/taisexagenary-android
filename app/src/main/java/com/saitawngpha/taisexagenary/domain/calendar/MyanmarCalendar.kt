package com.saitawngpha.taisexagenary.domain.calendar

import com.saitawngpha.taisexagenary.core.mod
import com.saitawngpha.taisexagenary.domain.model.SexagenaryDay

/**
 * Julian-Day-Number → Myanmar lunisolar date, using Yan Naing Aye's algorithm
 * on the current-era constants already defined in [Sakkaraj]. This is what the
 * Tai/Shan month count is built on (the Shan calendar rides the Myanmar months).
 */
object MyanmarCalendar {
    data class MDate(
        val myanmarYear: Int,
        val yearType: Int, // 0 common, 1 little watat, 2 big watat
        val monthType: Int, // 0 normal, 1 late (second) month
        val month: Int,
        val monthDay: Int, // 1…30
        val moonPhase: Int, // 0 waxing … 3 new
        val fortnightDay: Int, // 1…15
        val monthLength: Int,
    )

    /** (watat flag, full moon of 2nd Waso as a JDN). Reuses [Sakkaraj]'s machinery. */
    private fun watat(my: Int): Pair<Int, Int> {
        val w = Sakkaraj.isWatat(my)
        val fm = if (w.isWatat) Sakkaraj.secondWasooFullMoon(my, w.ed) else 0
        return (if (w.isWatat) 1 else 0) to fm
    }

    private data class YearCheck(val yearType: Int, val tagu1: Int, val fullMoon: Int)

    private fun checkYear(my: Int): YearCheck {
        val y1 = watat(my)
        var yearType = y1.first
        var yd = 0
        var y2 = y1
        do {
            yd += 1
            y2 = watat(my - yd)
        } while (y2.first == 0 && yd < 3)

        val fullMoon: Int
        if (yearType != 0) {
            val nd = (y1.second - y2.second).mod(354)
            yearType = nd / 31 + 1
            fullMoon = y1.second
        } else {
            fullMoon = y2.second + 354 * yd
        }
        val tagu1 = y2.second + 354 * yd - 102
        return YearCheck(yearType, tagu1, fullMoon)
    }

    fun from(jdn: Int): MDate {
        val my = ((jdn - 0.5 - Sakkaraj.MO) / Sakkaraj.SY).toInt()
        val yo = checkYear(my)
        var dd = jdn - yo.tagu1 + 1
        val b = yo.yearType / 2
        val c = if (yo.yearType == 0) 1 else 0
        val yearLength = 354 + (1 - c) * 30 + b
        val monthType = (dd - 1) / yearLength
        dd -= monthType * yearLength
        val a = (dd + 423) / 512
        var month = ((dd - b * a + c * a * 30 + 29.26) / 29.544).toInt()
        val e = (month + 12) / 16
        val f = (month + 11) / 16
        val monthDay = dd - (29.544 * month - 29.26).toInt() - b * e + c * f * 30
        month = month + f * 3 - e * 4 + 12 * monthType
        var monthLength = 30 - month % 2
        if (month == 3) monthLength += b // Nayon gains a day in a big watat
        val moonPhase = (monthDay + 1) / 16 + monthDay / 16 + monthDay / monthLength
        val fortnightDay = monthDay - 15 * (monthDay / 16)
        return MDate(my, yo.yearType, monthType, month, monthDay, moonPhase, fortnightDay, monthLength)
    }

    fun from(year: Int, month: Int, day: Int): MDate =
        from(SexagenaryDay.julianDayNumber(year, month, day))

    /** Days in a Myanmar/CS year by its type: common 354, little watat 384, big watat 385. */
    fun yearLength(type: Int): Int = when (type) {
        2 -> 385
        1 -> 384
        else -> 354
    }

    /** Human label for a year type, using month/day counts. */
    fun yearTypeName(type: Int): String = when (type) {
        2 -> "big watat — 13 months +1 day"
        1 -> "little watat — 13 months"
        else -> "common — 12 months"
    }
}
