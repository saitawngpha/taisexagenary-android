package com.saitawngpha.taisexagenary.presentation.lakni

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.domain.calendar.LakNi
import com.saitawngpha.taisexagenary.domain.model.SexagenaryDay
import com.saitawngpha.taisexagenary.presentation.components.DatePickerCard
import com.saitawngpha.taisexagenary.presentation.components.ReportCard
import com.saitawngpha.taisexagenary.presentation.components.ReportRow
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.SegmentedControl
import com.saitawngpha.taisexagenary.presentation.components.TaiCard
import java.time.DayOfWeek

class LakNiScreen : Screen {
    @Composable
    override fun Content() {
        val model = koinScreenModel<LakNiScreenModel>()
        val state by model.state.collectAsState()

        val y = state.date.year
        val m = state.date.monthValue
        val d = state.date.dayOfMonth
        val jdn = SexagenaryDay.julianDayNumber(y, m, d)
        val tz = if (state.assamTime) 5.5 else LakNi.DEFAULT_TZ_HOURS

        ScreenContainer {
            DatePickerCard(date = state.date, onDateChange = model::setDate)

            TaiCard {
                Column {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text("Year turns", color = AppTheme.textSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(8.dp))
                    SegmentedControl(
                        options = LakNi.Boundary.entries,
                        selected = state.boundary,
                        label = { it.name.lowercase().replaceFirstChar { c -> c.uppercase() } },
                        onSelect = model::setBoundary,
                    )
                    Spacer(Modifier.height(12.dp))
                    Box(Modifier.fillMaxWidth().height(1.dp).background(AppTheme.hairline))
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "Assam time (UTC+5:30) for lunar phase",
                            color = AppTheme.textSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f),
                        )
                        Switch(
                            checked = state.assamTime,
                            onCheckedChange = model::setAssamTime,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color(0xFF221A05),
                                checkedTrackColor = AppTheme.gold,
                            ),
                        )
                    }
                }
            }

            YearCard(state.boundary, y, m, d)
            DayCard(jdn, state.date.dayOfWeek)
            LunarCard(jdn, tz, state.assamTime)
        }
    }
}

@Composable
private fun YearCard(boundary: LakNi.Boundary, y: Int, m: Int, d: Int) {
    val ty = LakNi.taiYear(y, m, d, boundary)
    val mePi = LakNi.mePiYear(ty)
    val s = LakNi.structuralYear(ty)
    val cs = LakNi.sakkaraj(ty)
    val sok = ((cs % 10) + 10) % 10
    val animal = if (s.son.contains("(")) s.son.substringAfter("(").dropLast(1) else s.son
    ReportCard(
        "Year", Icons.Filled.CalendarMonth,
        listOf(
            ReportRow("Tai year", "$ty  (turns ${boundary.name.lowercase()})"),
            ReportRow("Lak-Ni (Me-Pi)", "${mePi.position}/60 · ${mePi.name}  (cycle ${mePi.cycle})", highlight = true),
            ReportRow("Year name", "${s.name} — ${s.element} $animal  [${s.chinese}]"),
            ReportRow("Shan variant", "${s.shan}-${animalShort(s.son)}"),
            ReportRow("Sakkaraj", "CS $cs  ·  sok $sok = ${LakNi.sokNames[sok]}"),
        ),
    )
}

@Composable
private fun DayCard(jdn: Int, dow: DayOfWeek) {
    val day = LakNi.daySexagenary(jdn)
    // LakNi.weekdays is Sun..Sat (index 0 = Sunday).
    val weekdayIndex = dow.value % 7 // Monday=1..Sunday=7 → Sunday=0
    ReportCard(
        "Day", Icons.Filled.WbSunny,
        listOf(
            ReportRow("Weekday", LakNi.weekdays[weekdayIndex]),
            ReportRow("Day cycle", "${day.name}  (${day.index}/60)", highlight = true),
            ReportRow("Mother × Son", "${day.mother} × ${day.son}"),
            ReportRow("Julian Day", "$jdn", mono = true),
        ),
    )
}

@Composable
private fun LunarCard(jdn: Int, tz: Double, assam: Boolean) {
    val lunar = LakNi.lunarPhase(jdn, tz)
    val phaseText = lunar.day?.let { "${lunar.phase} day $it" } ?: lunar.phase
    ReportCard(
        "Lunar phase", Icons.Filled.Nightlight,
        listOf(
            ReportRow("Phase", phaseText, highlight = true),
            ReportRow("Reckoning", if (assam) "UTC+5:30 (Assam)" else "UTC+6:30 (Myanmar)"),
        ),
    )
}

private fun animalShort(son: String): String =
    son.substringBefore("/").substringBefore(" ")
