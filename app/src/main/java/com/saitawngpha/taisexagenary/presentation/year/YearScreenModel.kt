package com.saitawngpha.taisexagenary.presentation.year

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.saitawngpha.taisexagenary.data.SettingsRepository
import com.saitawngpha.taisexagenary.domain.model.CalendarSystem
import com.saitawngpha.taisexagenary.domain.model.SexagenaryYear
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class YearState(
    val gregorianYear: Int = SettingsRepository.currentGregorianYear,
    val system: CalendarSystem = CalendarSystem.GREGORIAN,
) {
    val sexYear: SexagenaryYear get() = SexagenaryYear(gregorianYear)
}

/** Holds the selected Gregorian year; the display calendar only changes the label. */
class YearScreenModel(private val settings: SettingsRepository) : ScreenModel {
    private val _year = MutableStateFlow(SettingsRepository.currentGregorianYear)

    private val range = 1..9999

    val state: StateFlow<YearState> =
        combine(_year, settings.calendarSystem) { year, system -> YearState(year, system) }
            .stateIn(screenModelScope, SharingStarted.WhileSubscribed(5000), YearState())

    fun previous() { _year.value = (_year.value - 1).coerceIn(range) }
    fun next() { _year.value = (_year.value + 1).coerceIn(range) }
    fun reset() { _year.value = SettingsRepository.currentGregorianYear }

    /** Commit a value typed in the *display* system, converting back to Gregorian. */
    fun commitDisplay(displayYear: Int) {
        val gregorian = settings.calendarSystem.value.gregorianYear(fromDisplay = displayYear)
        _year.value = gregorian.coerceIn(range)
    }
}
