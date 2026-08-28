package com.saitawngpha.taisexagenary.core.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** Shared visual tokens for the app — a warm gold accent on a palm-leaf-almanac ink ground. */
object AppTheme {
    val corner = 20.dp

    val gold = Color(0xFFDBAD57)
    val goldSoft = Color(0xFFE7C77E)

    val ink = Color(0xFF14121A)
    val inkDeep = Color(0xFF13111C)
    val inkDeeper = Color(0xFF0D0B12)

    val surface = Color(0xFF1E1B25)
    val surfaceElevated = Color(0xFF262231)
    val hairline = Color(0x14FFFFFF)

    val textPrimary = Color(0xFFF3EEE6)
    val textSecondary = Color(0xFF9E97A8)
    val textTertiary = Color(0xFF6C6577)

    /** The parchment-to-ink background gradient used behind every screen. */
    val background: Brush
        get() = Brush.verticalGradient(listOf(inkDeep, inkDeeper))

    /** The side-menu panel gradient. */
    val menuBackground: Brush
        get() = Brush.verticalGradient(
            listOf(Color(0xFF262130), Color(0xFF17141E)),
        )
}

private val TaiColorScheme = darkColorScheme(
    primary = AppTheme.gold,
    onPrimary = Color(0xFF221A05),
    secondary = AppTheme.goldSoft,
    background = AppTheme.inkDeep,
    onBackground = AppTheme.textPrimary,
    surface = AppTheme.surface,
    onSurface = AppTheme.textPrimary,
    surfaceVariant = AppTheme.surfaceElevated,
    onSurfaceVariant = AppTheme.textSecondary,
    outline = AppTheme.hairline,
)

@Composable
fun TaiSexagenaryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TaiColorScheme,
        typography = Typography(),
        content = content,
    )
}

/** A rounded, translucent card surface with a hairline border, used throughout the app. */
fun Modifier.cardSurface(cornerRadius: androidx.compose.ui.unit.Dp = AppTheme.corner): Modifier =
    this
        .clip(RoundedCornerShape(cornerRadius))
        .background(AppTheme.surface.copy(alpha = 0.72f))

/** Inner content padding convenience mirroring the iOS card padding. */
fun Modifier.cardPadding(all: androidx.compose.ui.unit.Dp = 18.dp): Modifier = this.padding(all)
