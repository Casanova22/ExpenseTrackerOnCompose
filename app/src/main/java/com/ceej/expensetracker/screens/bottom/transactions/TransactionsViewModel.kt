package com.ceej.expensetracker.screens.bottom.transactions

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TransactionsViewModel : ViewModel() {

    private val _state = MutableStateFlow(TransactionState)
    val state : StateFlow<TransactionState> = _state.asStateFlow()

    fun onEvent(event: TransactionsEvent) {
        _state.update { currentState ->
            TransactionsReducer.reduce(currentState, event).first
        }
    }
}