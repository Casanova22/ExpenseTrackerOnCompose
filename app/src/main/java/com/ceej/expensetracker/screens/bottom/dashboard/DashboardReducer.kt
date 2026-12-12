package com.ceej.expensetracker.screens.bottom.dashboard

import androidx.compose.runtime.Immutable

// MARK: - State

@Immutable
data class DashboardState(
    val selectedDestination: DashboardDestination = DashboardDestination.HOME,
    val isLeftDrawerOpen: Boolean = false,
    val isRightDrawerOpen: Boolean = false
)

enum class DashboardDestination {
    HOME,
    TRANSACTIONS,
    ADD,
    REPORTS,
    BUDGET
}

// MARK: - Event

@Immutable
sealed class DashboardEvent {

    data object LeftDrawerToggled : DashboardEvent()

    data object RightDrawerToggled : DashboardEvent()

    data object DrawerDismissed : DashboardEvent()

    data class DestinationSelected(
        val destination: DashboardDestination
    ) : DashboardEvent()
}

// MARK: - Effect

@Immutable
sealed interface DashboardEffect

// MARK: - Reducer

object DashboardReducer {

    fun reduce(
        currentState: DashboardState,
        event: DashboardEvent
    ): DashboardState {

        return when (event) {

            DashboardEvent.LeftDrawerToggled -> currentState.copy(
                isLeftDrawerOpen = !currentState.isLeftDrawerOpen,
                isRightDrawerOpen = false
            )

            DashboardEvent.RightDrawerToggled -> currentState.copy(
                isLeftDrawerOpen = false,
                isRightDrawerOpen = !currentState.isRightDrawerOpen
            )

            DashboardEvent.DrawerDismissed -> currentState.copy(
                isLeftDrawerOpen = false,
                isRightDrawerOpen = false
            )

            is DashboardEvent.DestinationSelected -> currentState.copy(
                selectedDestination = event.destination,
                isLeftDrawerOpen = false,
                isRightDrawerOpen = false
            )
        }
    }
}
