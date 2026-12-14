package com.ceej.veyra.di

import com.ceej.veyra.screens.bottom.budget.BudgetViewModel
import com.ceej.veyra.screens.bottom.dashboard.DashboardViewModel
import com.ceej.veyra.screens.bottom.reports.ReportsViewModel
import com.ceej.veyra.screens.bottom.transactions.TransactionsViewModel
import com.ceej.veyra.screens.login.LoginViewModel
import com.ceej.veyra.screens.signup.SignUpViewModel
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