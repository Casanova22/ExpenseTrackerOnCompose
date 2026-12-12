package com.ceej.expensetracker.screens.budget

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import com.ceej.expensetracker.screens.reports.ReportsEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BudgetViewModel: ViewModel() {
    private val _state = MutableStateFlow(BudgetState)
    val state: StateFlow<BudgetState> = _state.asStateFlow()

    fun onEvent(event: BudgetEvent) {
        _state.update { currentState ->
            BudgetReducer.reduce(currentState, event).first
        }
    }
}