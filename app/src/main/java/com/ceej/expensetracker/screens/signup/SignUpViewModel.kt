package com.ceej.jc.expensetracker.signup

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ceej.common.domain.usecase.auth.SignUpUseCase
import com.ceej.common.use_case.ValidateEmail
import com.ceej.common.use_case.ValidatePassword
import com.ceej.common.use_case.ValidateUsername
import com.ceej.expensetracker.screens.signup.SignUpEvent
import com.ceej.expensetracker.screens.signup.SignUpReducer
import com.ceej.expensetracker.screens.signup.SignUpResults
import com.ceej.expensetracker.screens.signup.SignUpState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignUpViewModel(
    private val signUpUseCase: SignUpUseCase,
    private val validateUsername: ValidateUsername = ValidateUsername(),
    private val validatePassword: ValidatePassword = ValidatePassword(),
    private val validateEmail: ValidateEmail = ValidateEmail(),
    private val reducer: SignUpReducer = SignUpReducer()
) : ViewModel() {

    private val _state = MutableStateFlow(SignUpState())
    val state: StateFlow<SignUpState> = _state.asStateFlow()

    fun signUp() {
        val currentState = _state.value

        if (!currentState.isEmailValid ||
            !currentState.passwordError.passwordSuccessful ||
            currentState.password.isBlank() ||
            currentState.password != currentState.confirmPassword ||
            currentState.isLoading
        ) {
            return
        }

        viewModelScope.launch {
            onEvent(SignUpEvent.LoadingChanged(true))
            onEvent(SignUpEvent.SignUpResultUpdated(null))

            signUpUseCase(
                email = currentState.email,
                password = currentState.password
            ).fold(

                onSuccess = {
                    Log.v("AUTH_SIGNUP", "Registration succeeded.")
                    onEvent(SignUpEvent.SignUpResultUpdated(
                        SignUpResults.SIGN_UP_SUCCESS
                    ))
                },

                onFailure = { exception ->
                    Log.e(
                        "AUTH_SIGNUP",
                        "Registration failed: ${exception.message}",
                        exception
                    )

                    val errorType = if (
                        exception.message?.contains("already registered", ignoreCase = true) == true
                    ) {
                        SignUpResults.EMAIL_ALREADY_REGISTERED
                    } else {
                        SignUpResults.GENERAL_ERROR
                    }

                    onEvent(SignUpEvent.SignUpResultUpdated(errorType))
                }
            )

            onEvent(SignUpEvent.LoadingChanged(false))
        }
    }
    fun onEvent(event: SignUpEvent) {
        _state.update { reducer.reduce(it, event) }

        when (event) {
            is SignUpEvent.UsernameChanged -> {
                val result = validateUsername.execute(event.username)
                onEvent(SignUpEvent.UsernameErrorUpdated(result))
            }
            is SignUpEvent.PasswordChanged -> {
                val result = validatePassword.execute(event.password)
                onEvent(SignUpEvent.PasswordErrorUpdated(result))
            }
            is SignUpEvent.EmailChanged -> {
                val isValid = validateEmail.execute(event.email)
                onEvent(SignUpEvent.EmailValidityUpdated(isValid))
            }
            else -> {}
        }
    }
}
