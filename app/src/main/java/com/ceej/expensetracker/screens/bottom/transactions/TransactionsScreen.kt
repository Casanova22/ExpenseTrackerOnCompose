package com.ceej.expensetracker.screens.bottom.transactions

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ceej.expensetracker.screens.bottom.transactions.component.TransactionsComponent
import org.koin.androidx.compose.koinViewModel

@Composable
fun TransactionsScreen(
    component: TransactionsComponent,
    viewModel: TransactionsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("This is the Transactions Screen")
    }
}
