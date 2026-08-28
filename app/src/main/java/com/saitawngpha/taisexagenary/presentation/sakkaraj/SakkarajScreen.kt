package com.saitawngpha.taisexagenary.presentation.sakkaraj

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Tag
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.saitawngpha.taisexagenary.domain.calendar.Sakkaraj
import com.saitawngpha.taisexagenary.presentation.components.DatePickerCard
import com.saitawngpha.taisexagenary.presentation.components.ReportCard
import com.saitawngpha.taisexagenary.presentation.components.ReportRow
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

class SakkarajScreen : Screen {
    @Composable
    override fun Content() {
        val model = koinScreenModel<SakkarajScreenModel>()
        val date by model.date.collectAsState()

        val y = date.year
        val m = date.monthValue
        val d = date.dayOfMonth

        ScreenContainer {
            DatePickerCard(date = date, onDateChange = model::setDate)
            ErasCard(y, m, d)
            ThingyanCard(y, m, d)
            ThaiCard(y, m, d)
        }
    }
}

@Composable
private fun ErasCard(y: Int, m: Int, d: Int) {
    val e = Sakkaraj.eras(y, m, d)
    ReportCard(
        "Eras", Icons.Filled.History,
        listOf(
            ReportRow("Chula Sakarat", "CS ${e.cs}", highlight = true),
            ReportRow("Buddhist Era", "${e.beBurma} (Burma) · ${e.beThai} (Thai)"),
            ReportRow("Mahāsakaraj", "Śaka ${e.sakaMaha}"),
            ReportRow("Anjana", "${e.anjana}"),
        ),
    )
}

@Composable
private fun ThingyanCard(y: Int, m: Int, d: Int) {
    val cs = Sakkaraj.csYear(y, m, d)
    val tg = Sakkaraj.thingyan(cs)
    val (type, wasoFullMoon) = Sakkaraj.watatType(cs)
    val rows = buildList {
        add(ReportRow("New Year (atat)", gregorianString(tg.atatDay), highlight = true))
        add(ReportRow("Akya (festival)", gregorianString(tg.akyaDay)))
        add(ReportRow("Year type", type))
        if (wasoFullMoon != null) add(ReportRow("2nd Waso FM", gregorianString(wasoFullMoon)))
    }
    ReportCard("Thingyan & watat (Myanmar)", Icons.Filled.AutoAwesome, rows)
}

@Composable
private fun ThaiCard(y: Int, m: Int, d: Int) {
    val cs = Sakkaraj.csYear(y, m, d)
    val th = Sakkaraj.thaiNewYearIntegers(cs)
    ReportCard(
        "Thai integers (avoman)", Icons.Filled.Tag,
        listOf(
            ReportRow("Ahargaṇa h₀", "${th.ahargana}", mono = true),
            ReportRow("Kammacabala", "${th.kammacabala}  (${if (th.solarLeap) "solar leap" else "normal"})", mono = true),
            ReportRow("Avoman", "${th.avoman}", mono = true),
        ),
    )
}

private fun gregorianString(jdn: Int): String {
    val g = Sakkaraj.gregorian(fromJDN = jdn)
    val date = LocalDate.of(g.year, g.month, g.day)
    val month = date.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    return "${date.dayOfMonth} $month ${g.year}"
}
