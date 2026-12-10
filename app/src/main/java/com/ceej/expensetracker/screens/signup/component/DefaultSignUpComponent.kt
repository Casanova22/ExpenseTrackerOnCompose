package com.ceej.expensetracker.screens.signup.component

import com.arkivanov.decompose.ComponentContext

class DefaultSignUpComponent(
    componentContext: ComponentContext,
    private val onSignUpSuccess: () -> Unit,
    private val onBack: () -> Unit,
    private val onClose: () -> Unit
) : SignUpComponent, ComponentContext by componentContext {

    override fun onSignUpClicked() {
        onSignUpSuccess()
    }

    override fun onBackClicked() {
        onBack()
    }

    override fun onCloseDialog() {
        onClose()
    }
}
