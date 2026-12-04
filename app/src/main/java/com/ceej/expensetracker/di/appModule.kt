package com.ceej.expensetracker.di


import com.ceej.jc.expensetracker.signup.SignUpViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel {
        SignUpViewModel(
            signUpUseCase = get()
        )
    }
}