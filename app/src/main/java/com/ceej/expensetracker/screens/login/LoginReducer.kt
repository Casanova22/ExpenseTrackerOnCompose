package com.ceej.expensetracker.screens.login

class LoginReducer {

    fun reduce(
        state: LoginState,
        event: LoginEvent
    ): LoginState {
        return when (event) {

            is LoginEvent.EmailChanged -> state.copy(
                email = event.email,
                emailError = null,
                loginError = null
            )

            is LoginEvent.PasswordChanged -> state.copy(
                password = event.password,
                passwordError = null,
                loginError = null
            )

            is LoginEvent.EmailErrorChanged -> state.copy(
                emailError = event.error
            )

            is LoginEvent.PasswordErrorChanged -> state.copy(
                passwordError = event.error
            )

            is LoginEvent.LoadingChanged -> state.copy(
                isLoading = event.isLoading
            )

            is LoginEvent.ErrorOccurred -> state.copy(
                loginError = event.error
            )
        }
    }
}

sealed class LoginEvent {

    data class EmailChanged(
        val email: String
    ) : LoginEvent()

    data class PasswordChanged(
        val password: String
    ) : LoginEvent()

    data class EmailErrorChanged(
        val error: String?
    ) : LoginEvent()

    data class PasswordErrorChanged(
        val error: String?
    ) : LoginEvent()

    data class LoadingChanged(
        val isLoading: Boolean
    ) : LoginEvent()

    data class ErrorOccurred(
        val error: String?
    ) : LoginEvent()
}