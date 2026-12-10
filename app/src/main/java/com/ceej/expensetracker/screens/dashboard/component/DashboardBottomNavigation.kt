
package com.ceej.expensetracker.dashboard.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ceej.expensetracker.screens.dashboard.DashboardDestination
import com.ceej.expensetracker.ui.theme.Fonts

@Composable
fun DashboardBottomNavigation(
    selectedDestination: DashboardDestination,
    onDestinationSelected: (DashboardDestination) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedColor = MaterialTheme.colorScheme.primary
    val unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(
        alpha = 0.55f
    )

    val isAddSelected = selectedDestination == DashboardDestination.ADD

    val addClick = {
        onDestinationSelected(DashboardDestination.ADD)
        onAddClick()
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(76.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(76.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavigationItem(
                    modifier = Modifier.weight(1f),
                    label = "Home",
                    selectedIcon = Icons.Filled.Home,
                    unselectedIcon = Icons.Outlined.Home,
                    selected = selectedDestination == DashboardDestination.HOME,
                    selectedColor = selectedColor,
                    unselectedColor = unselectedColor,
                    onClick = {
                        onDestinationSelected(DashboardDestination.HOME)
                    }
                )

                NavigationItem(
                    modifier = Modifier.weight(1f),
                    label = "Transactions",
                    selectedIcon = Icons.Filled.SwapHoriz,
                    unselectedIcon = Icons.Outlined.SwapHoriz,
                    selected = selectedDestination == DashboardDestination.TRANSACTIONS,
                    selectedColor = selectedColor,
                    unselectedColor = unselectedColor,
                    onClick = {
                        onDestinationSelected(DashboardDestination.TRANSACTIONS)
                    }
                )

                // Add label
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            interactionSource = remember {
                                MutableInteractionSource()
                            },
                            indication = null,
                            onClick = addClick
                        ),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Column(
                        modifier = Modifier.offset(y = 11.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Add",
                            style = Fonts.appMainFont().copy(
                                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                                color = if (isAddSelected) {
                                    selectedColor
                                } else {
                                    unselectedColor
                                },
                                fontWeight = if (isAddSelected) {
                                    FontWeight.SemiBold
                                } else {
                                    FontWeight.Normal
                                }
                            )
                        )

                        Box(
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .size(width = 24.dp, height = 3.dp)
                                .background(
                                    color = if (isAddSelected) {
                                        selectedColor
                                    } else {
                                        Color.Transparent
                                    },
                                    shape = RoundedCornerShape(50)
                                )
                        )
                    }
                }

                NavigationItem(
                    modifier = Modifier.weight(1f),
                    label = "Reports",
                    selectedIcon = Icons.Filled.BarChart,
                    unselectedIcon = Icons.Outlined.BarChart,
                    selected = selectedDestination == DashboardDestination.REPORTS,
                    selectedColor = selectedColor,
                    unselectedColor = unselectedColor,
                    onClick = {
                        onDestinationSelected(DashboardDestination.REPORTS)
                    }
                )

                NavigationItem(
                    modifier = Modifier.weight(1f),
                    label = "Budget",
                    selectedIcon = Icons.Filled.AccountBalanceWallet,
                    unselectedIcon = Icons.Outlined.AccountBalanceWallet,
                    selected = selectedDestination == DashboardDestination.BUDGET,
                    selectedColor = selectedColor,
                    unselectedColor = unselectedColor,
                    onClick = {
                        onDestinationSelected(DashboardDestination.BUDGET)
                    }
                )
            }
        }

        // Floating Add button
        Surface(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-24).dp)
                .size(52.dp),
            shape = CircleShape,
            color = if (isAddSelected) {
                selectedColor
            } else {
                MaterialTheme.colorScheme.primaryContainer
            },
            shadowElevation = 8.dp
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
                    tint = if (isAddSelected) {
                        Color.White
                    } else {
                        selectedColor
                    },
                    modifier = Modifier.size(30.dp)
                )
            }
        }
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
    val contentColor = if (selected) {
        selectedColor
    } else {
        unselectedColor
    }

    Column(
        modifier = modifier
            .clickable(
                interactionSource = remember {
                    MutableInteractionSource()
                },
                indication = null,
                onClick = onClick
            )
            .padding(top = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = if (selected) selectedIcon else unselectedIcon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = label,
            style = Fonts.appMainFont().copy(
                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                color = contentColor,
                fontWeight = if (selected) {
                    FontWeight.SemiBold
                } else {
                    FontWeight.Normal
                }
            ),
            modifier = Modifier.padding(top = 2.dp)
        )

        // Selected indicator
        Box(
            modifier = Modifier
                .padding(top = 4.dp)
                .size(width = 24.dp, height = 3.dp)
                .background(
                    color = if (selected) {
                        selectedColor
                    } else {
                        Color.Transparent
                    },
                    shape = RoundedCornerShape(50)
                )
        )
    }
}
