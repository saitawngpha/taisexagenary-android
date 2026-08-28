package com.saitawngpha.taisexagenary.presentation.lakjeng

import cafe.adriel.voyager.core.model.ScreenModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

enum class LakJengMode(val label: String) { YEAR("Tai year"), DATE("Date") }

data class LakJengState(
    val mode: LakJengMode = LakJengMode.YEAR,
    val taiYear: Int = currentTaiYear(),
    val date: LocalDate = LocalDate.now(),
) {
    companion object {
        /** Nominal early-December boundary: T ≈ AD + 95 (94 before Dec 5). */
        fun currentTaiYear(): Int {
            val now = LocalDate.now()
            val afterBoundary = now.monthValue > 12 ||
                (now.monthValue == 12 && now.dayOfMonth >= 5)
            return now.year + if (afterBoundary) 95 else 94
        }
    }
}

/** Shan Lak Jeng calculator state. */
class LakJengScreenModel : ScreenModel {
    private val _state = MutableStateFlow(LakJengState())
    val state: StateFlow<LakJengState> = _state.asStateFlow()

    fun setMode(mode: LakJengMode) { _state.value = _state.value.copy(mode = mode) }
    fun previousYear() { _state.value = _state.value.copy(taiYear = _state.value.taiYear - 1) }
    fun nextYear() { _state.value = _state.value.copy(taiYear = _state.value.taiYear + 1) }
    fun setDate(date: LocalDate) { _state.value = _state.value.copy(date = date) }
}
