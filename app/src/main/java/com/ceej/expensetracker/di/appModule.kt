package com.ceej.expensetracker.di

import com.ceej.expensetracker.screens.bottom.budget.BudgetViewModel
import com.ceej.expensetracker.screens.bottom.dashboard.DashboardViewModel
import com.ceej.expensetracker.screens.bottom.reports.ReportsViewModel
import com.ceej.expensetracker.screens.bottom.transactions.TransactionsViewModel
import com.ceej.expensetracker.screens.login.LoginViewModel
import com.ceej.expensetracker.screens.signup.SignUpViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel {
        SignUpViewModel(
            signUpUseCase = get()
        )
    }

    viewModel {
        LoginViewModel(
            logInUseCase = get()
        )
    }

    viewModel { DashboardViewModel() }
    viewModel { TransactionsViewModel() }
    viewModel { ReportsViewModel() }
    viewModel { BudgetViewModel() }
}