package com.ceej.expensetracker.screens.login

import android.util.Log
import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.paint
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ceej.expensetracker.R
import com.ceej.expensetracker.composables.AuthBackground
import com.ceej.expensetracker.composables.ButtonStyle
import com.ceej.expensetracker.composables.CustomButton
import com.ceej.expensetracker.composables.CustomOutlinedTextField
import com.ceej.expensetracker.composables.CustomPasswordTextField
import com.ceej.expensetracker.screens.login.component.LoginComponent
import com.ceej.expensetracker.ui.theme.Fonts
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginScreen(
    component: LoginComponent,
    viewModel: LoginViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    val isFormValid =
        state.email.isNotBlank() &&
                Patterns.EMAIL_ADDRESS.matcher(state.email.trim()).matches() &&
                state.password.isNotBlank()

    var shakeTrigger by remember { mutableStateOf(0) }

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
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = stringResource(id = R.string.loginPage_text),
                fontSize = 50.sp,
                fontFamily = FontFamily(Font(R.font.varela_round)),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    fontSize = 50.sp,
                    fontFamily = FontFamily(Font(R.font.varela_round)),
                    lineHeight = 60.sp
                )
            )

            Column(
                modifier = Modifier
                    .width(374.dp)
                    .padding(top = 40.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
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
                    supportingText = {
                        state.emailError?.let { error ->
                            Text(
                                text = error,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                )

                Column {
                    CustomPasswordTextField(
                        value = state.password,
                        onValueChange = {
                            viewModel.onEvent(LoginEvent.PasswordChanged(it))
                        },
                        label = "Password",
                        modifier = Modifier.fillMaxWidth(),
                        isError = state.passwordError != null
                    )

                    state.passwordError?.let { error ->
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                        )
                    }
                }
            }

            CustomButton(
                text = stringResource(id = R.string.log_in),
                onClick = {
                    if (!isFormValid) {
                        shakeTrigger++
                    }

                    viewModel.logIn()
                },
                modifier = Modifier
                    .padding(top = 35.dp)
                    .fillMaxWidth(),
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
                    color = Color(0xFF48908B),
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