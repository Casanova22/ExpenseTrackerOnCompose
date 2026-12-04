package com.ceej.expensetracker.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor

object ButtonColors {

    fun mainButtonGradient(): Brush {
        return Brush.linearGradient(
            colors = listOf(Color(0xFF526B54), Color(0xFF71896C)),
            start = Offset(0F, 0F),
            end = Offset(1000F, 1000F)
        )
    }

    fun disabledButton(): Brush {
        return SolidColor(Color(0xFFE9E9E9))
    }
}
