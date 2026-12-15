
package com.ceej.veyra

import android.util.Log
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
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
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.FaultyDecomposeApi
import com.arkivanov.decompose.extensions.compose.jetpack.stack.Children
import com.arkivanov.decompose.extensions.compose.jetpack.stack.animation.Direction
import com.arkivanov.decompose.extensions.compose.jetpack.stack.animation.slide
import com.arkivanov.decompose.extensions.compose.jetpack.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.jetpack.stack.animation.stackAnimator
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
import kotlin.math.PI
import kotlin.math.sin

@Composable
@OptIn(FaultyDecomposeApi::class)
fun RootContent(component: RootComponent) {

    val waveAnimator = stackAnimator(
        animationSpec = tween(
            durationMillis = 1600,
            easing = FastOutSlowInEasing
        )
    ) { factor, direction, content ->

        if (direction == Direction.ENTER_FRONT) {
            val progress = (1f - factor).coerceIn(0f, 1f)

            content(
                Modifier.drawWithContent {
                    val headerHeight = 210.dp.toPx()
                    val waveAmplitude = 18.dp.toPx()

                    val revealPath = Path()

                    val sampleCount = 120

                    for (i in 0..sampleCount) {
                        val t = i.toFloat() / sampleCount
                        val oneMinusT = 1f - t

                        // Exact reversed AuthHeader Bézier curve.
                        val targetX =
                            3f * oneMinusT * t * t * size.width * 0.30f +
                                    3f * oneMinusT * t * t * size.width * 0.78f +
                                    t * t * t * size.width

                        val targetY =
                            oneMinusT * oneMinusT * oneMinusT *
                                    headerHeight * 0.78f +
                                    3f * oneMinusT * oneMinusT * t *
                                    headerHeight * 0.96f +
                                    3f * oneMinusT * t * t *
                                    headerHeight * 0.88f +
                                    t * t * t * headerHeight * 0.62f

                        // Move the boundary from the bottom toward
                        // the final AuthHeader curve.
                        val baseY = size.height +
                                (targetY - size.height) * progress

                        // Traveling horizontal wave motion.
                        val phase =
                            (t * PI) - (progress * PI * 6.0)

                        val waveOffset =
                            sin(phase).toFloat() *
                                    waveAmplitude *
                                    sin(PI * progress).toFloat()

                        val boundaryY = baseY + waveOffset

                        if (i == 0) {
                            revealPath.moveTo(targetX, boundaryY)
                        } else {
                            revealPath.lineTo(targetX, boundaryY)
                        }
                    }

                    revealPath.lineTo(size.width, size.height)
                    revealPath.lineTo(0f, size.height)
                    revealPath.close()

                    clipPath(revealPath) {
                        this@drawWithContent.drawContent()
                    }
                }
            )
        } else {
            content(Modifier)
        }
    }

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
        animation = stackAnimation { child, otherChild, _ ->

            val isSplashLoginTransition =
                (child.instance is RootComponent.Child.Login &&
                        otherChild.instance is RootComponent.Child.Splash) ||
                        (child.instance is RootComponent.Child.Splash &&
                                otherChild.instance is RootComponent.Child.Login)

            if (isSplashLoginTransition) {
                waveAnimator
            } else {
                slide()
            }
        }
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
