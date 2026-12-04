package com.ceej.common.domain.repository

interface AuthRepository {

    suspend fun signUp(
        email: String,
        password: String
    ): Result<Unit>

    suspend fun logIn(
        email: String,
        password: String
    ): Result<Unit>

    suspend fun signOut(): Result<Unit>

    suspend fun isUserLoggedIn(): Boolean
}