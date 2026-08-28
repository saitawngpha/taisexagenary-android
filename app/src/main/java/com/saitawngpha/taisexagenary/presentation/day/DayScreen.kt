package com.saitawngpha.taisexagenary.presentation.day

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.saitawngpha.taisexagenary.domain.model.CalendarSystem
import com.saitawngpha.taisexagenary.presentation.components.DatePickerCard
import com.saitawngpha.taisexagenary.presentation.components.InfoNote
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.TermHeroCard
import java.time.format.TextStyle
import java.util.Locale

class DayScreen : Screen {
    @Composable
    override fun Content() {
        val model = koinScreenModel<DayScreenModel>()
        val state by model.state.collectAsState()

        ScreenContainer {
            DatePickerCard(
                date = state.date,
                onDateChange = model::setDate,
                caption = dateCaption(state.date, state.system),
            )
            TermHeroCard(state.day)
            InfoNote(
                "The day wheel is a continuous 60-count — it never resets at new year, month, or any boundary. This is the oldest use of the cycle: naming days.",
                Icons.Filled.AllInclusive,
            )
        }
    }
}

/** e.g. "Sun, 23 August 2569 BE". */
private fun dateCaption(date: java.time.LocalDate, system: CalendarSystem): String {
    val weekday = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    val month = date.month.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
    val year = system.displayYear(fromGregorian = date.year)
    return "$weekday, ${date.dayOfMonth} $month $year ${system.abbreviation}"
}
