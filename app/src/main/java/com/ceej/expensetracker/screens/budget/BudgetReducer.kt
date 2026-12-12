package com.ceej.expensetracker.screens.budget

data object BudgetState

sealed interface BudgetEvent

sealed interface BudgetEffect

object BudgetReducer {
    fun reduce(
        currentState: BudgetState,
        event: BudgetEvent
    ) : Pair<BudgetState, BudgetEvent?> {
        return currentState to null
    }
}