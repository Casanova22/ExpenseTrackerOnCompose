package com.ceej.expensetracker.screens.dashboard

data class DashboardState(
    val selectedDestination : DashboardDestination = DashboardDestination.HOME,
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