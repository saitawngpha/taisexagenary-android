package com.saitawngpha.taisexagenary.domain.model

/**
 * The 10 Thai *sok* decade names, indexed by the last digit of the
 * Chula Sakarat year (CS = Gregorian − 638).
 */
object Sok {
    val names = listOf(
        "samritthisok", "ekasok", "thosok", "trisok", "chattawasok",
        "benchasok", "chosok", "sappasok", "atthasok", "noppasok",
    )

    fun name(forCSYear: Int): String = names[((forCSYear % 10) + 10) % 10]
}

/**
 * The fully-computed cyclic year, shared across every tradition. The animal
 * (*luk*) and — for all traditions except Central-Thai officialdom — the stem
 * (*mae*) are China-aligned via the 4 CE (kap-chai) epoch.
 */
data class SexagenaryYear(
    /** Gregorian year, already offset for the intended new-year rule. */
    val gregorianYear: Int,
) : SexagenaryTerm {

    override val stem: HeavenlyStem get() = HeavenlyStem.at(gregorianYear - 4)
    override val branch: EarthlyBranch get() = EarthlyBranch.at(gregorianYear - 4)

    override val cyclePosition: Int get() = (((gregorianYear - 4) % 60) + 60) % 60

    /** Chula Sakarat year (Thai/Lao official era). */
    val chulaSakaratYear: Int get() = gregorianYear - 638

    val sokName: String get() = Sok.name(forCSYear = chulaSakaratYear)
}
