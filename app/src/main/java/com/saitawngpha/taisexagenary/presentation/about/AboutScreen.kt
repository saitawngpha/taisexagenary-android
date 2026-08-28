package com.saitawngpha.taisexagenary.presentation.about

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Grid4x4
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.data.SettingsRepository
import com.saitawngpha.taisexagenary.domain.model.CalendarSystem
import com.saitawngpha.taisexagenary.presentation.components.CardHeader
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.SegmentedControl
import com.saitawngpha.taisexagenary.presentation.components.TaiCard
import org.koin.compose.koinInject

class AboutScreen : Screen {
    @Composable
    override fun Content() {
        val settings = koinInject<SettingsRepository>()
        val system by settings.calendarSystem.collectAsState()
        val uriHandler = LocalUriHandler.current

        ScreenContainer(spacing = 16.dp) {
            CalendarCard(system, settings::setCalendarSystem)

            InfoCard(
                Icons.Filled.Grid4x4,
                "One engine, many faces",
                "The sexagenary cycle is a repeating count of 60 terms. Each pairs one of 10 Heavenly Stems with one of 12 Earthly Branches. Because 10 and 12 share a least common multiple of 60, a stem–branch pairing returns only once every 60 years.",
            )

            FormulaCard()

            InfoCard(
                Icons.Filled.MenuBook,
                "mae × luk",
                "In the Tai formula the year is a mother/child pair: the mae (mother) is the stem — an indigenous set of ten names (kap … ka) — and the luk (child) is the branch, the animal (chai … kai). A year's full name is mae + luk, e.g. rai-sanga = the Fire Horse.",
            )

            InfoCard(
                Icons.Filled.AccountTree,
                "Two transmission routes",
                "The Sinitic route reached Vietnam with Sino-Vietnamese names. The Tai/Dai route carried the indigenous kap … ka stems to Shan, Lao, Lanna/Thai and the Ahom of Assam — independent of the Chinese syllables.",
            )

            InfoCard(
                Icons.Filled.WarningAmber,
                "Watch the offsets",
                "The animal formula (Y − 4) mod 12 is universal. The stem is too for Ahom, Lao and Tai Dam. Only Central-Thai officialdom swaps in the CS-based sok, which sits a fixed 4 steps off the kap–ka stem. Apply the right year boundary — Lichun (~4 Feb) for Chinese-style, Songkran (~mid-April) for Tai — before taking the modulus.",
            )

            Text(
                "RESEARCH LIBRARY",
                color = AppTheme.textTertiary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            )

            LinkCard(
                Icons.Filled.Code,
                "lakni-calendar on GitHub",
                "Open-source calculators & research (source of these methods)",
            ) { uriHandler.openUri("https://github.com/saitawngpha/lakni-calendar") }

            Text(
                "Based on comparative research across Vietnam, Laos, Thailand, India (Ahom) and China.",
                color = AppTheme.textSecondary,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            )
        }
    }
}

@Composable
private fun CalendarCard(system: CalendarSystem, onSelect: (CalendarSystem) -> Unit) {
    TaiCard {
        CardHeader("Calendar", Icons.Filled.Grid4x4)
        Spacer(Modifier.width(0.dp))
        Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SegmentedControl(
                options = CalendarSystem.entries,
                selected = system,
                label = { "${it.displayName} (${it.abbreviation})" },
                onSelect = onSelect,
            )
            Text(
                "Years are computed on the Gregorian calendar for correctness; this only changes how they're displayed. Buddhist Era = Gregorian + 543.",
                color = AppTheme.textSecondary,
                fontSize = 12.sp,
            )
        }
    }
}

@Composable
private fun InfoCard(icon: ImageVector, title: String, text: String) {
    TaiCard {
        CardHeader(title, icon)
        Text(text, color = AppTheme.textPrimary, fontSize = 14.sp, modifier = Modifier.padding(top = 10.dp))
    }
}

@Composable
private fun FormulaCard() {
    val lines = listOf(
        "stem  (mae) = (Y − 4) mod 10   → 0 = kap … 9 = ka",
        "branch (luk) = (Y − 4) mod 12   → 0 = chai … 11 = kai",
        "cycle pos.   = (Y − 4) mod 60   → 0 = kap-chai",
    )
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(AppTheme.corner))
            .background(Color.Black.copy(alpha = 0.25f))
            .border(1.dp, AppTheme.gold.copy(alpha = 0.3f), RoundedCornerShape(AppTheme.corner))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        CardHeader("The formula", Icons.Filled.Functions)
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            lines.forEach { line ->
                Text(line, color = AppTheme.textPrimary, fontSize = 12.sp, fontFamily = FontFamily.Monospace)
            }
        }
        Text("Anchored to 4 CE = kap-chai (甲子).", color = AppTheme.textSecondary, fontSize = 11.sp)
    }
}

@Composable
private fun LinkCard(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    TaiCard(padding = 0.dp) {
        Row(
            Modifier.fillMaxWidth().clickable(onClick = onClick).padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(icon, contentDescription = null, tint = AppTheme.gold, modifier = Modifier.width(24.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = AppTheme.textPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = AppTheme.textSecondary, fontSize = 12.sp)
            }
            Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, tint = AppTheme.textSecondary, modifier = Modifier.width(18.dp))
        }
    }
}
