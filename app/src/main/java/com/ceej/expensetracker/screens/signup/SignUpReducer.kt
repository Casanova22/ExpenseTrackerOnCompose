package com.ceej.expensetracker.screens.signup

import com.ceej.common.validation.PasswordValidationState
import com.ceej.common.validation.UsernameValidationState

data class SignUpState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val usernameError: UsernameValidationState = UsernameValidationState(),
    val passwordError: PasswordValidationState = PasswordValidationState(),
    val isEmailValid: Boolean = true,
    val isLoading: Boolean = false,
    val signUpResults: SignUpResults? = null
)

enum class SignUpResults {
    SIGN_UP_SUCCESS,
    EMAIL_ALREADY_REGISTERED,
    GENERAL_ERROR,
    EMPTY_FIELDS,
    CONNECTION_TIMEOUT
}

sealed class SignUpEvent {
    data class UsernameChanged(val username: String) : SignUpEvent()
    data class EmailChanged(val email: String) : SignUpEvent()
    data class PasswordChanged(val password: String) : SignUpEvent()
    data class ConfirmPasswordChanged(val confirmPassword: String) : SignUpEvent()

    data class UsernameErrorUpdated(
        val error: UsernameValidationState
    ) : SignUpEvent()

    data class PasswordErrorUpdated(
        val error: PasswordValidationState
    ) : SignUpEvent()

    data class EmailValidityUpdated(val isValid: Boolean) : SignUpEvent()

    data class LoadingChanged(val isLoading: Boolean) : SignUpEvent()

    data class SignUpResultUpdated(
        val result: SignUpResults?
    ) : SignUpEvent()

    data object SignUpFieldsCleared : SignUpEvent()
}

sealed interface SignUpEffect

object SignUpReducer {

    fun reduce(
        state: SignUpState,
        event: SignUpEvent
    ): Pair<SignUpState, SignUpEffect?> {

        val newState = when (event) {
            is SignUpEvent.UsernameChanged ->
                state.copy(username = event.username)

            is SignUpEvent.EmailChanged ->
                state.copy(email = event.email)

            is SignUpEvent.PasswordChanged ->
                state.copy(password = event.password)

            is SignUpEvent.ConfirmPasswordChanged ->
                state.copy(confirmPassword = event.confirmPassword)

            is SignUpEvent.UsernameErrorUpdated ->
                state.copy(usernameError = event.error)

            is SignUpEvent.PasswordErrorUpdated ->
                state.copy(passwordError = event.error)

            is SignUpEvent.EmailValidityUpdated ->
                state.copy(isEmailValid = event.isValid)

            is SignUpEvent.LoadingChanged ->
                state.copy(isLoading = event.isLoading)

            is SignUpEvent.SignUpResultUpdated ->
                state.copy(signUpResults = event.result)

            SignUpEvent.SignUpFieldsCleared ->
                state.copy(
                    email = "",
                    password = "",
                    confirmPassword = "",
                    isEmailValid = true,
                    passwordError = PasswordValidationState()
                )
        }

        return newState to null
    }
}