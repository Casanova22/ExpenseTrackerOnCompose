package com.ceej.expensetracker.screens.bottom.dashboard

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.trace
import com.ceej.expensetracker.composables.AvailableBalanceCard
import com.ceej.expensetracker.composables.DashboardBackground
import com.ceej.expensetracker.composables.TransactionsCard
import com.ceej.expensetracker.dashboard.component.DashboardBottomNavigation
import com.ceej.expensetracker.screens.bottom.budget.BudgetScreen
import com.ceej.expensetracker.screens.bottom.budget.component.BudgetComponent
import com.ceej.expensetracker.screens.bottom.dashboard.component.DashboardComponent
import com.ceej.expensetracker.screens.bottom.reports.ReportsScreen
import com.ceej.expensetracker.screens.bottom.reports.component.ReportsComponent
import com.ceej.expensetracker.screens.bottom.transactions.TransactionsScreen
import com.ceej.expensetracker.screens.bottom.transactions.component.TransactionsComponent
import com.ceej.expensetracker.ui.theme.ExpenseTrackerTheme
import com.ceej.expensetracker.ui.theme.Fonts
import org.koin.compose.viewmodel.koinViewModel

private const val SCREEN_TRANSITION_DURATION = 350

@Composable
fun DashboardScreen(
    component: DashboardComponent,
    viewModel: DashboardViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    DashboardScreenContent(
        budgetComponent = component.budgetComponent,
        reportsComponent =  component.reportsComponent,
        transactionsComponent = component.transactionsComponent,
        selectedDestination = state.selectedDestination,
        onMenuClick = {
            viewModel.onEvent(DashboardEvent.LeftDrawerToggled)
        },
        onProfileClick = {
            viewModel.onEvent(DashboardEvent.RightDrawerToggled)
        },
        onDestinationSelected = { destination ->
            viewModel.onEvent(
                DashboardEvent.DestinationSelected(destination)
            )
        },
        onAddClick = {
            // Add transaction action will be implemented later.
        }
    )
}

@Composable
private fun DashboardScreenContent(
    budgetComponent: BudgetComponent,
    reportsComponent: ReportsComponent,
    transactionsComponent: TransactionsComponent,
    selectedDestination: DashboardDestination,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit,
    onDestinationSelected: (DashboardDestination) -> Unit,
    onAddClick: () -> Unit
) {
    val saveableStateHolder = rememberSaveableStateHolder()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            DashboardBackground {
                AnimatedContent(
                    targetState = selectedDestination,
                    modifier = Modifier.fillMaxSize(),
                    transitionSpec = {
                        if (
                            initialState == DashboardDestination.ADD ||
                            targetState == DashboardDestination.ADD
                        ) {
                            EnterTransition.None togetherWith ExitTransition.None
                        } else {
                            val movingForward =
                                targetState.navigationOrder() >
                                        initialState.navigationOrder()

                            val enterDirection = if (movingForward) {
                                1
                            } else {
                                -1
                            }

                            val exitDirection = -enterDirection

                            slideInHorizontally(
                                animationSpec = tween(
                                    durationMillis = SCREEN_TRANSITION_DURATION,
                                    easing = FastOutSlowInEasing
                                ),
                                initialOffsetX = { fullWidth ->
                                    fullWidth * enterDirection
                                }
                            ) + fadeIn(
                                animationSpec = tween(
                                    durationMillis = SCREEN_TRANSITION_DURATION,
                                    easing = FastOutSlowInEasing
                                )
                            ) togetherWith slideOutHorizontally(
                                animationSpec = tween(
                                    durationMillis = SCREEN_TRANSITION_DURATION,
                                    easing = FastOutSlowInEasing
                                ),
                                targetOffsetX = { fullWidth ->
                                    fullWidth * exitDirection
                                }
                            ) + fadeOut(
                                animationSpec = tween(
                                    durationMillis = SCREEN_TRANSITION_DURATION,
                                    easing = FastOutSlowInEasing
                                )
                            )
                        }
                    },
                    label = "DashboardScreenTransition"
                ) { destination ->
                    saveableStateHolder.SaveableStateProvider(destination) {
                        DashboardDestinationContent(
                            budgetComponent = budgetComponent,
                            reportsComponent = reportsComponent,
                            transactionsComponent = transactionsComponent,
                            destination = destination,
                            onMenuClick = onMenuClick,
                            onProfileClick = onProfileClick
                        )
                    }
                }
            }
        }

        DashboardBottomNavigation(
            selectedDestination = selectedDestination,
            onDestinationSelected = onDestinationSelected,
            onAddClick = onAddClick
        )
    }
}

