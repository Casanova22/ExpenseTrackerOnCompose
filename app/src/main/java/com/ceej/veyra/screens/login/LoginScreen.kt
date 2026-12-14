package com.ceej.veyra.screens.login

import android.util.Log
import android.util.Patterns
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ceej.veyra.R
import com.ceej.veyra.composables.AuthBackground
import com.ceej.veyra.composables.ButtonStyle
import com.ceej.veyra.composables.CustomButton
import com.ceej.veyra.composables.CustomOutlinedTextField
import com.ceej.veyra.composables.CustomPasswordTextField
import com.ceej.veyra.composables.DialogStatus
import com.ceej.veyra.composables.InputEmailAndPasswordDialog
import com.ceej.veyra.composables.InvalidCredentialsAlertDialog
import com.ceej.veyra.composables.NetworkAlertDialog
import com.ceej.veyra.screens.login.component.LoginComponent
import com.ceej.veyra.ui.theme.Fonts
import org.koin.androidx.compose.koinViewModel
import com.ceej.veyra.composables.AuthHeader

@Composable
fun LoginScreen(
    component: LoginComponent,
    viewModel: LoginViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    val keyboardController = LocalSoftwareKeyboardController.current
    val isFormValid =
        state.email.isNotBlank() &&
                Patterns.EMAIL_ADDRESS.matcher(state.email.trim()).matches() &&
                state.password.isNotBlank()

    var shakeTrigger by remember { mutableStateOf(0) }
    var showInputCredentialsDialog by remember { mutableStateOf(false) }

    LaunchedEffect(viewModel) {
        viewModel.loginSuccess.collect {
            Log.d("LOGIN_SCREEN",
                "Login success event received. Triggering navigation"
            )
            component.onLoginClicked()
        }
    }

    AuthBackground {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AuthHeader()
            Text(
                text = "Login",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, top = 24.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CustomOutlinedTextField(
                    value = state.email,
                    onValueChange = {
                        viewModel.onEvent(LoginEvent.EmailChanged(it))
                    },
                    label = "Email",
                    modifier = Modifier.fillMaxWidth(),
                    isError = state.emailError != null,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    supportingText = if (state.emailError != null) {
                        {
                            Text(
                                text = state.emailError!!,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    } else {
                        null
                    },
                    enabled = !state.isLoading
                )

                CustomPasswordTextField(
                    value = state.password,
                    onValueChange = {
                        viewModel.onEvent(LoginEvent.PasswordChanged(it))
                    },
                    label = "Password",
                    modifier = Modifier.fillMaxWidth(),
                    isError = state.passwordError != null,
                    enabled = !state.isLoading
                )

                state.passwordError?.let { error ->
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Text(
                    text = "Forgot Password?",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 4.dp),
                    textAlign = TextAlign.End,
                    color = MaterialTheme.colorScheme.primary,
                    style = Fonts.appMainFont()
                )
            }

            if (showInputCredentialsDialog) {
                InputEmailAndPasswordDialog(
                    title = "Missing Information",
                    message = "Please enter both your email and password to continue.",
                    confirmText = "OK",
                    onDismissRequest = {
                        showInputCredentialsDialog = false
                    },
                    status = DialogStatus.ERROR
                )
            }

            if (state.loginError == "INVALID_CREDENTIALS") {
                InvalidCredentialsAlertDialog(
                    title = "Invalid Credentials",
                    message = "The email or password you entered is incorrect. Please check your credentials and try again.",
                    confirmText = "OK",
                    onDismissRequest = {
                        viewModel.onEvent(LoginEvent.ErrorOccurred(null))
                    },
                    status = DialogStatus.ERROR
                )
            }

            if (state.loginError == "REQUEST_TIMEOUT") {
                NetworkAlertDialog(
                    title = "Connection Timeout",
                    message = "Your internet connection is unstable or too slow. Please check your connection and try again.",
                    onDismissRequest = {
                        viewModel.onEvent(LoginEvent.ErrorOccurred(null))
                    },
                    confirmText = "Close",
                    status = DialogStatus.WARNING
                )
            }

            CustomButton(
                text = stringResource(id = R.string.log_in),
                onClick = {
                    keyboardController?.hide()
                    if (state.email.isBlank() || state.password.isBlank()) {
                        shakeTrigger++
                        showInputCredentialsDialog = true
                    } else {
                        if (!isFormValid) {
                            shakeTrigger++
                        }

                        viewModel.logIn()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, top = 24.dp),
                height = 56.dp,
                enabled = !state.isLoading,
                isLoading = state.isLoading,
                loadingText = "Logging in...",
                shouldBounce = isFormValid,
                shakeTrigger = shakeTrigger,
                buttonStyle = ButtonStyle.GRADIENT
            )

            Spacer(modifier = Modifier.weight(1F))
            Row(
                modifier = Modifier
                    .padding(bottom = 50.dp)
                    .align(Alignment.CenterHorizontally),
                verticalAlignment = Alignment.Bottom
            ) {
                Text(text = "Don't have an account yet? ", style = Fonts.appMainFont())
                Text(
                    text = "Sign Up",
                    color = MaterialTheme.colorScheme.primary,
                    style = Fonts.appMainFont(),
                    modifier = Modifier.clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) { component.onSignUpClicked() }
                )
            }
        }
    }
}