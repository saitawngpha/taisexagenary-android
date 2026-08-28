package com.saitawngpha.taisexagenary.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerColors
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import java.time.LocalDate
import java.time.ZoneOffset

/**
 * A graphical Material3 date picker in a card, with an optional caption line.
 * Emits the selected [LocalDate] (read on UTC so the calendar day never shifts).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerCard(
    date: LocalDate,
    onDateChange: (LocalDate) -> Unit,
    caption: String? = null,
) {
    val state = androidx.compose.material3.rememberDatePickerState(
        initialSelectedDateMillis = date.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli(),
    )

    // The collector below is launched once (keyed on the stable `state`), so it
    // must read the *current* date/callback rather than the values captured at
    // launch — otherwise returning to the originally-loaded date compares against
    // a stale value and no update fires.
    val currentDate by rememberUpdatedState(date)
    val currentOnChange by rememberUpdatedState(onDateChange)

    // Keep the picker in sync when the date is set externally (e.g. "Today").
    LaunchedEffect(date) {
        val millis = date.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli()
        if (state.selectedDateMillis != millis) state.selectedDateMillis = millis
    }

    // Push user selections back up.
    LaunchedEffect(state) {
        snapshotFlow { state.selectedDateMillis }.collect { millis ->
            if (millis != null) {
                val picked = java.time.Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate()
                if (picked != currentDate) currentOnChange(picked)
            }
        }
    }

    TaiCard(padding = 8.dp) {
        // A bounded height keeps the year-picker overlay from expanding to
        // infinity inside the screen's verticalScroll (which would draw the
        // year grid on top of the month grid).
        DatePicker(
            state = state,
            modifier = Modifier.height(472.dp),
            showModeToggle = true,
            title = null,
            headline = null,
            colors = pickerColors(),
        )
        if (caption != null) {
            Text(
                caption,
                color = AppTheme.gold,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, end = 12.dp, bottom = 8.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun pickerColors(): DatePickerColors = DatePickerDefaults.colors(
    // Opaque so the year-picker overlay fully covers the month grid beneath it.
    containerColor = AppTheme.surfaceElevated,
    titleContentColor = AppTheme.textSecondary,
    headlineContentColor = AppTheme.textPrimary,
    weekdayContentColor = AppTheme.textSecondary,
    subheadContentColor = AppTheme.textSecondary,
    yearContentColor = AppTheme.textPrimary,
    currentYearContentColor = AppTheme.gold,
    selectedYearContainerColor = AppTheme.gold,
    dayContentColor = AppTheme.textPrimary,
    selectedDayContainerColor = AppTheme.gold,
    selectedDayContentColor = Color(0xFF221A05),
    todayContentColor = AppTheme.gold,
    todayDateBorderColor = AppTheme.gold,
    navigationContentColor = AppTheme.textPrimary,
)
