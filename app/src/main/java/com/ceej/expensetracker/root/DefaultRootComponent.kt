package com.ceej.expensetracker.root

import android.os.Parcelable
import android.util.Log
import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceAll
import com.arkivanov.decompose.value.Value
import com.ceej.expensetracker.screens.bottom.dashboard.component.DefaultDashboardComponent
import com.ceej.expensetracker.screens.login.component.DefaultLoginComponent
import com.ceej.expensetracker.screens.signup.component.DefaultSignUpComponent
import com.ceej.expensetracker.screens.splash.component.DefaultSplashComponent
import kotlinx.parcelize.Parcelize

class DefaultRootComponent(
    componentContext: ComponentContext,
) : RootComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()

    override val stack: Value<ChildStack<*, RootComponent.Child>> =
        childStack(
            source = navigation,
            initialConfiguration = Config.Splash,
            handleBackButton = true,
            childFactory = ::child,
        )

    private fun child(config: Config, componentContext: ComponentContext): RootComponent.Child =
        when (config) {
            is Config.Splash -> RootComponent.Child.Splash(
                DefaultSplashComponent(
                    componentContext = componentContext,
                    onSplashFinished = {
                        navigation.replaceAll(Config.Login)
                    }
                )
            )

            is Config.Login -> RootComponent.Child.Login(
                DefaultLoginComponent(
                    componentContext = componentContext,
                    onLogin = {
                        Log.d(
                            "ROOT_COMPONENT",
                            "Login callback received. Navigating to Dashboard."
                        )
                        navigation.replaceAll(Config.Dashboard)
                    },
                    onSignUp = {
                        navigation.push(Config.SignUp)
                    }
                )
            )

            is Config.SignUp -> RootComponent.Child.SignUp(
                DefaultSignUpComponent(
                    componentContext = componentContext,
                    onSignUpSuccess = {
                        navigation.pop()
                    },
                    onBack = {
                        navigation.pop()
                    },
                    onClose = {
                        navigation.pop()
                    }
                )
            )

            is Config.Dashboard -> RootComponent.Child.Dashboard(
                DefaultDashboardComponent(
                    componentContext = componentContext
                )
            )
        }

    sealed interface Config : Parcelable {
        @Parcelize
        data object Splash : Config

        @Parcelize
        data object Login : Config

        @Parcelize
        data object SignUp : Config
        @Parcelize
        data object Dashboard : Config
    }
}
