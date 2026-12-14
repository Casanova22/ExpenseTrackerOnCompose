package com.ceej.veyra.screens.signup

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel
import com.ceej.veyra.R
import com.ceej.veyra.composables.AuthBackground
import com.ceej.veyra.composables.AuthHeader
import com.ceej.veyra.composables.ButtonStyle
import com.ceej.veyra.composables.ConditionContainer
import com.ceej.veyra.composables.CustomButton
import com.ceej.veyra.composables.CustomOutlinedTextField
import com.ceej.veyra.composables.CustomPasswordTextField
import com.ceej.veyra.composables.DialogStatus
import com.ceej.veyra.composables.SignUpDialog
import com.ceej.veyra.screens.signup.SignUpEvent.*
import com.ceej.veyra.screens.signup.component.SignUpComponent

@Composable
fun SignUpScreen(
    component: SignUpComponent,
    viewModel: SignUpViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsState()
    val bothPasswordsFilled = state.password.isNotEmpty() && state.confirmPassword.isNotEmpty()
    val passwordsMatch = state.password == state.confirmPassword
    val isFormValid =
        state.email.isNotBlank() &&
                state.isEmailValid &&
                state.password.isNotBlank() &&
                state.passwordError.isMinLengthReached &&
                state.passwordError.hasUppercaseCharacter &&
                state.passwordError.hasNumericalCharacter &&
                state.passwordError.hasSpecialCharacter &&
                bothPasswordsFilled &&
                passwordsMatch
    var shakeTrigger by remember { mutableStateOf(0) }

    DisposableEffect(viewModel) {
        onDispose {
            viewModel.onEvent(SignUpFieldsCleared)
            viewModel.onEvent(SignUpResultUpdated(null))
        }
    }

    AuthBackground {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AuthHeader()
            Text(
                text = "Sign Up",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, top = 24.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                CustomOutlinedTextField(
                    value = state.email,
                    onValueChange = {
                        viewModel.onEvent(EmailChanged(it))
                    },
                    label = "Email",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    isError = !state.isEmailValid && state.email.isNotEmpty(),
                    keyboardOptions = KeyboardOptions.Default.copy(
                        keyboardType = KeyboardType.Email
                    ),
                    supportingText = {
                        if (!state.isEmailValid && state.email.isNotEmpty()) {
                            Text(
                                text = "Invalid email format",
                                color = Color.Red
                            )
                        }
                    },
                    enabled = !state.isLoading
                )

                CustomPasswordTextField(
                    value = state.password,
                    onValueChange = {
                        viewModel.onEvent(PasswordChanged(it))
                    },
                    label = "Password",
                    modifier = Modifier.fillMaxWidth(),
                    isError = !state.passwordError.passwordSuccessful &&
                            state.password.isNotEmpty(),
                    enabled = !state.isLoading
                )

                CustomPasswordTextField(
                    value = state.confirmPassword,
                    onValueChange = {
                        viewModel.onEvent(ConfirmPasswordChanged(it))
                    },
                    label = "Confirm Password",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    enabled = !state.isLoading
                )

                Column(modifier = Modifier.padding(top = 20.dp)) {
                    ConditionContainer(
                        condition = "at least 8 characters",
                        check = state.passwordError.isMinLengthReached,
                        isError = state.password.isNotEmpty() && !state.passwordError.isMinLengthReached
                    )
                    ConditionContainer(
                        condition = "must have one uppercase",
                        check = state.passwordError.hasUppercaseCharacter,
                        isError = state.password.isNotEmpty() && !state.passwordError.hasUppercaseCharacter
                    )
                    ConditionContainer(
                        condition = "must have one numeric character",
                        check = state.passwordError.hasNumericalCharacter,
                        isError = state.password.isNotEmpty() && !state.passwordError.hasNumericalCharacter
                    )
                    ConditionContainer(
                        condition = "must have one special character",
                        check = state.passwordError.hasSpecialCharacter,
                        isError = state.password.isNotEmpty() && !state.passwordError.hasSpecialCharacter
                    )
                    ConditionContainer(
                        condition = "passwords must match",
                        check = bothPasswordsFilled && passwordsMatch,
                        isError = bothPasswordsFilled && !passwordsMatch
                    )
                }

                Spacer(modifier = Modifier.weight(15F))

                CustomButton(
                    text = "Sign Up",
                    onClick = {
                        if (isFormValid) {
                            viewModel.signUp()
                        } else {
                            shakeTrigger++
                            viewModel.onEvent(
                                SignUpEvent.SignUpResultUpdated(
                                    SignUpResults.EMPTY_FIELDS
                                )
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    enabled = !state.isLoading,
                    isLoading = state.isLoading,
                    loadingText = "Signing up...",
                    shouldBounce = isFormValid,
                    shakeTrigger = shakeTrigger,
                    buttonStyle = ButtonStyle.GRADIENT
                )

                Spacer(modifier = Modifier.weight(1F))

                Text(
                    text = stringResource(id = R.string.eula_privacy),
                    fontFamily = FontFamily(Font(R.font.varela_round)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 50.dp),
                    textAlign = TextAlign.Center
                )
            }
        }


        state.signUpResults?.let { errorType ->
            val (title, message, confirmText) = when (errorType) {
                SignUpResults.SIGN_UP_SUCCESS -> Triple(
                    "Registration Successful",
                    "Registration completed successfully. you may now log in using your registered credentials.",
                    "Back to Login"
                )

                SignUpResults.EMAIL_ALREADY_REGISTERED -> Triple(
                    "Account already exists",
                    "This email is already registered. Please log in using your existing account.",
                    "Close"
                )

                SignUpResults.GENERAL_ERROR -> Triple(
                    "Registration failed.",
                    "We couldn't complete your registration. Please try again.",
                    "Close"
                )

                SignUpResults.EMPTY_FIELDS -> Triple(
                    "Complete all fields",
                    "Please complete all required fields before signing up",
                    "Close"
                )

                SignUpResults.CONNECTION_TIMEOUT -> Triple(
                    "Connection Timeout",
                    "Your connection is unstable or too slow, Please try again",
                    "Close"
                )
            }

            SignUpDialog(
                title = title,
                message = message,
                confirmText = confirmText,
                onDismissRequest =  {
                    when(errorType) {
                        SignUpResults.SIGN_UP_SUCCESS -> {
                            viewModel.onEvent(
                                SignUpResultUpdated(null)
                            )
                            component.onBackClicked()
                        }

                        SignUpResults.EMAIL_ALREADY_REGISTERED -> {
                            viewModel.onEvent(
                                SignUpResultUpdated(null)
                            )
                            component.onBackClicked()
                        }

                        SignUpResults.GENERAL_ERROR -> {
                            viewModel.onEvent(
                                SignUpResultUpdated(null)
                            )
                        }

                        SignUpResults.EMPTY_FIELDS -> {
                            viewModel.onEvent(
                                SignUpResultUpdated(null)
                            )
                        }

                        SignUpResults.CONNECTION_TIMEOUT -> {
                            viewModel.onEvent(
                                SignUpResultUpdated(null)
                            )
                        }
                    }
                },
                status = when (errorType) {
                    SignUpResults.SIGN_UP_SUCCESS -> DialogStatus.SUCCESS
                    SignUpResults.EMAIL_ALREADY_REGISTERED -> DialogStatus.WARNING
                    SignUpResults.GENERAL_ERROR -> DialogStatus.ERROR
                    SignUpResults.EMPTY_FIELDS -> DialogStatus.WARNING
                    SignUpResults.CONNECTION_TIMEOUT -> DialogStatus.WARNING
                }
            )
        }
    }
}