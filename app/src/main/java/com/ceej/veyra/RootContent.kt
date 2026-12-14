
package com.ceej.veyra

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.arkivanov.decompose.extensions.compose.jetpack.stack.Children
import com.arkivanov.decompose.extensions.compose.jetpack.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.jetpack.stack.animation.stackAnimation
import com.ceej.common.network.ConnectivityObserver
import com.ceej.veyra.composables.DialogStatus
import com.ceej.veyra.composables.NetworkAlertDialog
import com.ceej.veyra.screens.login.LoginScreen
import com.ceej.veyra.root.RootComponent
import com.ceej.veyra.screens.signup.SignUpScreen
import com.ceej.veyra.screens.splash.splashScreen
import com.ceej.veyra.ui.theme.DarkStatusBar
import com.ceej.veyra.ui.theme.LightStatusBar
import com.ceej.veyra.utils.NetworkConnectivityObserver
import com.ceej.veyra.screens.bottom.dashboard.DashboardScreen

@Composable
fun RootContent(component: RootComponent) {
    val context = LocalContext.current
    val darkTheme = isSystemInDarkTheme()

    val connectivityObserver = remember {
        NetworkConnectivityObserver(context.applicationContext)
    }

    val status by connectivityObserver.observe().collectAsState(
        initial = null
    )

    LaunchedEffect(status) {
        Log.d("NetworkDebug", "Connectivity status: $status")
    }
    val isNetworkAvailable =
        status == ConnectivityObserver.Status.Available

    if (status != null && !isNetworkAvailable) {
        NetworkAlertDialog(
            title = "Network Error",
            message = "No network detected. Please check your network connection",
            onDismissRequest = {},
            confirmText = null,
            status = DialogStatus.WARNING
        )
    }

    Children(
        stack = component.stack,
        animation = stackAnimation(slide())
    ) {

        when (val child = it.instance) {
            is RootComponent.Child.Splash -> {
                splashScreen(
                    component = child.component,
                    isNetworkAvailable = isNetworkAvailable
                )
            }

            is RootComponent.Child.Login -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    LoginScreen(child.component)

                    StatusBarBackground(
                        darkTheme,
                                modifier = Modifier.align(Alignment.TopCenter))
                }
            }

            is RootComponent.Child.SignUp -> {
                Box(modifier = Modifier.fillMaxSize()) {
                    SignUpScreen(child.component)

                    StatusBarBackground(
                        darkTheme,
                        modifier = Modifier.align(Alignment.TopCenter)
                    )
                }
            }

            is RootComponent.Child.Dashboard -> {
                DashboardScreen(
                    component = child.component
                )
            }
        }
    }
}

@Composable
private fun StatusBarBackground(
    darkTheme: Boolean,
    modifier: Modifier = Modifier
) {
    val statusBarHeight =
        WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(statusBarHeight)
            .background(
                if (darkTheme) DarkStatusBar else LightStatusBar
            )
    )
}
