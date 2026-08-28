package com.saitawngpha.taisexagenary.presentation.year

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.domain.model.SexagenaryYear
import com.saitawngpha.taisexagenary.domain.model.Tradition
import com.saitawngpha.taisexagenary.domain.model.animal
import com.saitawngpha.taisexagenary.domain.model.elementAnimal
import com.saitawngpha.taisexagenary.domain.model.taiName
import com.saitawngpha.taisexagenary.presentation.components.NumberStepper
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.TaiCard
import com.saitawngpha.taisexagenary.presentation.components.TermHeroCard

class YearScreen : Screen {
    @Composable
    override fun Content() {
        val model = koinScreenModel<YearScreenModel>()
        val state by model.state.collectAsState()

        ScreenContainer {
            NumberStepper(
                displayValue = state.system.displayYear(fromGregorian = state.gregorianYear),
                caption = state.system.fieldCaption,
                onPrevious = model::previous,
                onNext = model::next,
                onCommitDisplay = model::commitDisplay,
                onReset = model::reset,
            )
            TermHeroCard(state.sexYear)

            Text(
                "Across the traditions",
                color = AppTheme.textSecondary,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            )
            Tradition.entries.forEach { tradition ->
                TraditionRow(tradition, state.sexYear)
            }
        }
    }
}

@Composable
private fun TraditionRow(tradition: Tradition, sexYear: SexagenaryYear) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        TaiCard(padding = 0.dp) {
            Column(Modifier.padding(16.dp)) {
                Row(
                    Modifier.fillMaxWidth().clickable { expanded = !expanded },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(tradition.flag, fontSize = 22.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(tradition.displayName, color = AppTheme.textPrimary, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                        Text(headline(tradition, sexYear), color = AppTheme.gold, fontSize = 14.sp)
                    }
                    Icon(
                        Icons.Filled.ExpandMore,
                        contentDescription = null,
                        tint = AppTheme.textSecondary,
                        modifier = Modifier.rotate(if (expanded) 180f else 0f),
                    )
                }
                AnimatedVisibility(expanded) {
                    Column(
                        Modifier.padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(Modifier.fillMaxWidth().height(1.dp).background(AppTheme.hairline))
                        DetailRow("Reckoning", tradition.subtitle)
                        DetailRow("Animal (luk)", sexYear.animal(tradition))
                        StemDetail(tradition, sexYear)
                        tradition.caveats.forEach { caveat ->
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(Icons.Filled.WarningAmber, contentDescription = null, tint = AppTheme.textSecondary, modifier = Modifier.width(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(caveat, color = AppTheme.textSecondary, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
        // Accent bar on the leading edge.
        Box(
            Modifier
                .padding(vertical = 12.dp)
                .width(4.dp)
                .fillMaxHeight()
                .clip(RoundedCornerShape(2.dp))
                .background(tradition.accent),
        )
    }
}

private fun headline(tradition: Tradition, y: SexagenaryYear): String = when (tradition.stemStyle) {
    Tradition.StemStyle.CHINESE ->
        "${y.stem.chinese}${y.branch.chinese} · ${y.stem.pinyin}-${y.branch.pinyin}"
    Tradition.StemStyle.TAI ->
        "${y.taiName} · ${y.elementAnimal}"
    Tradition.StemStyle.THAI_WITH_SOK ->
        "Year of the ${y.branch.animal}, ${y.sokName}"
}

@Composable
private fun StemDetail(tradition: Tradition, y: SexagenaryYear) {
    when (tradition.stemStyle) {
        Tradition.StemStyle.CHINESE ->
            DetailRow("Stem (mae)", "${y.stem.chinese} ${y.stem.pinyin} — ${y.stem.element.englishName} ${y.stem.polarity.englishName}")
        Tradition.StemStyle.TAI ->
            DetailRow("Stem (mae)", "${y.stem.taiName} — ${y.stem.element.englishName} ${y.stem.polarity.englishName}")
        Tradition.StemStyle.THAI_WITH_SOK -> {
            DetailRow("Indigenous mae", "${y.stem.taiName} — ${y.stem.element.englishName}")
            DetailRow("Sok (CS ${y.chulaSakaratYear})", y.sokName)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.Top) {
        Text(label, color = AppTheme.textSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.width(120.dp))
        Text(value, color = AppTheme.textPrimary, fontSize = 14.sp, modifier = Modifier.weight(1f))
    }
}
