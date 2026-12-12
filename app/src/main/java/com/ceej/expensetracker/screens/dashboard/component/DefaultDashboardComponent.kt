package com.ceej.expensetracker.screens.dashboard.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.childContext
import com.ceej.expensetracker.screens.budget.component.BudgetComponent
import com.ceej.expensetracker.screens.budget.component.DefaultBudgetComponent
import com.ceej.expensetracker.screens.reports.component.DefaultReportsComponent
import com.ceej.expensetracker.screens.reports.component.ReportsComponent
import com.ceej.expensetracker.screens.transactions.component.DefaultTransactionsComponent
import com.ceej.expensetracker.screens.transactions.component.TransactionsComponent

class DefaultDashboardComponent(
    componentContext: ComponentContext
) : DashboardComponent, ComponentContext by componentContext {

    override val transactionsComponent: TransactionsComponent =
        DefaultTransactionsComponent(
            componentContext = componentContext.childContext("Transactions")
        )
    override val reportsComponent: ReportsComponent =
        DefaultReportsComponent(
            componentContext = componentContext.childContext("Reports")
        )
    override val budgetComponent: BudgetComponent =
        DefaultBudgetComponent(
            componentContext = componentContext.childContext("Budget")
        )

}