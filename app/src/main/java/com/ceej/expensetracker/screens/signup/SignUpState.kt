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
    GENERAL_ERROR
}
