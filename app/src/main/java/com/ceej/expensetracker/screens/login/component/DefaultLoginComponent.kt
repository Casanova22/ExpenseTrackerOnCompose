package com.ceej.expensetracker.screens.login.component

import android.util.Log
import com.arkivanov.decompose.ComponentContext

class DefaultLoginComponent(
    componentContext: ComponentContext,
    private val onLogin: () -> Unit,
    private val onSignUp: () -> Unit,
) : LoginComponent, ComponentContext by componentContext {

    override fun onLoginClicked() {
        Log.d(
            "LOGIN_COMPONENT",
            "onLoginClicked received. Forwarding to RootComponent."
        )
        onLogin()
    }

    override fun onSignUpClicked() {
        onSignUp()
    }
}
