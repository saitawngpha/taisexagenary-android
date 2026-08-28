package com.saitawngpha.taisexagenary.presentation.lakni

import cafe.adriel.voyager.core.model.ScreenModel
import com.saitawngpha.taisexagenary.domain.calendar.LakNi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

data class LakNiState(
    val date: LocalDate = LocalDate.now(),
    val boundary: LakNi.Boundary = LakNi.Boundary.SONGKRAN,
    val assamTime: Boolean = false,
)

/** Tai Ahom Lak-Ni converter state. */
class LakNiScreenModel : ScreenModel {
    private val _state = MutableStateFlow(LakNiState())
    val state: StateFlow<LakNiState> = _state.asStateFlow()

    fun setDate(date: LocalDate) { _state.value = _state.value.copy(date = date) }
    fun setBoundary(b: LakNi.Boundary) { _state.value = _state.value.copy(boundary = b) }
    fun setAssamTime(on: Boolean) { _state.value = _state.value.copy(assamTime = on) }
    fun reset() { _state.value = _state.value.copy(date = LocalDate.now()) }
}
