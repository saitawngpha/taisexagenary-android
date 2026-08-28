package com.saitawngpha.taisexagenary.presentation.newyear

import cafe.adriel.voyager.core.model.ScreenModel
import com.saitawngpha.taisexagenary.domain.calendar.MyanmarCalendar
import com.saitawngpha.taisexagenary.domain.calendar.ShanDate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

/** Tai (Shan) New Year — driven by the Tai lunar month count, not Songkran. */
class TaiNewYearScreenModel : ScreenModel {
    /** Today's Myanmar date, recomputed once at construction. */
    val todayMD: MyanmarCalendar.MDate = run {
        val now = LocalDate.now()
        MyanmarCalendar.from(now.year, now.monthValue, now.dayOfMonth)
    }

    private val _shanYear = MutableStateFlow(ShanDate.shanYear(todayMD))
    val shanYear: StateFlow<Int> = _shanYear.asStateFlow()

    fun previous() { _shanYear.value -= 1 }
    fun next() { _shanYear.value += 1 }
    fun reset() { _shanYear.value = ShanDate.shanYear(todayMD) }
}
