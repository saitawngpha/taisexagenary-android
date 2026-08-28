package com.saitawngpha.taisexagenary.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.core.theme.cardSurface

/** A rounded, translucent card container with a hairline border. */
@Composable
fun TaiCard(
    modifier: Modifier = Modifier,
    cornerRadius: androidx.compose.ui.unit.Dp = AppTheme.corner,
    padding: androidx.compose.ui.unit.Dp = 18.dp,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit,
) {
    Column(
        modifier
            .fillMaxWidth()
            .cardSurface(cornerRadius)
            .border(1.dp, AppTheme.hairline, RoundedCornerShape(cornerRadius))
            .padding(padding),
        content = content,
    )
}

/** A card header with a gold icon + title, matching the iOS `Label(...).foregroundStyle(gold)`. */
@Composable
fun CardHeader(title: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = AppTheme.gold, modifier = Modifier.width(22.dp))
        Spacer(Modifier.width(8.dp))
        Text(title, color = AppTheme.gold, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
    }
}

/** A labeled row inside a [ReportCard]. */
data class ReportRow(
    val label: String,
    val value: String,
    val highlight: Boolean = false,
    val mono: Boolean = false,
)

/** A titled card laying out a set of label/value rows — used by the calculator screens. */
@Composable
fun ReportCard(title: String, icon: ImageVector, rows: List<ReportRow>) {
    TaiCard {
        CardHeader(title, icon)
        Column(
            Modifier.padding(top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            rows.forEach { row ->
                Row(verticalAlignment = Alignment.Top) {
                    Text(
                        row.label,
                        color = AppTheme.textSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.width(120.dp),
                    )
                    Text(
                        row.value,
                        color = if (row.highlight) AppTheme.gold else AppTheme.textPrimary,
                        fontSize = 14.sp,
                        fontFamily = if (row.mono) FontFamily.Monospace else FontFamily.Default,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

/** A soft info footnote with a leading icon. */
@Composable
fun InfoNote(text: String, icon: ImageVector) {
    TaiCard(padding = 16.dp) {
        Row(verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = AppTheme.textSecondary, modifier = Modifier.width(20.dp))
            Spacer(Modifier.width(10.dp))
            Text(text, color = AppTheme.textSecondary, fontSize = 13.sp)
        }
    }
}

/** A left-aligned section label used above lists. */
@Composable
fun SectionLabel(title: String, subtitle: String? = null) {
    Column(Modifier.fillMaxWidth()) {
        Text(title, color = AppTheme.textPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        if (subtitle != null) {
            Text(subtitle, color = AppTheme.gold, fontSize = 14.sp)
        }
    }
}

/** Small tinted pill badge (element chip etc.). */
@Composable
fun Chip(text: String, tint: androidx.compose.ui.graphics.Color, icon: ImageVector? = null) {
    Row(
        Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(tint.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.width(16.dp))
            Spacer(Modifier.width(6.dp))
        }
        Text(text, color = tint, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}
