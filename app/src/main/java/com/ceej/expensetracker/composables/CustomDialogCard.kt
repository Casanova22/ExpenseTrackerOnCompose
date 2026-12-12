package com.ceej.expensetracker.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke

enum class DialogStatus {
    SUCCESS,
    ERROR,
    WARNING,
    INFO
}
@Composable
fun CustomDialogCard(
    title: String,
    message: String,
    onDismissRequest: () -> Unit,
    confirmText: String? = "OK",
    onConfirm: () -> Unit = onDismissRequest,
    status: DialogStatus? = null
) {
    val indicatorBackground = when (status) {
        DialogStatus.SUCCESS -> MaterialTheme.colorScheme.primaryContainer
        DialogStatus.ERROR -> MaterialTheme.colorScheme.errorContainer
        DialogStatus.WARNING -> Color(0xFFFFF0D6)
        DialogStatus.INFO -> Color(0xFFE3F0FA)
        null -> Color.Transparent
    }

    val indicatorColor = when (status) {
        DialogStatus.SUCCESS -> MaterialTheme.colorScheme.primary
        DialogStatus.ERROR -> MaterialTheme.colorScheme.error
        DialogStatus.WARNING -> Color(0xFFB7791F)
        DialogStatus.INFO -> Color(0xFF3976A8)
        null -> Color.Transparent
    }

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 360.dp)
                .padding(horizontal = 24.dp),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (status != null) {
                    Box(
                        modifier = Modifier
                            .size(65.dp)
                            .background(
                                color = indicatorBackground,
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(40.dp)) {
                            val path = Path().apply {
                                when (status) {
                                    DialogStatus.SUCCESS -> {
                                        moveTo(size.width * 0.18f, size.height * 0.52f)
                                        lineTo(size.width * 0.42f, size.height * 0.75f)
                                        lineTo(size.width * 0.84f, size.height * 0.28f)
                                    }

                                    DialogStatus.ERROR -> {
                                        moveTo(size.width * 0.25f, size.height * 0.25f)
                                        lineTo(size.width * 0.75f, size.height * 0.75f)
                                        moveTo(size.width * 0.75f, size.height * 0.25f)
                                        lineTo(size.width * 0.25f, size.height * 0.75f)
                                    }

                                    DialogStatus.WARNING -> {
                                        moveTo(size.width * 0.5f, size.height * 0.12f)
                                        lineTo(size.width * 0.88f, size.height * 0.82f)
                                        lineTo(size.width * 0.12f, size.height * 0.82f)
                                        close()

                                        moveTo(size.width * 0.5f, size.height * 0.35f)
                                        lineTo(size.width * 0.5f, size.height * 0.58f)
                                        moveTo(size.width * 0.5f, size.height * 0.70f)
                                        lineTo(size.width * 0.5f, size.height * 0.71f)
                                    }

                                    DialogStatus.INFO -> {
                                        moveTo(size.width * 0.5f, size.height * 0.35f)
                                        lineTo(size.width * 0.5f, size.height * 0.72f)
                                        moveTo(size.width * 0.5f, size.height * 0.15f)
                                        lineTo(size.width * 0.5f, size.height * 0.16f)
                                    }
                                }
                            }

                            drawPath(
                                path = path,
                                color = indicatorColor,
                                style = Stroke(
                                    width = 5.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                            )
                        }
                    }
                }
                Text(
                    text = title,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = message,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                if (confirmText != null) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = onConfirm
                        ) {
                            Text(
                                text = confirmText,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}