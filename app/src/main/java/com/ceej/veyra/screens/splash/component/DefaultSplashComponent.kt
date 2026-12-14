package com.ceej.veyra.screens.splash.component

import com.arkivanov.decompose.ComponentContext

class DefaultSplashComponent(
    componentContext: ComponentContext,
    private val onSplashFinished: () -> Unit
) : SplashComponent, ComponentContext by componentContext {
    override fun onFinished() {
        onSplashFinished()
    }
}
