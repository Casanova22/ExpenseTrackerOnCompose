package com.ceej.expensetracker.composables

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import com.ceej.expensetracker.ui.theme.ButtonColors
import com.ceej.expensetracker.ui.theme.Fonts

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    buttonStyle: ButtonStyle = ButtonStyle.GRADIENT,
    height: Dp = 56.dp,
    loadingText: String,
    cornerRadius: Dp = 20.dp,
    shouldBounce: Boolean = true,
    shakeTrigger: Int = 0
) {
    val shape = RoundedCornerShape(cornerRadius)

    val isInteractive = enabled && !isLoading
    val isVisuallyDisabled = !enabled && !isLoading

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale = remember { Animatable(1f) }
    val shakeOffset = remember { Animatable(0f) }

    var hasBeenPressed by remember { mutableStateOf(false) }

    LaunchedEffect(isPressed, isInteractive) {
        if (!isInteractive) {
            scale.animateTo(1f)
            hasBeenPressed = false
        } else if (isPressed) {
            hasBeenPressed = true
            scale.animateTo(
                targetValue = 0.97f,
                animationSpec = tween(durationMillis = 100)
            )
        } else if (hasBeenPressed) {
            if (shouldBounce) {
                scale.animateTo(
                    targetValue = 1.02f,
                    animationSpec = spring(
                        dampingRatio = 0.55f,
                        stiffness = 400f
                    )
                )
                scale.animateTo(
                    targetValue = 1f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = 500f
                    )
                )
            } else {
                scale.animateTo(1f)
            }

            hasBeenPressed = false
        }
    }

    LaunchedEffect(shakeTrigger) {
        if (shakeTrigger > 0 && !shouldBounce) {
            shakeOffset.animateTo(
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

    val defaultElevation = when (buttonStyle) {
        ButtonStyle.GRADIENT -> 4.dp
        ButtonStyle.SOLID -> 2.dp
    }

    val targetElevation = when {
        isVisuallyDisabled -> 0.dp
        isPressed -> (defaultElevation - 1.dp).coerceAtLeast(0.dp)
        else -> defaultElevation
    }

    val elevation by animateDpAsState(
        targetValue = targetElevation,
        animationSpec = tween(durationMillis = 150),
        label = "button elevation"
    )

    val solidBackground by animateColorAsState(
        targetValue = when {
            isVisuallyDisabled -> MaterialTheme.colorScheme.surfaceVariant
            else -> MaterialTheme.colorScheme.primaryContainer
        },
        animationSpec = tween(durationMillis = 250),
        label = "button background"
    )

    val contentColor by animateColorAsState(
        targetValue = when {
            isVisuallyDisabled ->
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)

            buttonStyle == ButtonStyle.GRADIENT -> Color.White

            else -> MaterialTheme.colorScheme.onPrimaryContainer
        },
        animationSpec = tween(durationMillis = 250),
        label = "button content color"
    )

    val gradientBrush = when {
        isVisuallyDisabled -> Brush.linearGradient(
            colors = listOf(
                MaterialTheme.colorScheme.outlineVariant,
                MaterialTheme.colorScheme.surfaceVariant
            )
        )
        else -> ButtonColors.mainButtonGradient()
    }

    Box(
        modifier = modifier
            .height(height)
            .graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
            }
            .offset(x = shakeOffset.value.dp)
            .shadow(
                elevation = elevation,
                shape = shape
            )
            .clip(shape)
            .then(
                when (buttonStyle) {
                    ButtonStyle.GRADIENT ->
                        Modifier.background(
                            brush = gradientBrush,
                            shape = shape
                        )

                    ButtonStyle.SOLID ->
                        Modifier.background(
                            color = solidBackground,
                            shape = shape
                        )
                }
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = isInteractive,
                role = Role.Button,
                onClick = onClick
            )
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Crossfade(
            targetState = isLoading,
            animationSpec = tween(durationMillis = 200),
            label = "button content transition"
        ) { loading ->
            if (loading) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = contentColor,
                        strokeWidth = 2.dp
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = loadingText,
                        style = Fonts.appMainFont(),
                        color = contentColor
                    )
                }
            } else {
                Text(
                    text = text,
                    style = Fonts.appMainFont(),
                    color = contentColor
                )
            }
        }
    }
}

enum class ButtonStyle {
    GRADIENT,
    SOLID
}