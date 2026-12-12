package com.ceej.expensetracker.screens.bottom.dashboard.component

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.childContext
import com.ceej.expensetracker.screens.bottom.budget.component.BudgetComponent
import com.ceej.expensetracker.screens.bottom.budget.component.DefaultBudgetComponent
import com.ceej.expensetracker.screens.bottom.reports.component.DefaultReportsComponent
import com.ceej.expensetracker.screens.bottom.reports.component.ReportsComponent
import com.ceej.expensetracker.screens.bottom.transactions.component.DefaultTransactionsComponent
import com.ceej.expensetracker.screens.bottom.transactions.component.TransactionsComponent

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