package com.saitawngpha.taisexagenary.presentation.day

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.saitawngpha.taisexagenary.data.SettingsRepository
import com.saitawngpha.taisexagenary.domain.model.CalendarSystem
import com.saitawngpha.taisexagenary.domain.model.SexagenaryDay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate

data class DayState(
    val date: LocalDate = LocalDate.now(),
    val system: CalendarSystem = CalendarSystem.GREGORIAN,
) {
    val day: SexagenaryDay get() = SexagenaryDay.of(date)
}

/** The continuous day cycle — a pure Julian-Day-Number lookup, no new-year boundary. */
class DayScreenModel(settings: SettingsRepository) : ScreenModel {
    private val _date = MutableStateFlow(LocalDate.now())

    val state: StateFlow<DayState> =
        combine(_date, settings.calendarSystem) { date, system -> DayState(date, system) }
            .stateIn(screenModelScope, SharingStarted.WhileSubscribed(5000), DayState())

    fun setDate(date: LocalDate) { _date.value = date }
    fun previous() { _date.value = _date.value.minusDays(1) }
    fun next() { _date.value = _date.value.plusDays(1) }
    fun reset() { _date.value = LocalDate.now() }
}
