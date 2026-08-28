package com.saitawngpha.taisexagenary.domain.model

/**
 * Anything that resolves to a single stem × branch term of the 60-cycle —
 * a year or a day. Shared so both reuse the same hero card and naming.
 */
interface SexagenaryTerm {
    val stem: HeavenlyStem
    val branch: EarthlyBranch

    /** Zero-based position within the 60-cycle, 0 = kap-chai. */
    val cyclePosition: Int
}

/** The indigenous Tai name, e.g. "kap-chai" or "rai-sanga". */
val SexagenaryTerm.taiName: String get() = "${stem.taiName}-${branch.taiName}"

/** e.g. "Fire Horse". */
val SexagenaryTerm.elementAnimal: String get() = "${stem.element.englishName} ${branch.animal}"

/** The animal name as this tradition would render it (with local swaps). */
fun SexagenaryTerm.animal(tradition: Tradition): String =
    tradition.animalSwaps[branch.index] ?: branch.animal
