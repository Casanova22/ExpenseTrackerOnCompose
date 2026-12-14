package com.ceej.veyra.screens.bottom.dashboard.component

import com.ceej.veyra.screens.bottom.budget.component.BudgetComponent
import com.ceej.veyra.screens.bottom.reports.component.ReportsComponent
import com.ceej.veyra.screens.bottom.transactions.component.TransactionsComponent


interface DashboardComponent {
    val transactionsComponent: TransactionsComponent
    val reportsComponent: ReportsComponent
    val budgetComponent: BudgetComponent
}
