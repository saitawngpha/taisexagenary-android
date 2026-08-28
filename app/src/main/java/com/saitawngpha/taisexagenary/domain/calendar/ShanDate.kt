package com.saitawngpha.taisexagenary.domain.calendar

import com.saitawngpha.taisexagenary.core.mod
import com.saitawngpha.taisexagenary.domain.model.EarthlyBranch
import com.saitawngpha.taisexagenary.domain.model.HeavenlyStem

/**
 * The Tai/Shan calendar layer, ported from PakpiCalendar's `ShanDate.java`.
 *
 * The Tai year is **not** Songkran-based: it rides the Tai lunar month count,
 * where month 1 (*Lun Ceng* / လိူၼ်ၸဵင်, = Myanmar Nadaw) waxing 1 is New Year.
 * The Tai year number = Myanmar year + 732 (before Nadaw) or + 733 (Nadaw on).
 */
object ShanDate {
    /** Shan month names, index 1…12. (index 0 unused). */
    val monthShan = listOf(
        "", "လိူၼ်ၸဵင်", "လိူၼ်ၵမ်", "လိူၼ်သၢမ်", "လိူၼ်သီႇ", "လိူၼ်ႁႃႈ", "လိူၼ်ႁူၵ်း",
        "လိူၼ်ၸဵတ်း", "လိူၼ်ပႅတ်ႇ", "လိူၼ်ၵဝ်ႈ", "လိူၼ်သိပ်း", "လိူၼ်သိပ်းဢဵတ်း", "လိူၼ်သိပ်းသွင်",
    )
    val monthLatin = listOf(
        "", "Ceng", "Kam", "Saam", "See", "Haa", "Hok",
        "Cet", "Pet", "Kao", "Sip", "Sip-Et", "Sip-Song",
    )

    /** Shan stem/branch/animal in Shan script, aligned to the shared 60-cycle. */
    val mePeeShan = listOf("ၵၢပ်ႇ", "လပ်း", "ႁၢႆး", "မိူင်း", "ပိုၵ်း", "ၵတ်း", "ၶုတ်း", "ႁုင်ႉ", "တဝ်ႇ", "ၵႃႇ")
    val lukPeeShan = listOf("ၸႂ်ႉ", "ပဝ်ႉ", "ယီး", "မဝ်ႉ", "သီ", "သႂ်ႉ", "သီင", "မူတ်ႉ", "သၼ်", "ႁဝ်ႉ", "မဵတ်ႉ", "ၵႂ်ႉ")
    val animalShan = listOf("ၼူ", "ၵႂၢႆး", "သိူဝ်", "ပၢင်တၢႆး", "ငိူၵ်ႈ", "ငူး", "မႃႉ", "ပႄႉ", "လိင်း", "ၵႆႇ", "မႃ", "မူ")

    val moonPhaseLatin = listOf("waxing", "full moon", "waning", "new moon")
    val moonPhaseShan = listOf("မႂ်ႇ", "မူၼ်း", "လွင်ႊ", "လပ်း")

    /** Shan month (1…12) from a Myanmar month (Tagu=1 … Tabaung=12; late→base). */
    fun shanMonth(myanmarMonth: Int): Int {
        val base = if (myanmarMonth > 12) myanmarMonth - 12 else myanmarMonth // fold Late Tagu/Kason → 1/2
        val i = base + 4
        return if (i > 12) base - 8 else i
    }

    /** Tai/Shan year number from a Myanmar date. Increments at Nadaw (Myanmar 9). */
    fun shanYear(md: MyanmarCalendar.MDate): Int {
        val base = if (md.month > 12) md.month - 12 else md.month
        val afterNewYear = base in 9..12
        return md.myanmarYear + (if (afterNewYear) 733 else 732)
    }

    /** True when this date is Tai New Year: Shan month 1, waxing day 1. */
    fun isTaiNewYear(md: MyanmarCalendar.MDate): Boolean =
        shanMonth(md.month) == 1 && md.moonPhase == 0 && md.fortnightDay == 1

    /** The JDN of Tai New Year that *opens* the given Shan year. */
    fun taiNewYearJDN(shanYear: Int): Int? {
        val my = shanYear - 733 // Nadaw of this Myanmar year opens it
        val tagu1 = taguOne(my)
        for (jdn in (tagu1 + 150)..(tagu1 + 320)) {
            val md = MyanmarCalendar.from(jdn)
            if (md.month == 9 && md.moonPhase == 0 && md.fortnightDay == 1) return jdn
        }
        return null
    }

    data class YearName(
        val mae: String, val luk: String, val animal: String,
        val maeShan: String, val lukShan: String, val animalShan: String,
    )

    /** The Tai year's cycle name (mae × luk), aligned to the shared 60-cycle. */
    fun yearName(shanYear: Int): YearName {
        val mi = (shanYear - 4).mod(10)
        val li = (shanYear - 4).mod(12)
        return YearName(
            HeavenlyStem.at(shanYear - 4).taiName,
            EarthlyBranch.at(shanYear - 4).taiName,
            EarthlyBranch.at(shanYear - 4).animal,
            mePeeShan[mi], lukPeeShan[li], animalShan[li],
        )
    }

    // Tagu-1 JDN for a Myanmar year, mirroring MyanmarCalendar.checkYear.
    private fun taguOne(my: Int): Int {
        fun watat(y: Int): Pair<Int, Int> {
            val w = Sakkaraj.isWatat(y)
            return (if (w.isWatat) 1 else 0) to (if (w.isWatat) Sakkaraj.secondWasooFullMoon(y, w.ed) else 0)
        }
        val y1 = watat(my)
        var yd = 0
        var y2 = y1
        do {
            yd += 1
            y2 = watat(my - yd)
        } while (y2.first == 0 && yd < 3)
        return y2.second + 354 * yd - 102
    }
}
