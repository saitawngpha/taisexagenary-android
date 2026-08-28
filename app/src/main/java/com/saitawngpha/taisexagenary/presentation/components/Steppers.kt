package com.saitawngpha.taisexagenary.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saitawngpha.taisexagenary.core.theme.AppTheme

/**
 * A large +/- number editor with an optional tap-to-type dialog and a reset
 * affordance. [displayValue] is what the user sees; [onCommitDisplay] receives a
 * typed value in the same display space.
 */
@Composable
fun NumberStepper(
    displayValue: Int,
    caption: String,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onCommitDisplay: ((Int) -> Unit)? = null,
    onReset: (() -> Unit)? = null,
) {
    var editing by remember { mutableStateOf(false) }

    TaiCard(padding = 16.dp) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StepButton(Icons.Filled.ChevronLeft, "Previous", onPrevious)
            Column(
                Modifier.weight(1f).let {
                    if (onCommitDisplay != null) it.clickable { editing = true } else it
                },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    displayValue.toString(),
                    color = AppTheme.textPrimary,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif,
                    textAlign = TextAlign.Center,
                )
                Text(caption, color = AppTheme.textSecondary, fontSize = 12.sp)
            }
            StepButton(Icons.Filled.ChevronRight, "Next", onNext)
        }
        if (onReset != null) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onReset) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, tint = AppTheme.gold, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Today", color = AppTheme.gold, fontSize = 13.sp)
                }
            }
        }
    }

    if (editing && onCommitDisplay != null) {
        NumberEditDialog(
            initial = displayValue,
            caption = caption,
            onDismiss = { editing = false },
            onCommit = {
                onCommitDisplay(it)
                editing = false
            },
        )
    }
}

@Composable
private fun StepButton(icon: androidx.compose.ui.graphics.vector.ImageVector, desc: String, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(icon, contentDescription = desc, tint = AppTheme.gold, modifier = Modifier.size(28.dp))
    }
}

@Composable
private fun NumberEditDialog(
    initial: Int,
    caption: String,
    onDismiss: () -> Unit,
    onCommit: (Int) -> Unit,
) {
    var draft by remember { mutableStateOf(initial.toString()) }
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = { draft.toIntOrNull()?.let(onCommit) ?: onDismiss() }) {
                Text("Done", color = AppTheme.gold)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel", color = AppTheme.textSecondary) } },
        title = { Text("Enter a value") },
        text = {
            Column {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { s -> draft = s.filter { it.isDigit() }.take(6) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    textStyle = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold),
                )
                Spacer(Modifier.size(6.dp))
                Text(caption, color = AppTheme.textSecondary, fontSize = 12.sp)
            }
        },
    )
}
