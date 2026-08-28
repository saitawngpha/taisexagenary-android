package com.saitawngpha.taisexagenary.presentation.lakjeng

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.saitawngpha.taisexagenary.domain.calendar.LakJeng
import com.saitawngpha.taisexagenary.presentation.components.DatePickerCard
import com.saitawngpha.taisexagenary.presentation.components.NumberStepper
import com.saitawngpha.taisexagenary.presentation.components.ReportCard
import com.saitawngpha.taisexagenary.presentation.components.ReportRow
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.SegmentedControl

class LakJengScreen : Screen {
    @Composable
    override fun Content() {
        val model = koinScreenModel<LakJengScreenModel>()
        val state by model.state.collectAsState()

        ScreenContainer {
            SegmentedControl(
                options = LakJengMode.entries,
                selected = state.mode,
                label = { it.label },
                onSelect = model::setMode,
            )

            when (state.mode) {
                LakJengMode.YEAR -> {
                    NumberStepper(
                        displayValue = state.taiYear,
                        caption = "Tai year",
                        onPrevious = model::previousYear,
                        onNext = model::nextYear,
                    )
                    YearResult(state.taiYear)
                }
                LakJengMode.DATE -> {
                    DatePickerCard(date = state.date, onDateChange = model::setDate)
                    DateResult(state.date)
                }
            }
        }
    }
}

@Composable
private fun YearResult(taiYear: Int) {
    val r = LakJeng.calculate(taiYear)
    ReportCard(
        "Cycle names", Icons.Filled.AutoAwesome,
        listOf(
            ReportRow("Year cycle", "${r.yearMother}-${r.yearChild}", highlight = true),
            ReportRow("Day cycle", "${r.mother}-${r.child}  (${r.index}/60)", highlight = true),
            ReportRow("Weekday", r.weekday),
        ),
    )
    ReportCard(
        "Ahargaṇa (step by step)", Icons.Filled.Functions,
        listOf(
            ReportRow("Calc year Y", "${r.y}  (= T − 1)", mono = true),
            ReportRow("Correction C", "${r.c}", mono = true),
            ReportRow("Numerator N", "${r.n}", mono = true),
            ReportRow("N ÷ 800", "Q ${r.q}, rem ${r.oldPos} (new ${r.newPos})", mono = true),
            ReportRow("Elapsed days A", "${r.a}", highlight = true, mono = true),
            ReportRow("Missing M", "${r.m} → D ${r.dMiss}, P ${r.pMiss}", mono = true),
            ReportRow("Lunar months", "${r.months} done, pos ${r.monthPos}", mono = true),
        ),
    )
}

@Composable
private fun DateResult(date: java.time.LocalDate) {
    val a = LakJeng.aForDate(date.year, date.monthValue, date.dayOfMonth)
    val idx = LakJeng.dayIndexFromA(a)
    val names = LakJeng.dayNames(idx)
    ReportCard(
        "Day via bridge", Icons.Filled.WbSunny,
        listOf(
            ReportRow("Weekday", LakJeng.weekdayFromA(a)),
            ReportRow("Elapsed days A", "$a", mono = true),
            ReportRow("Day cycle", "${names.first}-${names.second}  (${idx}/60)", highlight = true),
        ),
    )
}
