package com.ceej.expensetracker.root

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value
import com.ceej.expensetracker.screens.bottom.dashboard.component.DefaultDashboardComponent
import com.ceej.expensetracker.screens.login.component.DefaultLoginComponent
import com.ceej.expensetracker.screens.signup.component.DefaultSignUpComponent
import com.ceej.expensetracker.screens.splash.component.SplashComponent

interface RootComponent {
    val stack: Value<ChildStack<*, Child>>


    sealed class Child {
        class Splash(val component: SplashComponent) : Child()
        class Login(val component: DefaultLoginComponent) : Child()
        class SignUp(val component: DefaultSignUpComponent) : Child()

        class Dashboard(val component: DefaultDashboardComponent) : Child()
    }
}