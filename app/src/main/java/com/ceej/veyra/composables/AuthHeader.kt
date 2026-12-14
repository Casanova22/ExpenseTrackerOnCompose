package com.ceej.veyra.composables

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ceej.veyra.R

@Composable
fun AuthHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width, size.height * 0.62f)

                cubicTo(
                    size.width * 0.78f, size.height * 0.88f,
                    size.width * 0.30f, size.height * 0.96f,
                    0f, size.height * 0.78f
                )
                close()
            }
            drawPath(
                path = path,
                color = Color(0xFF526B54)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 28.dp, top = 55.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Veyra",
                fontSize = 36.sp,
                fontFamily = FontFamily(Font(R.font.varela_round)),
                lineHeight = 43.sp,
                color = Color(0xFFF8F6EF),

            )

            Text(
                text = "Your money, Your direction",
                fontSize = 15.sp,
                color = Color(0xFFF8F6EF),
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}