
package com.ceej.expensetracker.composables

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckBox
import androidx.compose.material.icons.rounded.CheckBoxOutlineBlank
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ceej.expensetracker.R

@Composable
fun ConditionContainer(
    condition: String,
    check: Boolean,
    isError: Boolean,
    modifier: Modifier = Modifier
) {
    val scale = remember { Animatable(1f) }
    val shake = remember { Animatable(0f) }

    // SUCCESS POP
    LaunchedEffect(check) {
        if (check) {
            scale.animateTo(
                targetValue = 1.3f,
                animationSpec = tween(durationMillis = 100)
            )

            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.45f,
                    stiffness = 500f
                )
            )
        }
    }

    // ERROR SHAKE
    LaunchedEffect(isError) {
        if (isError) {
            shake.animateTo(
                targetValue = 0f,
                animationSpec = keyframes {
                    durationMillis = 350

                    -8f at 50
                    8f at 100
                    -6f at 150
                    6f at 200
                    -3f at 250
                    3f at 300
                }
            )
        }
    }

    // COLOR TRANSITION
    val color by animateColorAsState(
        targetValue = when {
            check -> MaterialTheme.colorScheme.primary
            isError -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.onSurface
        },
        animationSpec = tween(durationMillis = 200),
        label = "condition color"
    )

    val icon = if (check) {
        Icons.Rounded.CheckBox
    } else {
        Icons.Rounded.CheckBoxOutlineBlank
    }

    Row(
        modifier = modifier.offset(x = shake.value.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            tint = color,
            contentDescription = if (check) {
                "Requirement satisfied"
            } else {
                "Requirement not satisfied"
            },
            modifier = Modifier.graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
            }
        )

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = condition,
            fontFamily = FontFamily(Font(R.font.varela_round)),
            textAlign = TextAlign.Center,
            color = color
        )
    }
}
