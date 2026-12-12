
package com.ceej.expensetracker.dashboard.component

import android.annotation.SuppressLint
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ceej.expensetracker.screens.bottom.dashboard.DashboardDestination
import com.ceej.expensetracker.ui.theme.Fonts

private const val ANIMATION_DURATION = 350

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun DashboardBottomNavigation(
    selectedDestination: DashboardDestination,
    onDestinationSelected: (DashboardDestination) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedColor = MaterialTheme.colorScheme.primary
    val unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(
        alpha = 0.65f
    )

    val isAddSelected = selectedDestination == DashboardDestination.ADD
    val isRegularTabSelected = !isAddSelected

    // Remember the last selected regular navigation tab.
    // Selecting Add does not reset this position.
    val lastRegularTabIndex = remember {
        mutableIntStateOf(
            when (selectedDestination) {
                DashboardDestination.HOME -> 0
                DashboardDestination.TRANSACTIONS -> 1
                DashboardDestination.ADD -> 0
                DashboardDestination.REPORTS -> 3
                DashboardDestination.BUDGET -> 4
            }
        )
    }

    // Update the remembered position only for regular navigation tabs.
    LaunchedEffect(selectedDestination) {
        when (selectedDestination) {
            DashboardDestination.HOME -> {
                lastRegularTabIndex.intValue = 0
            }

            DashboardDestination.TRANSACTIONS -> {
                lastRegularTabIndex.intValue = 1
            }

            DashboardDestination.ADD -> {
                // Keep the previous regular tab position.
            }

            DashboardDestination.REPORTS -> {
                lastRegularTabIndex.intValue = 3
            }

            DashboardDestination.BUDGET -> {
                lastRegularTabIndex.intValue = 4
            }
        }
    }

    val addClick = {
        onDestinationSelected(DashboardDestination.ADD)
        onAddClick()
    }

    val density = LocalDensity.current

    // Preserve the approved navigation arch dimensions.
    val archWidth = with(density) { 105.dp.toPx() }
    val archHeight = with(density) { 23.dp.toPx() }
    val cornerRadius = with(density) { 20.dp.toPx() }

    val navigationShape = remember(
        archWidth,
        archHeight,
        cornerRadius
    ) {
        createNavigationArchShape(
            archWidth = archWidth,
            archHeight = archHeight,
            cornerRadius = cornerRadius
        )
    }

    // Animated Add button background.
    val addBackgroundColor = animateColorAsState(
        targetValue = if (isAddSelected) {
            selectedColor
        } else {
            MaterialTheme.colorScheme.surface
        },
        animationSpec = tween(ANIMATION_DURATION),
        label = "Add FAB background"
    )

    // Animated Add button outline.
    val addBorderColor = animateColorAsState(
        targetValue = if (isAddSelected) {
            Color.Transparent
        } else {
            selectedColor
        },
        animationSpec = tween(ANIMATION_DURATION),
        label = "Add FAB border"
    )

    // Animated plus icon color.
    val addIconColor = animateColorAsState(
        targetValue = if (isAddSelected) {
            MaterialTheme.colorScheme.onPrimary
        } else {
            selectedColor
        },
        animationSpec = tween(ANIMATION_DURATION),
        label = "Add FAB icon"
    )

    // Slight scale change when Add is selected.
    val addScale = animateFloatAsState(
        targetValue = if (isAddSelected) 1.06f else 1f,
        animationSpec = tween(
            durationMillis = ANIMATION_DURATION,
            easing = FastOutSlowInEasing
        ),
        label = "Add FAB scale"
    )

    // Animated Add label color.
    val addLabelColor = animateColorAsState(
        targetValue = if (isAddSelected) {
            selectedColor
        } else {
            unselectedColor
        },
        animationSpec = tween(ANIMATION_DURATION),
        label = "Add label color"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(horizontal = 12.dp)
            .padding(bottom = 12.dp)
    ) {
        // Full-width navigation pill with the approved center arch.
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(88.dp)
                .align(Alignment.BottomCenter),
            shape = navigationShape,
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 4.dp
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 6.dp, vertical = 6.dp)
                ) {
                    val slotWidth = maxWidth / 5

                    // Slide from the previous regular tab position.
                    // The position remains unchanged while Add is selected.
                    val highlightOffset = animateDpAsState(
                        targetValue = slotWidth * lastRegularTabIndex.intValue,
                        animationSpec = tween(
                            durationMillis = ANIMATION_DURATION,
                            easing = FastOutSlowInEasing
                        ),
                        label = "Navigation highlight position"
                    )

                    // Hide the highlight when Add is selected.
                    val highlightAlpha = animateFloatAsState(
                        targetValue = if (isRegularTabSelected) {
                            1f
                        } else {
                            0f
                        },
                        animationSpec = tween(
                            durationMillis = ANIMATION_DURATION
                        ),
                        label = "Navigation highlight visibility"
                    )

                    // Single sliding selected background.
                    Box(
                        modifier = Modifier
                            .offset(x = highlightOffset.value)
                            .width(slotWidth)
                            .fillMaxHeight()
                            .padding(
                                horizontal = 3.dp,
                                vertical = 3.dp
                            )
                            .graphicsLayer {
                                alpha = highlightAlpha.value
                            }
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                MaterialTheme.colorScheme.primaryContainer
                            )
                    )

                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        NavigationItem(
                            modifier = Modifier.weight(1f),
                            label = "Home",
                            selectedIcon = Icons.Filled.Home,
                            unselectedIcon = Icons.Outlined.Home,
                            selected = selectedDestination ==
                                    DashboardDestination.HOME,
                            selectedColor = selectedColor,
                            unselectedColor = unselectedColor,
                            onClick = {
                                onDestinationSelected(
                                    DashboardDestination.HOME
                                )
                            }
                        )

                        NavigationItem(
                            modifier = Modifier.weight(1f),
                            label = "Transactions",
                            selectedIcon = Icons.Filled.SwapHoriz,
                            unselectedIcon = Icons.Outlined.SwapHoriz,
                            selected = selectedDestination ==
                                    DashboardDestination.TRANSACTIONS,
                            selectedColor = selectedColor,
                            unselectedColor = unselectedColor,
                            onClick = {
                                onDestinationSelected(
                                    DashboardDestination.TRANSACTIONS
                                )
                            }
                        )

                        // Center slot reserved for the Add button.
                        Box(
                            modifier = Modifier.weight(1f)
                        )

                        NavigationItem(
                            modifier = Modifier.weight(1f),
                            label = "Reports",
                            selectedIcon = Icons.Filled.BarChart,
                            unselectedIcon = Icons.Outlined.BarChart,
                            selected = selectedDestination ==
                                    DashboardDestination.REPORTS,
                            selectedColor = selectedColor,
                            unselectedColor = unselectedColor,
                            onClick = {
                                onDestinationSelected(
                                    DashboardDestination.REPORTS
                                )
                            }
                        )

                        NavigationItem(
                            modifier = Modifier.weight(1f),
                            label = "Budget",
                            selectedIcon = Icons.Filled.AccountBalanceWallet,
                            unselectedIcon = Icons.Outlined.AccountBalanceWallet,
                            selected = selectedDestination ==
                                    DashboardDestination.BUDGET,
                            selectedColor = selectedColor,
                            unselectedColor = unselectedColor,
                            onClick = {
                                onDestinationSelected(
                                    DashboardDestination.BUDGET
                                )
                            }
                        )
                    }
                }
            }
        }

        // Animated circular Add button.
        Surface(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 8.dp)
                .size(52.dp)
                .graphicsLayer {
                    scaleX = addScale.value
                    scaleY = addScale.value
                },
            shape = CircleShape,
            color = addBackgroundColor.value,
            border = BorderStroke(
                width = 2.dp,
                color = addBorderColor.value
            ),
            shadowElevation = 6.dp
        ) {
            Box(
                modifier = Modifier.clickable(
                    interactionSource = remember {
                        MutableInteractionSource()
                    },
                    indication = null,
                    onClick = addClick
                ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add transaction",
                    tint = addIconColor.value,
                    modifier = Modifier.size(30.dp)
                )
            }
        }

        // Animated Add label.
        Text(
            text = "Add",
            style = Fonts.appMainFont().copy(
                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                color = addLabelColor.value,
                fontWeight = if (isAddSelected) {
                    FontWeight.SemiBold
                } else {
                    FontWeight.Normal
                }
            ),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 62.dp)
        )
    }
}

