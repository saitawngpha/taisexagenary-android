package com.saitawngpha.taisexagenary.domain.model

import androidx.compose.ui.graphics.Color

/**
 * A Tai-speaking (or reference) culture that runs the same 60-step
 * stem × branch engine, differing in the language of the names, occasional
 * animal substitutions, and the epoch/offset its calendar counts from.
 */
enum class Tradition(
    val displayName: String,
    val flag: String,
    /** One-line description of how this tradition runs the cycle. */
    val subtitle: String,
    val stemStyle: StemStyle,
    val accent: Color,
) {
    CHINA(
        "China", "🇨🇳",
        "The source — gānzhī 干支, stems & branches",
        StemStyle.CHINESE, Color(0xFFC73333),
    ),
    AHOM(
        "Ahom (India)", "🇮🇳",
        "Lak-Ni — indigenous stems carried west to Assam",
        StemStyle.TAI, Color(0xFFD98026),
    ),
    THAI(
        "Thailand", "🇹🇭",
        "Horasat mae × luk, plus the CS-based sok",
        StemStyle.THAI_WITH_SOK, Color(0xFF4D59B3),
    ),
    LAO(
        "Laos", "🇱🇦",
        "Indigenous mae × luk on the Buddhist calendar",
        StemStyle.TAI, Color(0xFF99334D),
    ),
    TAI_DAM(
        "Tai Dam (Vietnam)", "🇻🇳",
        "Native SW-Tai cycle, no Buddhist era",
        StemStyle.TAI, Color(0xFF338073),
    ),
    ;

    /** How this tradition names the *stem* (the "mother"/decade). */
    enum class StemStyle { CHINESE, TAI, THAI_WITH_SOK }

    val usesTaiAnimalNames: Boolean get() = this != CHINA

    /** Culture-specific animal substitutions, keyed by branch index. */
    val animalSwaps: Map<Int, String>
        get() = when (this) {
            CHINA -> emptyMap()
            AHOM -> emptyMap()
            // Dragon → Naga; in the North the Pig is sometimes an Elephant.
            THAI -> mapOf(4 to "Naga (ngu yai)", 11 to "Pig / Elephant (Lanna)")
            LAO -> mapOf(4 to "Nak / Naga")
            TAI_DAM -> mapOf(4 to "Naga")
        }

    /** Notes worth surfacing on a year detail card. */
    val caveats: List<String>
        get() = when (this) {
            CHINA -> listOf("Stem–branch year turns at Lichun (~4 Feb).")
            AHOM -> listOf(
                "Year turns near mid-April (Bihu/Songkran).",
                "Jan–early April still falls under the previous Lak-Ni.",
            )
            THAI -> listOf(
                "The sok and the kap–ka stem differ by a constant 4.",
                "Year turns at Songkran (~mid-April).",
            )
            LAO -> listOf(
                "Khmer communities often run +1 year ahead for the same animal.",
                "Official dating also uses Chula Sakarat + sok.",
            )
            TAI_DAM -> listOf(
                "Not Theravada — no Chula Sakarat or sok.",
                "Independent year-boundary; verify against a Tai Dam almanac.",
            )
        }
}
