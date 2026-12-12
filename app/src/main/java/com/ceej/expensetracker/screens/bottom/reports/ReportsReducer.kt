package com.ceej.expensetracker.screens.bottom.reports


data object ReportsState

sealed interface ReportsEvent

sealed interface ReportsEffect

object ReportsReducer {
    fun reduce(
        currentState: ReportsState,
        event: ReportsEvent
    ) : Pair<ReportsState, ReportsEvent?> {
        return currentState to null
    }
}