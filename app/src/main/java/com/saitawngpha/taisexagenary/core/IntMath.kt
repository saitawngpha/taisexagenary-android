package com.saitawngpha.taisexagenary.core

/**
 * Python-style floor modulo/division, so the ports of the reference calculators
 * behave identically for negative operands (Kotlin's `%` and `/` truncate).
 */
fun Int.mod(n: Int): Int = ((this % n) + n) % n

fun Int.floorDiv(n: Int): Int {
    val q = this / n
    return if (this % n != 0 && (this < 0) != (n < 0)) q - 1 else q
}
