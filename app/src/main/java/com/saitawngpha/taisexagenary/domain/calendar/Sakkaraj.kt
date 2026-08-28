package com.saitawngpha.taisexagenary.domain.calendar

import com.saitawngpha.taisexagenary.core.floorDiv
import com.saitawngpha.taisexagenary.core.mod
import kotlin.math.roundToInt

/**
 * **Chula Sakarat** (Thet Kayit / Sakkaraj) era machinery. Faithful Kotlin port
 * of `sakkaraj.py`: era conversions, the Myanmar current-era Thingyan / watat
 * algorithm (cool-emerald), and the Thai-line avoman / kammacabala integers.
 */
object Sakkaraj {
    const val SY = 1577917828.0 / 4320000.0 // mean sidereal year
    const val LM = 1577917828.0 / 53433336.0 // mean synodic month
    const val MO = 1954168.050623 // Myanmar year 0 start (JD)
    const val SE3 = 1312 // 3rd (current) era begins ME 1312
    const val THIRD_ERA_FESTIVAL = 2.169918982
    const val OLD_FESTIVAL = 2.1675

    private fun pairLess(a: Int, b: Int, ca: Int, cb: Int) = a < ca || (a == ca && b < cb)

    fun csYear(adYear: Int, month: Int, day: Int): Int =
        if (pairLess(month, day, 4, 14)) adYear - 639 else adYear - 638

    data class Eras(
        val cs: Int, val ad: Int, val beBurma: Int, val beThai: Int,
        val sakaMaha: Int, val anjana: Int,
    )

    fun eras(adYear: Int, month: Int, day: Int): Eras {
        val cs = csYear(adYear, month, day)
        return Eras(cs, adYear, cs + 1182, cs + 1181, cs + 560, cs + 1129)
    }

    data class Thingyan(
        val jaJD: Double, val jkJD: Double,
        val akyaDay: Int, val atatDay: Int, val newYearDay: Int,
    )

    fun thingyan(my: Int): Thingyan {
        val ja = SY * my + MO
        val festival = if (my >= SE3) THIRD_ERA_FESTIVAL else OLD_FESTIVAL
        val jk = ja - festival
        val atat = ja.roundToInt()
        val akya = jk.roundToInt()
        return Thingyan(ja, jk, akya, atat, atat + 1)
    }

    fun excessDays(my: Int): Double =
        (SY * (my + 3739)) % LM // truncated remainder, matches Swift .truncatingRemainder

    data class Watat(
        val edRaw: Double, val ed: Double, val thresholdTW: Double, val isWatat: Boolean,
    )

    fun isWatat(my: Int): Watat {
        val ed = excessDays(my)
        val nm = (if (my >= SE3) 8 else 4).toDouble()
        val ta = (12 - nm) * (SY / 12 - LM)
        val tw = LM - nm * (SY / 12 - LM)
        val adj = if (ed < ta) ed + LM else ed
        return Watat(ed, adj, tw, adj >= tw)
    }

    fun secondWasooFullMoon(my: Int, ed: Double): Int {
        val wo = if (my >= SE3) -0.5 else -1.0
        return (SY * my + MO - ed + 4.5 * LM + wo).roundToInt()
    }

    /** "common (354)" / "little watat (384)" / "big watat (385)". */
    fun watatType(my: Int): Pair<String, Int?> {
        val info = isWatat(my)
        if (!info.isWatat) return "common (354)" to null
        val w = secondWasooFullMoon(my, info.ed)
        var prev = my - 1
        while (!isWatat(prev).isWatat) prev -= 1
        val wPrev = secondWasooFullMoon(prev, isWatat(prev).ed)
        val rem = (w - wPrev).mod(354)
        return (if (rem == 31) "big watat (385)" else "little watat (384)") to w
    }

    data class ThaiIntegers(
        val ahargana: Int, val remainder: Int, val kammacabala: Int,
        val avoman: Int, val solarLeap: Boolean,
    )

    fun thaiNewYearIntegers(cs: Int): ThaiIntegers {
        val n = cs * 292207 + 373
        val q = n.floorDiv(800)
        val r = n.mod(800)
        val h0 = q + 1
        val a0 = (h0 * 11 + 650).mod(692)
        val kamma = 800 - r
        return ThaiIntegers(h0, r, kamma, a0, kamma <= 207)
    }

    data class Ymd(val year: Int, val month: Int, val day: Int)

    /** Convert a Julian Day Number back to a Gregorian date (year, month, day). */
    fun gregorian(fromJDN: Int): Ymd {
        var j = fromJDN - 1721119
        val y0 = (4 * j - 1).floorDiv(146097)
        j = 4 * j - 1 - 146097 * y0
        var dd = j.floorDiv(4)
        val j2 = (4 * dd + 3).floorDiv(1461)
        dd = 4 * dd + 3 - 1461 * j2
        dd = (dd + 4).floorDiv(4)
        val m0 = (5 * dd - 3).floorDiv(153)
        dd = 5 * dd - 3 - 153 * m0
        dd = (dd + 5).floorDiv(5)
        var year = 100 * y0 + j2
        var month = m0
        if (month < 10) month += 3 else { month -= 9; year += 1 }
        return Ymd(year, month, dd)
    }
}
