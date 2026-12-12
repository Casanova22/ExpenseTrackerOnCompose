package com.ceej.expensetracker.screens.bottom.reports

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ReportsViewModel : ViewModel() {
    private val  _state = MutableStateFlow(ReportsState)
    val state: StateFlow<ReportsState> = _state.asStateFlow()

    fun onEvent(event: ReportsEvent) {
        _state.update { currentState ->
            ReportsReducer.reduce(currentState, event).first
        }
    }
}