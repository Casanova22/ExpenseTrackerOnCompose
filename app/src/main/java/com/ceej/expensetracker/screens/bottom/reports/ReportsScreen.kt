package com.ceej.expensetracker.screens.bottom.reports

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ceej.expensetracker.screens.bottom.reports.component.ReportsComponent
import org.koin.androidx.compose.koinViewModel

@Composable
fun ReportsScreen(
    component: ReportsComponent,
    viewModel: ReportsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text("This is the Reports Screen")
    }
}