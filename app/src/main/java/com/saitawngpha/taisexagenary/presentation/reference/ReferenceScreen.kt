package com.saitawngpha.taisexagenary.presentation.reference

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.domain.model.EarthlyBranch
import com.saitawngpha.taisexagenary.domain.model.HeavenlyStem
import com.saitawngpha.taisexagenary.presentation.components.Chip
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.SectionLabel
import com.saitawngpha.taisexagenary.presentation.components.TaiCard

class ReferenceScreen : Screen {
    @Composable
    override fun Content() {
        ScreenContainer(spacing = 12.dp) {
            SectionLabel("The 10 stems", "mae · mother of the year")
            HeavenlyStem.all.forEach { StemRow(it) }
            Spacer(Modifier.width(0.dp))
            SectionLabel("The 12 animals", "luk · child of the year")
            EarthlyBranch.all.forEach { BranchRow(it) }
        }
    }
}

@Composable
private fun StemRow(stem: HeavenlyStem) {
    TaiCard(cornerRadius = 16.dp, padding = 14.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${stem.index + 1}", color = AppTheme.textSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.width(20.dp))
            Spacer(Modifier.width(14.dp))
            Text(stem.chinese, color = stem.element.color, fontSize = 32.sp, fontFamily = FontFamily.Serif, modifier = Modifier.width(44.dp))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(stem.taiName, color = AppTheme.textPrimary, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                    if (stem.variant != null) {
                        Spacer(Modifier.width(6.dp))
                        Text("(${stem.variant})", color = AppTheme.textSecondary, fontSize = 12.sp)
                    }
                }
                Text("${stem.chinese} ${stem.pinyin}", color = AppTheme.textSecondary, fontSize = 12.sp)
            }
            Chip("${stem.element.englishName} ${stem.polarity.englishName}", stem.element.color, stem.element.icon)
        }
    }
}

@Composable
private fun BranchRow(branch: EarthlyBranch) {
    TaiCard(cornerRadius = 16.dp, padding = 14.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("${branch.index + 1}", color = AppTheme.textSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.width(20.dp))
            Spacer(Modifier.width(14.dp))
            Text(branch.chinese, color = AppTheme.gold, fontSize = 32.sp, fontFamily = FontFamily.Serif, modifier = Modifier.width(44.dp))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(branch.taiName, color = AppTheme.textPrimary, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                    if (branch.variant != null) {
                        Spacer(Modifier.width(6.dp))
                        Text("(${branch.variant})", color = AppTheme.textSecondary, fontSize = 12.sp)
                    }
                }
                Text("${branch.chinese} ${branch.pinyin}", color = AppTheme.textSecondary, fontSize = 12.sp)
            }
            Chip(branch.animal, AppTheme.goldSoft)
        }
    }
}
