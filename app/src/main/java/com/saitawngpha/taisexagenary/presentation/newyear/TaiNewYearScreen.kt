package com.saitawngpha.taisexagenary.presentation.newyear

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.domain.calendar.MyanmarCalendar
import com.saitawngpha.taisexagenary.domain.calendar.Sakkaraj
import com.saitawngpha.taisexagenary.domain.calendar.ShanDate
import com.saitawngpha.taisexagenary.domain.model.HeavenlyStem
import com.saitawngpha.taisexagenary.presentation.components.CardHeader
import com.saitawngpha.taisexagenary.presentation.components.InfoNote
import com.saitawngpha.taisexagenary.presentation.components.NumberStepper
import com.saitawngpha.taisexagenary.presentation.components.ReportCard
import com.saitawngpha.taisexagenary.presentation.components.ReportRow
import com.saitawngpha.taisexagenary.presentation.components.ScreenContainer
import com.saitawngpha.taisexagenary.presentation.components.TaiCard
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

class TaiNewYearScreen : Screen {
    @Composable
    override fun Content() {
        val model = koinScreenModel<TaiNewYearScreenModel>()
        val shanYear by model.shanYear.collectAsState()

        ScreenContainer {
            TodayCard(model.todayMD)
            NumberStepper(
                displayValue = shanYear,
                caption = "Tai / Shan year",
                onPrevious = model::previous,
                onNext = model::next,
            )
            YearNameCard(shanYear)
            BoundariesCard(shanYear)
            InfoNote(
                "The Tai year turns at Lun Ceng (လိူၼ်ၸဵင်, month 1) waxing 1 — the Tai lunar month count. This is not Songkran/Thingyan (the April solar new year) nor the Chinese Lichun. Tai New Year falls around Nov–Dec.",
                Icons.Filled.Info,
            )
        }
    }
}

@Composable
private fun TodayCard(md: MyanmarCalendar.MDate) {
    val sm = ShanDate.shanMonth(md.month)
    val sy = ShanDate.shanYear(md)
    val phase = ShanDate.moonPhaseLatin[md.moonPhase]
    val phaseShan = ShanDate.moonPhaseShan[md.moonPhase]
    val hasDay = md.moonPhase == 0 || md.moonPhase == 2
    val dayText = if (hasDay) "$phase ${md.fortnightDay}" else phase
    val shanText = if (hasDay) "$phaseShan ${md.fortnightDay}" else phaseShan

    TaiCard {
        CardHeader("Today", Icons.Filled.WbSunny)
        Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text("Tai year", color = AppTheme.textSecondary, fontSize = 14.sp)
                Spacer(Modifier.weight(1f))
                Text(
                    "ပီႊတႆး $sy ၼီႈ",
                    color = AppTheme.gold,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
            Divider()
            InfoRow("Tai month", "${ShanDate.monthLatin[sm]} ($sm) · ${ShanDate.monthShan[sm]}")
            InfoRow("Moon", "$dayText · $shanText")
            InfoRow("Chula Sakarat", "CS ${md.myanmarYear}")
            InfoRow("CS year", MyanmarCalendar.yearTypeName(md.yearType))
            InfoRow("CS days", "${MyanmarCalendar.yearLength(md.yearType)} days")
            if (ShanDate.isTaiNewYear(md)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Celebration, contentDescription = null, tint = AppTheme.gold, modifier = Modifier.width(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Today is Tai New Year!", color = AppTheme.gold, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun YearNameCard(shanYear: Int) {
    val n = ShanDate.yearName(shanYear)
    TaiCard(padding = 20.dp) {
        Column(
            Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                "${n.mae}-${n.luk}".uppercase(),
                color = AppTheme.gold,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center,
            )
            Text("${n.maeShan}${n.lukShan} · ${n.animalShan}", color = AppTheme.textPrimary, fontSize = 20.sp)
            Text(
                "${HeavenlyStem.at(shanYear - 4).element.englishName} ${n.animal}",
                color = AppTheme.textSecondary,
                fontSize = 14.sp,
            )
        }
    }
}

@Composable
private fun BoundariesCard(shanYear: Int) {
    val begin = ShanDate.taiNewYearJDN(shanYear)
    val next = ShanDate.taiNewYearJDN(shanYear + 1)
    val rows = buildList {
        if (begin != null) add(ReportRow("Begins", dateString(begin), highlight = true))
        if (next != null) {
            add(ReportRow("Ends (eve of)", dateString(next - 1)))
            add(ReportRow("Next New Year", dateString(next)))
        }
        if (begin != null && next != null) add(ReportRow("Length", "${next - begin} days"))
    }
    ReportCard("Tai year $shanYear", Icons.Filled.EventAvailable, rows)
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(verticalAlignment = Alignment.Top) {
        Text(label, color = AppTheme.textSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.width(112.dp))
        Text(value, color = AppTheme.textPrimary, fontSize = 14.sp, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun Divider() {
    Box(Modifier.fillMaxWidth().height(1.dp).background(AppTheme.hairline))
}

private fun dateString(jdn: Int): String {
    val g = Sakkaraj.gregorian(fromJDN = jdn)
    val date = LocalDate.of(g.year, g.month, g.day)
    val weekday = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    val month = date.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    return "$weekday, ${date.dayOfMonth} $month ${g.year}"
}