private fun createNavigationArchShape(
    archWidth: Float,
    archHeight: Float,
    cornerRadius: Float
): Shape {
    return GenericShape { size, _ ->
        val width = size.width
        val height = size.height

        val centerX = width / 2f
        val halfArchWidth = archWidth / 2f

        val left = centerX - halfArchWidth
        val right = centerX + halfArchWidth

        val radius = cornerRadius.coerceAtMost(height / 2f)
        val shoulderControl = archWidth * 0.24f

        val path = Path().apply {
            moveTo(radius, archHeight)
            lineTo(left, archHeight)

            // Left arch transition.
            cubicTo(
                left + shoulderControl,
                archHeight,
                centerX - shoulderControl,
                0f,
                centerX,
                0f
            )

            // Right arch transition.
            cubicTo(
                centerX + shoulderControl,
                0f,
                right - shoulderControl,
                archHeight,
                right,
                archHeight
            )

            lineTo(width - radius, archHeight)

            // Rounded top-right corner.
            quadraticTo(
                width,
                archHeight,
                width,
                archHeight + radius
            )

            lineTo(width, height - radius)

            // Rounded bottom-right corner.
            quadraticTo(
                width,
                height,
                width - radius,
                height
            )

            lineTo(radius, height)

            // Rounded bottom-left corner.
            quadraticTo(
                0f,
                height,
                0f,
                height - radius
            )

            lineTo(0f, archHeight + radius)

            // Rounded top-left corner.
            quadraticTo(
                0f,
                archHeight,
                radius,
                archHeight
            )

            close()
        }

        addPath(path)
    }
}

