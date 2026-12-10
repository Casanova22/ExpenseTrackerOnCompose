package com.ceej.expensetracker.screens.login

import android.util.Log
import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ceej.common.domain.exception.InvalidCredentialsException
import com.ceej.common.domain.exception.RequestTimeoutException
import com.ceej.common.domain.usecase.auth.LogInUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val logInUseCase: LogInUseCase,
    private val reducer: LoginReducer = LoginReducer()
) : ViewModel() {
    companion object {
        private const val TAG = "LOGIN_VIEWMODEL"
        private const val INVALID_CREDENTIALS = "INVALID_CREDENTIALS"
        private const val REQUEST_TIMEOUT = "REQUEST_TIMEOUT"
    }

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    private val _loginSuccess = MutableSharedFlow<Unit>()
    val loginSuccess: SharedFlow<Unit> = _loginSuccess.asSharedFlow()

    fun onEvent(event: LoginEvent) {
        Log.d(TAG, "Event received: ${event::class.simpleName}")

        _state.update {
            reducer.reduce(it, event)
        }
    }

    private fun validateEmail(): Boolean {
        val email = _state.value.email.trim()

        val error = when {
            email.isBlank() -> "Email is required"

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Please enter a valid email address"

            else -> null
        }

        onEvent(LoginEvent.EmailErrorChanged(error))

        Log.d(TAG, "Email validation: ${if (error == null) "PASSED" else "FAILED"}")

        return error == null
    }

    private fun validatePassword(): Boolean {
        val password = _state.value.password

        val error = when {
            password.isBlank() -> "Password is required"
            else -> null
        }

        onEvent(LoginEvent.PasswordErrorChanged(error))

        Log.d(TAG, "Password validation: ${if (error == null) "PASSED" else "FAILED"}")

        return error == null
    }

    fun logIn() {
        if (_state.value.isLoading) {
            Log.w(TAG, "Login request ignored: authentication already in progress")
            return
        }

        Log.d(TAG, "Login validation started")

        val isEmailValid = validateEmail()
        val isPasswordValid = validatePassword()

        if (!isEmailValid || !isPasswordValid) {
            Log.w(TAG, "Login aborted: validation failed")
            return
        }

        viewModelScope.launch {
            Log.d(TAG, "Login request started")

            onEvent(LoginEvent.ErrorOccurred(null))
            onEvent(LoginEvent.LoadingChanged(true))

            val result = logInUseCase(
                email = _state.value.email.trim(),
                password = _state.value.password
            )

            result.fold(
                onSuccess = {
                    Log.d(TAG, "Supabase login successful")

                    onEvent(LoginEvent.LoadingChanged(false))
                    _loginSuccess.emit(Unit)
                },

                onFailure = { exception ->
                    Log.e(TAG, "Login failed: ${exception.message}", exception)

                    onEvent(LoginEvent.LoadingChanged(false))

                    val errorMessage = when (exception) {
                        is InvalidCredentialsException -> INVALID_CREDENTIALS
                        is RequestTimeoutException -> REQUEST_TIMEOUT
                        else -> exception.localizedMessage
                            ?: "Unable to log in. Please try again."
                    }

                    onEvent(LoginEvent.ErrorOccurred(errorMessage))
                }
            )
        }
    }
}


