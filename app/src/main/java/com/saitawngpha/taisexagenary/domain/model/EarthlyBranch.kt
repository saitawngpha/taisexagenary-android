package com.saitawngpha.taisexagenary.domain.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * One of the 12 Earthly Branches — the *luk* / "child of the year" (animal) in
 * the Tai formula. The order of the animals and their pairing with the branches
 * is preserved everywhere, which keeps the 60-count identical across cultures.
 */
data class EarthlyBranch(
    /** Zero-based index, 0 = chai (Rat) … 11 = kai (Pig). */
    val index: Int,
    /** Indigenous Tai branch name. */
    val taiName: String,
    /** Common romanization variant, if any. */
    val variant: String?,
    /** Chinese branch character. */
    val chinese: String,
    /** Pinyin for the Chinese branch. */
    val pinyin: String,
    /** The default (Chinese) zodiac animal. */
    val animal: String,
    /** A light glyph icon for the animal. */
    val icon: ImageVector,
) {
    val numbered: String get() = "${index + 1} · $taiName"

    companion object {
        private val paw = Icons.Filled.Pets

        val all: List<EarthlyBranch> = listOf(
            EarthlyBranch(0, "chai", "cai", "子", "zǐ", "Rat", paw),
            EarthlyBranch(1, "pao", null, "丑", "chǒu", "Ox", paw),
            EarthlyBranch(2, "yi", "ngi", "寅", "yín", "Tiger", paw),
            EarthlyBranch(3, "mao", null, "卯", "mǎo", "Rabbit", paw),
            EarthlyBranch(4, "si", null, "辰", "chén", "Dragon", paw),
            EarthlyBranch(5, "sai", "marong", "巳", "sì", "Snake", paw),
            EarthlyBranch(6, "sanga", "saga", "午", "wǔ", "Horse", paw),
            EarthlyBranch(7, "met", "mot", "未", "wèi", "Goat", paw),
            EarthlyBranch(8, "san", null, "申", "shēn", "Monkey", paw),
            EarthlyBranch(9, "rao", "hao", "酉", "yǒu", "Rooster", paw),
            EarthlyBranch(10, "set", null, "戌", "xū", "Dog", paw),
            EarthlyBranch(11, "kai", null, "亥", "hài", "Pig", paw),
        )

        fun at(index: Int): EarthlyBranch = all[((index % 12) + 12) % 12]
    }
}
