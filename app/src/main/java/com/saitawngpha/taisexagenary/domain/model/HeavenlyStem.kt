package com.saitawngpha.taisexagenary.domain.model

/**
 * One of the 10 Heavenly Stems — the *mae* / "mother of the year" in the Tai formula.
 *
 * Tai preserves an indigenous set of ten stem names (not borrowed Chinese
 * syllables), attested in Ahom, Shan, Lao and Northern-Thai (Lanna) sources.
 */
data class HeavenlyStem(
    /** Zero-based index, 0 = kap … 9 = ka. */
    val index: Int,
    /** Indigenous Tai / Ahom name. */
    val taiName: String,
    /** Common romanization variant, if any. */
    val variant: String?,
    /** Chinese stem character. */
    val chinese: String,
    /** Pinyin for the Chinese stem. */
    val pinyin: String,
    val element: WuXing,
    val polarity: Polarity,
) {
    /** Display name with the ordinal, e.g. "1 · kap". */
    val numbered: String get() = "${index + 1} · $taiName"

    companion object {
        /** The ten stems in canonical order. */
        val all: List<HeavenlyStem> = listOf(
            HeavenlyStem(0, "kap", null, "甲", "jiǎ", WuXing.WOOD, Polarity.YANG),
            HeavenlyStem(1, "dap", "rap", "乙", "yǐ", WuXing.WOOD, Polarity.YIN),
            HeavenlyStem(2, "rai", "ruai", "丙", "bǐng", WuXing.FIRE, Polarity.YANG),
            HeavenlyStem(3, "mueang", null, "丁", "dīng", WuXing.FIRE, Polarity.YIN),
            HeavenlyStem(4, "plaek", "poek", "戊", "wù", WuXing.EARTH, Polarity.YANG),
            HeavenlyStem(5, "kat", null, "己", "jǐ", WuXing.EARTH, Polarity.YIN),
            HeavenlyStem(6, "khut", "kot", "庚", "gēng", WuXing.METAL, Polarity.YANG),
            HeavenlyStem(7, "rung", "ruang", "辛", "xīn", WuXing.METAL, Polarity.YIN),
            HeavenlyStem(8, "tao", null, "壬", "rén", WuXing.WATER, Polarity.YANG),
            HeavenlyStem(9, "ka", null, "癸", "guǐ", WuXing.WATER, Polarity.YIN),
        )

        fun at(index: Int): HeavenlyStem = all[((index % 10) + 10) % 10]
    }
}
