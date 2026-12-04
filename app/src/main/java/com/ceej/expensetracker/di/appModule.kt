package com.ceej.expensetracker.di


import com.ceej.expensetracker.login.LoginViewModel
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
}