package com.saitawngpha.taisexagenary.domain.model

/**
 * How a year is *displayed and entered*. The sexagenary math always runs on a
 * true Gregorian year — this only changes the number shown to the user, so a
 * device set to the Thai Buddhist calendar can't push the wrong year into the
 * modulus (BE 2569 → position 46 instead of the correct CE 2026 → 43).
 */
enum class CalendarSystem(
    /** Years to add to a Gregorian year to get the displayed year. */
    val offset: Int,
    val displayName: String,
    val abbreviation: String,
    /** Label under the year field, e.g. "Gregorian year". */
    val fieldCaption: String,
) {
    GREGORIAN(0, "Gregorian", "CE", "Gregorian year"),
    BUDDHIST(543, "Buddhist Era", "BE", "Buddhist Era (BE) year"),
    ;

    fun displayYear(fromGregorian: Int): Int = fromGregorian + offset

    fun gregorianYear(fromDisplay: Int): Int = fromDisplay - offset
}
