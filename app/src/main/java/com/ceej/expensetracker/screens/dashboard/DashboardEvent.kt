package com.ceej.expensetracker.screens.dashboard

sealed class DashboardEvent {

    data object LeftDrawerToggled : DashboardEvent()

    data object RightDrawerToggled : DashboardEvent()

    data object DrawerDismissed : DashboardEvent()

    data class DestinationSelected(
        val destination: DashboardDestination
    ) : DashboardEvent()
}