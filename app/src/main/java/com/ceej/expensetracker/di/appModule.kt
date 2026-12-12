package com.ceej.expensetracker.di


import com.ceej.expensetracker.screens.dashboard.DashboardViewModel
import com.ceej.expensetracker.screens.login.LoginViewModel
import com.ceej.expensetracker.screens.reports.ReportsViewModel
import com.ceej.expensetracker.screens.transactions.TransactionsViewModel
import com.ceej.jc.expensetracker.signup.SignUpViewModel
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

    viewModel {
        DashboardViewModel()
    }

    viewModel {
        TransactionsViewModel()
    }

    viewModel {
        ReportsViewModel()
    }
}