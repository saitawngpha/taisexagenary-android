package com.saitawngpha.taisexagenary.domain.model

import java.time.LocalDate

/**
 * The sexagenary term of a single **day**. Unlike the year, the day count is
 * continuous — it never resets at new year, month, or any boundary (this is the
 * oldest use of the cycle, naming days on Shang oracle bones). The stem/branch
 * come from the Julian Day Number, calibrated so `+9 / +1 / +49` land 甲子 (kap-chai)
 * on a jiǎ-zǐ day.
 */
data class SexagenaryDay(
    /** Julian Day Number for the (proleptic) Gregorian date, at noon. */
    val julianDayNumber: Int,
) : SexagenaryTerm {

    override val stem: HeavenlyStem get() = HeavenlyStem.at(julianDayNumber + 9)
    override val branch: EarthlyBranch get() = EarthlyBranch.at(julianDayNumber + 1)

    override val cyclePosition: Int get() = (((julianDayNumber + 49) % 60) + 60) % 60

    companion object {
        /** Build from Gregorian year/month/day. */
        fun of(year: Int, month: Int, day: Int): SexagenaryDay =
            SexagenaryDay(julianDayNumber(year, month, day))

        /** Build from a [LocalDate], read on the (proleptic) Gregorian calendar. */
        fun of(date: LocalDate): SexagenaryDay =
            of(date.year, date.monthValue, date.dayOfMonth)

        /** Fliegel–Van Flandern conversion of a Gregorian date to its JDN (integer math). */
        fun julianDayNumber(year: Int, month: Int, day: Int): Int {
            val a = (14 - month) / 12
            val y = year + 4800 - a
            val m = month + 12 * a - 3
            return day + (153 * m + 2) / 5 + 365 * y + y / 4 - y / 100 + y / 400 - 32045
        }
    }
}
