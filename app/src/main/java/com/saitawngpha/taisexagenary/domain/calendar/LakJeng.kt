package com.saitawngpha.taisexagenary.domain.calendar

import com.saitawngpha.taisexagenary.core.floorDiv
import com.saitawngpha.taisexagenary.core.mod
import com.saitawngpha.taisexagenary.domain.model.SexagenaryDay

/**
 * Shan **Lak Jeng** hand-calculation. Faithful Kotlin port of `lak_jeng.py`:
 * the Sūrya-Siddhānta integer ahargaṇa (elapsed-day count) for a Tai year, its
 * step-by-step decomposition, and a Gregorian bridge for the shared 60-day cycle.
 */
object LakJeng {
    val mothers = listOf("Kap", "Lap", "Hai", "Mong", "Pok", "Kat", "Khot", "Hung", "Tao", "Ka")
    val children = listOf("Jai", "Pao", "Yi", "Mao", "Si", "Sai", "Singa", "Mot", "San", "Hao", "Met", "Kwai")

    /** index 0 = Saturday … 6 = Friday. */
    val weekdays = listOf("Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday")

    const val YEAR_BASE_DAYS = 292207
    const val YEAR_DENOM = 800
    const val CORR_PERIOD = 1350
    const val CORR_UNITS = 7
    const val CORR_STEP = 193
    const val EPOCH_OFFSET_N = 6869
    const val MISSING_MULT = 11
    const val MISSING_SUB_DIV = 25
    const val MISSING_ADD = 420
    const val MISSING_DIV = 692

    const val BRIDGE_JDN = 2_459_554 // 2021-12-05
    const val BRIDGE_A = 772_521 // elapsed days at Tai NY 2116

    fun correction(y: Int): Int {
        val q = y.floorDiv(CORR_PERIOD)
        val r = y.mod(CORR_PERIOD)
        return CORR_UNITS * q + r.floorDiv(CORR_STEP)
    }

    fun dayIndexFromA(a: Int): Int = (a + 2).mod(60)
    fun weekdayFromA(a: Int): String = weekdays[a.mod(7)]

    fun aForDate(y: Int, m: Int, d: Int): Int =
        BRIDGE_A + (SexagenaryDay.julianDayNumber(y, m, d) - BRIDGE_JDN)

    fun dayNames(index: Int): Pair<String, String> =
        mothers[index % 10] to children[index % 12]

    fun yearCycle(taiYear: Int): Pair<String, String> {
        val yy = taiYear - 1
        return mothers[(yy + 3).mod(10)] to children[(yy - 1).mod(12)]
    }

    /** Full step-by-step calculation for a Tai year. */
    data class Result(
        val taiYear: Int, val y: Int, val c: Int, val n: Int, val q: Int, val oldPos: Int,
        val newPos: Int, val a: Int, val m: Int, val dMiss: Int, val pMiss: Int,
        val months: Int, val monthPos: Int, val index: Int,
        val weekday: String, val mother: String, val child: String,
        val yearMother: String, val yearChild: String,
    )

    fun calculate(taiYear: Int): Result {
        val y = taiYear - 1
        val c = correction(y)
        val n = YEAR_BASE_DAYS * y + c + EPOCH_OFFSET_N
        val q = n.floorDiv(YEAR_DENOM)
        val r = n.mod(YEAR_DENOM)
        val a = if (r > 0) q + 1 else q
        val m = MISSING_MULT * a - y.floorDiv(MISSING_SUB_DIV) + MISSING_ADD
        val dMiss = m.floorDiv(MISSING_DIV)
        val pMiss = m.mod(MISSING_DIV)
        val months = (a + dMiss).floorDiv(30)
        val monthPos = (a + dMiss).mod(30)
        val idx = dayIndexFromA(a)
        val names = dayNames(idx)
        val yc = yearCycle(taiYear)
        return Result(
            taiYear, y, c, n, q, r, YEAR_DENOM - r,
            a, m, dMiss, pMiss, months, monthPos,
            idx, weekdayFromA(a), names.first, names.second,
            yc.first, yc.second,
        )
    }
}
