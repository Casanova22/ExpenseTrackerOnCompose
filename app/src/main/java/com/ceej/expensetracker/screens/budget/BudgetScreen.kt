package com.ceej.expensetracker.screens.budget

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ceej.expensetracker.screens.budget.component.BudgetComponent
import org.jetbrains.annotations.TestOnly
import org.koin.androidx.compose.koinViewModel

@Composable
fun BudgetScreen(
    component: BudgetComponent,
    viewModel: BudgetViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("This is the Budgets Screen")

    }
}