@Composable
private fun NavigationItem(
    modifier: Modifier = Modifier,
    label: String,
    selectedIcon: ImageVector,
    unselectedIcon: ImageVector,
    selected: Boolean,
    selectedColor: Color,
    unselectedColor: Color,
    onClick: () -> Unit
) {
    // Animate icon and label color.
    val contentColor = animateColorAsState(
        targetValue = if (selected) {
            selectedColor
        } else {
            unselectedColor
        },
        animationSpec = tween(ANIMATION_DURATION),
        label = "$label content color"
    )

    // Slightly enlarge the selected icon.
    val iconScale = animateFloatAsState(
        targetValue = if (selected) 1.08f else 1f,
        animationSpec = tween(
            durationMillis = ANIMATION_DURATION,
            easing = FastOutSlowInEasing
        ),
        label = "$label icon scale"
    )

    Box(
        modifier = modifier
            .fillMaxHeight()
            .clickable(
                interactionSource = remember {
                    MutableInteractionSource()
                },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = if (selected) {
                    selectedIcon
                } else {
                    unselectedIcon
                },
                contentDescription = label,
                tint = contentColor.value,
                modifier = Modifier
                    .size(23.dp)
                    .graphicsLayer {
                        scaleX = iconScale.value
                        scaleY = iconScale.value
                    }
            )

            Text(
                text = label,
                style = Fonts.appMainFont().copy(
                    fontSize = MaterialTheme.typography.labelSmall.fontSize,
                    color = contentColor.value,
                    fontWeight = if (selected) {
                        FontWeight.SemiBold
                    } else {
                        FontWeight.Normal
                    }
                ),
                modifier = Modifier.padding(top = 3.dp)
            )
        }
    }
}
