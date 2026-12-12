package com.ceej.expensetracker.screens.dashboard.component

import com.ceej.expensetracker.screens.budget.component.BudgetComponent
import com.ceej.expensetracker.screens.reports.component.ReportsComponent
import com.ceej.expensetracker.screens.transactions.component.TransactionsComponent

interface DashboardComponent {
    val transactionsComponent: TransactionsComponent
    val reportsComponent: ReportsComponent
    val budgetComponent: BudgetComponent
}
