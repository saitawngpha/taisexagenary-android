package com.saitawngpha.taisexagenary.di

import com.saitawngpha.taisexagenary.data.SettingsRepository
import com.saitawngpha.taisexagenary.presentation.day.DayScreenModel
import com.saitawngpha.taisexagenary.presentation.lakjeng.LakJengScreenModel
import com.saitawngpha.taisexagenary.presentation.lakni.LakNiScreenModel
import com.saitawngpha.taisexagenary.presentation.newyear.TaiNewYearScreenModel
import com.saitawngpha.taisexagenary.presentation.sakkaraj.SakkarajScreenModel
import com.saitawngpha.taisexagenary.presentation.year.YearScreenModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

/** The single Koin module — DI is Koin-exclusive per the enterprise standard. */
val appModule = module {
    single { SettingsRepository(androidContext()) }

    factoryOf(::YearScreenModel)
    factoryOf(::DayScreenModel)
    factoryOf(::TaiNewYearScreenModel)
    factoryOf(::LakNiScreenModel)
    factoryOf(::LakJengScreenModel)
    factoryOf(::SakkarajScreenModel)
}
