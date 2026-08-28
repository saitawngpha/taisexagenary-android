package com.saitawngpha.taisexagenary.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.saitawngpha.taisexagenary.domain.model.CalendarSystem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

private val Context.dataStore by preferencesDataStore(name = "settings")

/**
 * App-wide, persisted user settings. Mirrors the iOS `AppSettings` @Observable:
 * a persisted [CalendarSystem] plus the current Gregorian year computed
 * independently of the device locale calendar.
 */
class SettingsRepository(context: Context) {
    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val key = stringPreferencesKey("calendarSystem")

    private val _calendarSystem = MutableStateFlow(CalendarSystem.GREGORIAN)

    /** The calendar system used to display and enter years. Persisted. */
    val calendarSystem: StateFlow<CalendarSystem> = _calendarSystem.asStateFlow()

    init {
        scope.launch {
            appContext.dataStore.data.collect { p ->
                _calendarSystem.value =
                    p[key]?.let { runCatching { CalendarSystem.valueOf(it) }.getOrNull() }
                        ?: CalendarSystem.GREGORIAN
            }
        }
    }

    fun setCalendarSystem(system: CalendarSystem) {
        _calendarSystem.value = system
        scope.launch {
            appContext.dataStore.edit { it[key] = system.name }
        }
    }

    companion object {
        /** The current year as a true Gregorian year, independent of device locale. */
        val currentGregorianYear: Int
            get() = LocalDate.now().year
    }
}
