package com.saitawngpha.taisexagenary.presentation.sakkaraj

import cafe.adriel.voyager.core.model.ScreenModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate

/** Chula Sakarat (Sakkaraj) era screen state. */
class SakkarajScreenModel : ScreenModel {
    private val _date = MutableStateFlow(LocalDate.now())
    val date: StateFlow<LocalDate> = _date.asStateFlow()

    fun setDate(date: LocalDate) { _date.value = date }
    fun reset() { _date.value = LocalDate.now() }
}
