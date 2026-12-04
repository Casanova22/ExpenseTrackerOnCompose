package com.ceej.common.domain.usecase.auth

import com.ceej.common.domain.repository.AuthRepository

class LogInUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String
    ): Result<Unit> {
        return authRepository.logIn(
            email = email,
            password = password
        )
    }
}