
package com.ceej.expensetracker.composables

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Composable
fun DashboardBackground(
    content: @Composable BoxScope.() -> Unit
) {
    val isDarkTheme = isSystemInDarkTheme()
    val colorScheme = MaterialTheme.colorScheme

    val backgroundColor = if (isDarkTheme) {
        colorScheme.surface
    } else {
        colorScheme.background
    }

    val accentColor = if (isDarkTheme) {
        colorScheme.primary.copy(alpha = 0.13f)
    } else {
        colorScheme.primary.copy(alpha = 0.20f)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {
            val width = size.width
            val height = size.height

            // Upper-right organic gradient
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accentColor,
                        Color.Transparent
                    ),
                    center = Offset(
                        width * 0.95f,
                        height * 0.12f
                    ),
                    radius = width * 0.75f
                ),
                radius = width * 0.75f,
                center = Offset(
                    width * 0.95f,
                    height * 0.12f
                )
            )

            // Lower-left organic gradient
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accentColor.copy(alpha = 0.7f),
                        Color.Transparent
                    ),
                    center = Offset(
                        width * 0.05f,
                        height * 0.88f
                    ),
                    radius = width * 0.8f
                ),
                radius = width * 0.8f,
                center = Offset(
                    width * 0.05f,
                    height * 0.88f
                )
            )
        }

        content()
    }
}
