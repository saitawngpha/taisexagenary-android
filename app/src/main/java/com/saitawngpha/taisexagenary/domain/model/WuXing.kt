package com.saitawngpha.taisexagenary.domain.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hexagon
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/** The five elements (五行 wǔxíng) that pair with the ten Heavenly Stems. */
enum class WuXing(
    val englishName: String,
    val chinese: String,
    val color: Color,
    val icon: ImageVector,
) {
    WOOD("Wood", "木", Color(0xFF3E9B57), Icons.Filled.Spa),
    FIRE("Fire", "火", Color(0xFFD5493B), Icons.Filled.LocalFireDepartment),
    EARTH("Earth", "土", Color(0xFFC08A48), Icons.Filled.Terrain),
    METAL("Metal", "金", Color(0xFF9DA0A9), Icons.Filled.Hexagon),
    WATER("Water", "水", Color(0xFF4E7BC4), Icons.Filled.WaterDrop),
}

/** Yin/yang polarity of a stem. */
enum class Polarity(val englishName: String, val symbol: String) {
    YANG("Yang", "☀"),
    YIN("Yin", "☾"),
}