@Composable
private fun DashboardDestinationContent(
    budgetComponent : BudgetComponent,
    reportsComponent: ReportsComponent,
    transactionsComponent: TransactionsComponent,
    destination: DashboardDestination,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    when (destination) {
        DashboardDestination.HOME -> {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                DashboardHeader(
                    onMenuClick = onMenuClick,
                    onProfileClick = onProfileClick
                )

                DashboardGreeting()

                AvailableBalanceCard(
                    modifier = Modifier.padding(
                        horizontal = 20.dp,
                        vertical = 16.dp
                    )
                )

                TransactionsCard(
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                Spacer(modifier = Modifier.weight(1f))
            }
        }

        DashboardDestination.TRANSACTIONS -> {
            TransactionsScreen(
                component = transactionsComponent
            )
        }

        DashboardDestination.ADD -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("This is the Add Expense or Income Screen")
            }
        }

        DashboardDestination.REPORTS -> {
            ReportsScreen(
                component = reportsComponent
            )
        }

        DashboardDestination.BUDGET -> {
            BudgetScreen(
                component = budgetComponent
            )
        }
    }
}

private fun DashboardDestination.navigationOrder(): Int {
    return when (this) {
        DashboardDestination.HOME -> 0
        DashboardDestination.TRANSACTIONS -> 1
        DashboardDestination.REPORTS -> 2
        DashboardDestination.BUDGET -> 3
        DashboardDestination.ADD -> -1
    }
}

@Composable
private fun DashboardHeader(
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    val headerBackgroundColor = MaterialTheme.colorScheme.primaryContainer
    val headerSurfaceColor = MaterialTheme.colorScheme.surface
    val headerIconColor = MaterialTheme.colorScheme.onPrimaryContainer
    val headerTextColor = MaterialTheme.colorScheme.onSurface

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(headerBackgroundColor)
    ) {
        Canvas(
            modifier = Modifier.matchParentSize()
        ) {
            val w = size.width
            val h = size.height

            val headerPath = Path().apply {
                moveTo(0f, h)

                cubicTo(
                    w * 0.10f, h,
                    w * 0.12f, h * 0.78f,
                    w * 0.14f, h * 0.48f
                )

                cubicTo(
                    w * 0.16f, h * 0.10f,
                    w * 0.18f, 0f,
                    w * 0.24f, 0f
                )

                lineTo(w * 0.76f, 0f)

                cubicTo(
                    w * 0.82f, 0f,
                    w * 0.84f, h * 0.10f,
                    w * 0.86f, h * 0.48f
                )

                cubicTo(
                    w * 0.88f, h * 0.78f,
                    w * 0.90f, h,
                    w, h
                )

                lineTo(w, h)
                lineTo(0f, h)
                close()
            }

            drawPath(
                path = headerPath,
                color = headerSurfaceColor
            )
        }

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            IconButton(
                onClick = onMenuClick,
                interactionSource = remember { MutableInteractionSource() },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Open navigation drawer",
                    tint = headerIconColor
                )
            }

            Text(
                text = "Expense Tracker",
                modifier = Modifier.align(Alignment.Center),
                style = Fonts.appMainFont(),
                color = headerTextColor
            )

            IconButton(
                onClick = onProfileClick,
                interactionSource = remember { MutableInteractionSource() },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Open profile",
                    tint = headerIconColor
                )
            }
        }
    }
}

@Composable
private fun DashboardGreeting() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 20.dp,
                end = 20.dp,
                top = 20.dp
            )
    ) {
        Text(
            text = "Welcome back!",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = "Hello, [Username]!",
            style = MaterialTheme.typography.bodyMedium,
            fontFamily = Fonts.appMainFont().fontFamily,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(
    name = "Dashboard - Light",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=393dp,height=852dp,dpi=420"
)
@Composable
private fun DashboardScreenLightPreview() {
    ExpenseTrackerTheme {
        DashboardScreenContent(
            budgetComponent = object : BudgetComponent {},
            reportsComponent = object : ReportsComponent {},
            transactionsComponent = object : TransactionsComponent {},
            selectedDestination = DashboardDestination.HOME,
            onMenuClick = {},
            onProfileClick = {},
            onDestinationSelected = {},
            onAddClick = {}
        )
    }
}