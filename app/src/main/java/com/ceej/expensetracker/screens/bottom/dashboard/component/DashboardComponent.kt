package com.ceej.expensetracker.screens.bottom.dashboard.component

import com.ceej.expensetracker.screens.bottom.budget.component.BudgetComponent
import com.ceej.expensetracker.screens.bottom.reports.component.ReportsComponent
import com.ceej.expensetracker.screens.bottom.transactions.component.TransactionsComponent


interface DashboardComponent {
    val transactionsComponent: TransactionsComponent
    val reportsComponent: ReportsComponent
    val budgetComponent: BudgetComponent
}
