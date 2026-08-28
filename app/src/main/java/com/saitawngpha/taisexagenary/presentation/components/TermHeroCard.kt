package com.saitawngpha.taisexagenary.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.domain.model.SexagenaryTerm
import com.saitawngpha.taisexagenary.domain.model.elementAnimal
import com.saitawngpha.taisexagenary.domain.model.taiName

/**
 * The headline card for any sexagenary term (a year or a day): the Tai name,
 * the element-animal, the stem/branch glyphs, and the 60-cycle position.
 */
@Composable
fun TermHeroCard(term: SexagenaryTerm) {
    val stem = term.stem
    val branch = term.branch
    TaiCard(padding = 24.dp) {
        Column(
            Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                term.taiName.uppercase(),
                color = AppTheme.gold,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                letterSpacing = 1.5.sp,
                textAlign = TextAlign.Center,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(branch.icon, contentDescription = null, tint = AppTheme.textPrimary, modifier = Modifier.width(22.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    term.elementAnimal,
                    color = AppTheme.textPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GlyphTile(
                    Modifier.weight(1f),
                    kanji = stem.chinese,
                    latin = stem.taiName,
                    caption = "${stem.element.englishName} · ${stem.polarity.englishName}",
                    tint = stem.element.color,
                    role = "MAE · STEM",
                )
                GlyphTile(
                    Modifier.weight(1f),
                    kanji = branch.chinese,
                    latin = branch.taiName,
                    caption = branch.animal,
                    tint = AppTheme.gold,
                    role = "LUK · BRANCH",
                )
            }
            Text(
                "Position ${term.cyclePosition + 1} of 60",
                color = AppTheme.textSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.White.copy(alpha = 0.06f))
                    .padding(horizontal = 12.dp, vertical = 5.dp),
            )
        }
    }
}

@Composable
private fun GlyphTile(
    modifier: Modifier,
    kanji: String,
    latin: String,
    caption: String,
    tint: Color,
    role: String,
) {
    Column(
        modifier
            .clip(RoundedCornerShape(16.dp))
            .background(tint.copy(alpha = 0.10f))
            .padding(vertical = 16.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(role, color = AppTheme.textSecondary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        Text(kanji, color = tint, fontSize = 46.sp, fontFamily = FontFamily.Serif)
        Text(latin, color = AppTheme.textPrimary, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
        Text(caption, color = AppTheme.textSecondary, fontSize = 12.sp, textAlign = TextAlign.Center)
    }
}
