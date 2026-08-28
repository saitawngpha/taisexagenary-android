package com.saitawngpha.taisexagenary.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Grid4x4
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.graphics.vector.ImageVector
import cafe.adriel.voyager.core.screen.Screen
import com.saitawngpha.taisexagenary.presentation.about.AboutScreen
import com.saitawngpha.taisexagenary.presentation.cycle.CycleScreen
import com.saitawngpha.taisexagenary.presentation.day.DayScreen
import com.saitawngpha.taisexagenary.presentation.lakjeng.LakJengScreen
import com.saitawngpha.taisexagenary.presentation.lakni.LakNiScreen
import com.saitawngpha.taisexagenary.presentation.newyear.TaiNewYearScreen
import com.saitawngpha.taisexagenary.presentation.reference.ReferenceScreen
import com.saitawngpha.taisexagenary.presentation.sakkaraj.SakkarajScreen
import com.saitawngpha.taisexagenary.presentation.year.YearScreen

/** A top-level screen reachable from the side menu. */
enum class Destination(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val section: Section,
    val screen: () -> Screen,
) {
    TAI_NEW_YEAR("Tai New Year", "Lun Ceng waxing 1, not Songkran", Icons.Filled.Celebration, Section.LOOKUPS, { TaiNewYearScreen() }),
    YEAR("Tai Year", "mae × luk by year", Icons.Filled.CalendarMonth, Section.LOOKUPS, { YearScreen() }),
    DAY("Tai Day", "the continuous day cycle", Icons.Filled.WbSunny, Section.LOOKUPS, { DayScreen() }),
    LAK_NI("Lak-Ni", "Tai Ahom · Me-Pi & era", Icons.Filled.MenuBook, Section.METHODS, { LakNiScreen() }),
    LAK_JENG("Lak Jeng", "Shan ahargaṇa method", Icons.Filled.Functions, Section.METHODS, { LakJengScreen() }),
    SAKKARAJ("Sakkaraj", "Chula Sakarat era engine", Icons.Filled.History, Section.METHODS, { SakkarajScreen() }),
    CYCLE("The 60 Cycle", "all 60 terms", Icons.Filled.Grid4x4, Section.LEARN, { CycleScreen() }),
    REFERENCE("Reference", "the 10 stems & 12 animals", Icons.Filled.AutoAwesome, Section.LEARN, { ReferenceScreen() }),
    ABOUT("About", "the cycle & research", Icons.Filled.Info, Section.LEARN, { AboutScreen() }),
    ;

    enum class Section(val title: String) {
        LOOKUPS("Lookups"),
        METHODS("Tai methods"),
        LEARN("Learn"),
    }

    companion object {
        fun items(section: Section): List<Destination> = entries.filter { it.section == section }
    }
}
