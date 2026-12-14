package com.ceej.veyra.screens.bottom.transactions

data object TransactionState

sealed interface TransactionsEvent

sealed interface TransactionsEffect

object TransactionsReducer {
    fun reduce(
        currentState: TransactionState,
        event: TransactionsEvent
    ) : Pair<TransactionState, TransactionsEffect?>{

        return currentState to null
    }
}