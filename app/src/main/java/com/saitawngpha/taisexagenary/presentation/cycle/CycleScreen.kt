package com.saitawngpha.taisexagenary.presentation.cycle

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.data.SettingsRepository
import com.saitawngpha.taisexagenary.domain.model.CalendarSystem
import com.saitawngpha.taisexagenary.domain.model.SexagenaryYear
import com.saitawngpha.taisexagenary.domain.model.taiName
import org.koin.compose.koinInject

class CycleScreen : Screen {
    @Composable
    override fun Content() {
        val settings = koinInject<SettingsRepository>()
        val system by settings.calendarSystem.collectAsState()

        val currentYear = SettingsRepository.currentGregorianYear
        val currentPosition = (((currentYear - 4) % 60) + 60) % 60
        val cycleStart = currentYear - currentPosition
        val terms = (0 until 60).map { SexagenaryYear(cycleStart + it) }

        val gridState = rememberLazyGridState()
        LaunchedEffect(Unit) {
            // Center the current year: scroll so it sits a couple of rows down.
            val target = (currentPosition - 4).coerceAtLeast(0)
            gridState.animateScrollToItem(target)
        }

        LazyVerticalGrid(
            state = gridState,
            columns = GridCells.Adaptive(minSize = 104.dp),
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            itemsIndexed(terms) { _, term ->
                CycleCell(term, term.gregorianYear == currentYear, system)
            }
        }
    }
}

@Composable
private fun CycleCell(term: SexagenaryYear, isCurrent: Boolean, system: CalendarSystem) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(if (isCurrent) AppTheme.gold.copy(alpha = 0.18f) else Color.White.copy(alpha = 0.05f))
            .border(
                width = if (isCurrent) 2.dp else 0.dp,
                color = if (isCurrent) AppTheme.gold else Color.Transparent,
                shape = RoundedCornerShape(14.dp),
            )
            .padding(vertical = 12.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Text("${term.cyclePosition + 1}", color = AppTheme.textSecondary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text(
            term.stem.chinese + term.branch.chinese,
            color = term.stem.element.color,
            fontSize = 20.sp,
            fontFamily = FontFamily.Serif,
        )
        Text(
            term.taiName,
            color = AppTheme.textPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            textAlign = TextAlign.Center,
        )
        Text(
            "${system.displayYear(fromGregorian = term.gregorianYear)}",
            color = AppTheme.textSecondary,
            fontSize = 11.sp,
        )
    }
}
