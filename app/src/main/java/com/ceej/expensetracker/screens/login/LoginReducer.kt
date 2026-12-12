package com.ceej.expensetracker.screens.login
data class LoginState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val loginError: String? = null
)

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

sealed interface LoginEffect

object LoginReducer {

    fun reduce(
        state: LoginState,
        event: LoginEvent
    ): Pair<LoginState, LoginEffect?> {

        val newState = when (event) {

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

        return newState to null
    }
}