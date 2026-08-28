package com.saitawngpha.taisexagenary.navigation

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saitawngpha.taisexagenary.core.theme.AppTheme

/** The sliding side-menu panel: a branded header and grouped destination rows. */
@Composable
fun SideMenu(selected: Destination, onSelect: (Destination) -> Unit) {
    Column(
        Modifier
            .width(300.dp)
            .fillMaxHeight()
            .background(AppTheme.menuBackground),
    ) {
        Header()
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Destination.Section.entries.forEach { section ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        section.title.uppercase(),
                        color = AppTheme.textTertiary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp,
                        modifier = Modifier.padding(start = 24.dp, bottom = 2.dp),
                    )
                    Destination.items(section).forEach { dest ->
                        MenuRow(dest, dest == selected) { onSelect(dest) }
                    }
                }
            }
        }
        Text(
            "Anchored to 4 CE = kap-chai (甲子)",
            color = AppTheme.textTertiary,
            fontSize = 11.sp,
            modifier = Modifier.padding(20.dp),
        )
    }
}

@Composable
private fun Header() {
    Box(
        Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(listOf(AppTheme.gold.copy(alpha = 0.16f), Color.Transparent)),
            )
            .padding(start = 20.dp, end = 20.dp, top = 56.dp, bottom = 18.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(AppTheme.gold.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    "干支",
                    color = AppTheme.gold,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                )
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    "Tai Sexagenary",
                    color = AppTheme.textPrimary,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    "mae × luk · the 60 cycle",
                    color = AppTheme.textSecondary,
                    fontSize = 12.sp,
                )
            }
        }
    }
}

@Composable
private fun MenuRow(dest: Destination, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier
            .padding(horizontal = 12.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) AppTheme.gold.copy(alpha = 0.14f) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (isSelected) {
            Box(
                Modifier
                    .width(3.dp)
                    .height(22.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(AppTheme.gold),
            )
            Spacer(Modifier.width(11.dp))
        } else {
            Spacer(Modifier.width(14.dp))
        }
        Icon(
            dest.icon,
            contentDescription = null,
            tint = if (isSelected) AppTheme.gold else AppTheme.textSecondary,
            modifier = Modifier.size(22.dp),
        )
        Spacer(Modifier.width(14.dp))
        Column {
            Text(
                dest.title,
                color = AppTheme.textPrimary,
                fontSize = 16.sp,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            )
            Text(
                dest.subtitle,
                color = AppTheme.textSecondary,
                fontSize = 11.sp,
                maxLines = 1,
            )
        }
    }
}
