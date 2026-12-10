package com.ceej.expensetracker.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle


// Set of Material typography styles to start with
private val DefaultTypography = Typography()

private val AppFontFamily = Fonts.appMainFont().fontFamily

private fun TextStyle.withAppFont(): TextStyle {
    return copy(fontFamily = AppFontFamily)
}

val Typography = Typography(
    displayLarge = DefaultTypography.displayLarge.withAppFont(),
    displayMedium = DefaultTypography.displayMedium.withAppFont(),
    displaySmall = DefaultTypography.displaySmall.withAppFont(),

    headlineLarge = DefaultTypography.headlineLarge.withAppFont(),
    headlineMedium = DefaultTypography.headlineMedium.withAppFont(),
    headlineSmall = DefaultTypography.headlineSmall.withAppFont(),

    titleLarge = DefaultTypography.titleLarge.withAppFont(),
    titleMedium = DefaultTypography.titleMedium.withAppFont(),
    titleSmall = DefaultTypography.titleSmall.withAppFont(),

    bodyLarge = DefaultTypography.bodyLarge.withAppFont(),
    bodyMedium = DefaultTypography.bodyMedium.withAppFont(),
    bodySmall = DefaultTypography.bodySmall.withAppFont(),

    labelLarge = DefaultTypography.labelLarge.withAppFont(),
    labelMedium = DefaultTypography.labelMedium.withAppFont(),
    labelSmall = DefaultTypography.labelSmall.withAppFont()
)