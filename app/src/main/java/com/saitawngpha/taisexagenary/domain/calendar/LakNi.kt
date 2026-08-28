package com.saitawngpha.taisexagenary.domain.calendar

import com.saitawngpha.taisexagenary.core.floorDiv
import com.saitawngpha.taisexagenary.core.mod
import kotlin.math.PI
import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Tai Ahom **Lak-Ni** calendar. Faithful Kotlin port of `lak_ni.py`:
 * the folk Me-Pi 60-year name cycle (anchored 1193 CE = Sukaphaa's birth),
 * the pan-Tai structural year, the Sakkaraj era, the shared 60-day cycle,
 * and a Myanmar-style lunar phase from Meeus' true-new-moon series.
 */
object LakNi {
    val mothersTai = listOf(
        "Kra (Kha)", "Lup", "Hut (Hot)", "Muang (Mvng)", "Puek",
        "Kut", "Koat (Kwat)", "Hong (Hvng)", "Tao (Thao)", "Ka (Kap)",
    )
    val sonsTai = listOf(
        "Jai (rat)", "Ngok/Pao (ox)", "Khan/Yee (tiger)", "Mao (hare)",
        "Si (naga/dragon)", "Sai (snake)", "Singa/Nga (horse)", "Met (goat)",
        "Saan (monkey)", "Rao/Hao (cock)", "Set/Sed (dog)", "Kai (pig)",
    )

    /** index 0 = Sunday … 6 = Saturday. */
    val weekdays = listOf(
        "Sun (Ngarng)", "Mon (Kan)", "Tue (Angarak)", "Wed (Budh)",
        "Thu (Brihaspati)", "Fri (Sukra)", "Sat (Sanichar)",
    )

    data class AhomStem(val name: String, val chinese: String, val element: String)

    val ahomStems = listOf(
        AhomStem("Kap", "jiǎ 甲", "wood"), AhomStem("Dap", "yǐ 乙", "wood"),
        AhomStem("Rai", "bǐng 丙", "fire"), AhomStem("Mueang", "dīng 丁", "fire"),
        AhomStem("Plaek", "wù 戊", "earth"), AhomStem("Kat", "jǐ 己", "earth"),
        AhomStem("Khut", "gēng 庚", "metal"), AhomStem("Rung", "xīn 辛", "metal"),
        AhomStem("Tao", "rén 壬", "water"), AhomStem("Ka", "guǐ 癸", "water"),
    )
    val shanStems = listOf(
        "Kra/Kap", "Lup/Lap", "Hut/Hai", "Muang/Möng", "Puek/Pök",
        "Kut/Kud", "Koat/Khot", "Hong/Hung", "Tao/Thao", "Ka",
    )

    val mePi60 = listOf(
        "Mungkeu", "Plekteu", "Katplao", "Khutni", "Rungmau", "Tauchi",
        "Kacheu", "Kapchinga", "Dapmut", "Raison",
        "Mungrau", "Plackmit", "Katkeu", "Khuttyeu", "Rungplao", "Taoni",
        "Kamau", "Kapchi", "Dapcheu", "Raichingaa",
        "Mungmut", "Plaksan", "Katrau", "Mutmit", "Rungkeu", "Taotyeu",
        "Kaplau", "Kapli", "Dapmau", "Raici",
        "Mungcheu", "Plakchinga", "Katmut", "Khutsan", "Rungrau", "Taumit",
        "Kakeu", "Kapteu", "Dapplao", "Raini",
        "Mungmau", "Plakchi", "Katcheu", "Khutchinga", "Rungmut", "Tausan",
        "Karau", "Kapmit", "Dapcheu*", "Raiteu",
        "Mungplau", "Plakni", "Katmau", "Khutchi", "Rungcheu", "Tauchinga",
        "Kamut", "Kapsaan", "Daprau", "Raimit",
    )

    const val YEAR_ANCHOR_AD = 1193
    const val EPOCH_STEM_BRANCH = 4
    const val DAY_ANCHOR_JDN = 2_433_191 // 1949-10-01 = jiǎzǐ (Kap-Jai)
    const val DEFAULT_TZ_HOURS = 6.5 // Myanmar; use 5.5 for Assam

    enum class Boundary(val label: String, val month: Int, val day: Int) {
        SONGKRAN("Songkran (~Apr 14, Tai/Ahom)", 4, 14),
        LICHUN("Lichun (~Feb 4, Chinese)", 2, 4),
        JAN1("January 1", 1, 1),
    }

    // MARK: - Year cycles

    data class MePi(val position: Int, val name: String, val cycle: Int)

    fun mePiYear(adYear: Int): MePi {
        val pos = (adYear - YEAR_ANCHOR_AD).mod(60) + 1
        return MePi(pos, mePi60[pos - 1], (adYear - YEAR_ANCHOR_AD).floorDiv(60) + 1)
    }

    data class Structural(
        val name: String, val chinese: String, val element: String,
        val shan: String, val son: String, val cycleIndex: Int,
    )

    fun structuralYear(adYear: Int): Structural {
        val si = (adYear - EPOCH_STEM_BRANCH).mod(10)
        val zi = (adYear - EPOCH_STEM_BRANCH).mod(12)
        val stem = ahomStems[si]
        return Structural(
            stem.name, stem.chinese, stem.element, shanStems[si],
            sonsTai[zi], (adYear - EPOCH_STEM_BRANCH).mod(60),
        )
    }

    fun taiYear(y: Int, m: Int, d: Int, rule: Boundary): Int =
        if (m < rule.month || (m == rule.month && d < rule.day)) y - 1 else y

    fun sakkaraj(adYear: Int): Int = adYear - 638

    val sokNames = listOf(
        "samritthisok", "ekasok", "thosok", "trisok", "chattawasok",
        "benchasok", "chosok", "sappasok", "atthasok", "noppasok",
    )

    // MARK: - Day cycle

    data class DaySexagenary(val index: Int, val mother: String, val son: String, val name: String)

    fun daySexagenary(jdn: Int): DaySexagenary {
        val i = (jdn - DAY_ANCHOR_JDN).mod(60)
        val mother = mothersTai[i % 10].split(" ")[0]
        val son = sonsTai[i % 12].split("/")[0].split(" ")[0]
        return DaySexagenary(i, mothersTai[i % 10], sonsTai[i % 12], "$mother-$son")
    }

    // MARK: - Lunar phase (Meeus, low precision)

    fun trueNewMoonJDE(k: Int): Double {
        val kk = k.toDouble()
        val t = kk / 1236.85
        var jde = 2451550.09766 + 29.530588861 * kk + 0.00015437 * t * t -
            0.000000150 * t * t * t + 0.00000000073 * t * t * t * t
        val e = 1 - 0.002516 * t - 0.0000074 * t * t
        val rad = PI / 180
        val m = rad * (2.5534 + 29.10535670 * kk - 0.0000014 * t * t - 0.00000011 * t * t * t)
        val mp = rad * (
            201.5643 + 385.81693528 * kk + 0.0107582 * t * t +
                0.00001238 * t * t * t - 0.000000058 * t * t * t * t
            )
        val f = rad * (
            160.7108 + 390.67050284 * kk - 0.0016118 * t * t -
                0.00000227 * t * t * t + 0.000000011 * t * t * t * t
            )
        val o = rad * (124.7746 - 1.56375588 * kk + 0.0020672 * t * t + 0.00000215 * t * t * t)
        jde += -0.40720 * sin(mp) + 0.17241 * e * sin(m) + 0.01608 * sin(2 * mp) +
            0.01039 * sin(2 * f) + 0.00739 * e * sin(mp - m) -
            0.00514 * e * sin(mp + m) + 0.00208 * e * e * sin(2 * m) -
            0.00111 * sin(mp - 2 * f) - 0.00057 * sin(mp + 2 * f) +
            0.00056 * e * sin(2 * mp + m) - 0.00042 * sin(3 * mp) +
            0.00042 * e * sin(m + 2 * f) + 0.00038 * e * sin(m - 2 * f) -
            0.00024 * e * sin(2 * mp - m) - 0.00017 * sin(o) -
            0.00007 * sin(mp + 2 * m) + 0.00004 * sin(2 * mp - 2 * f) +
            0.00004 * sin(3 * m) + 0.00003 * sin(mp + m - 2 * f) +
            0.00003 * sin(2 * mp + 2 * f) - 0.00003 * sin(mp + m + 2 * f) +
            0.00003 * sin(mp - m + 2 * f) - 0.00002 * sin(mp - m - 2 * f) -
            0.00002 * sin(3 * mp + m) + 0.00002 * sin(4 * mp)
        val amps = listOf(
            299.77 + 0.107408 * kk - 0.009173 * t * t, 251.88 + 0.016321 * kk,
            251.83 + 26.651886 * kk, 349.42 + 36.412478 * kk, 84.66 + 18.206239 * kk,
            141.74 + 53.303771 * kk, 207.14 + 2.453732 * kk, 154.84 + 7.306860 * kk,
            34.52 + 27.261239 * kk, 207.19 + 0.121824 * kk, 291.34 + 1.844379 * kk,
            161.72 + 24.198154 * kk, 239.56 + 25.513099 * kk, 331.55 + 3.592518 * kk,
        )
        val coeffs = listOf(
            0.000325, 0.000165, 0.000164, 0.000126, 0.000110, 0.000062,
            0.000060, 0.000056, 0.000047, 0.000042, 0.000040, 0.000037,
            0.000035, 0.000023,
        )
        for (i in 0 until 14) jde += coeffs[i] * sin(rad * amps[i])
        return jde
    }

    fun newMoonDayBeforeOrOn(jdn: Int, tzHours: Double): Int {
        val k0 = ((jdn - 2451550.09766) / 29.530588861).roundToInt()
        var conjDay: Int? = null
        for (k in listOf(k0 - 1, k0, k0 + 1)) {
            val d = floor(trueNewMoonJDE(k) + tzHours / 24 + 0.5).toInt()
            if (d <= jdn) conjDay = d
        }
        return conjDay ?: jdn
    }

    data class Lunar(val phase: String, val day: Int?)

    fun lunarPhase(jdn: Int, tzHours: Double): Lunar {
        val nm = newMoonDayBeforeOrOn(jdn, tzHours)
        val delta = jdn - nm
        return when {
            delta == 0 -> Lunar("new moon (ends old month)", null)
            delta <= 14 -> Lunar("waxing", delta)
            delta == 15 -> Lunar("full moon", 15)
            else -> Lunar("waning", delta - 15)
        }
    }
}
