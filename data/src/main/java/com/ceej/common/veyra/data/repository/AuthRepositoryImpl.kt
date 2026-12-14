package com.ceej.common.veyra.data.repository

import com.ceej.common.domain.exception.EmailAlreadyRegisteredException
import com.ceej.common.domain.exception.InvalidCredentialsException
import com.ceej.common.domain.repository.AuthRepository
import com.ceej.common.veyra.data.remote.datasource.AuthRemoteDataSource
import io.github.jan.supabase.gotrue.exception.AuthRestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import com.ceej.common.domain.exception.RequestTimeoutException

class AuthRepositoryImpl(
    private val authRemoteDataSource: com.ceej.common.veyra.data.remote.datasource.AuthRemoteDataSource
) : AuthRepository {

    override suspend fun signUp(
        email: String,
        password: String
    ): Result<Unit> {
        return runCatching {
            authRemoteDataSource.signUp(
                email = email,
                password = password
            )
        }.recoverCatching { exception ->
            when {
                exception is AuthRestException &&
                        exception.message == "User already registered" -> {
                    throw EmailAlreadyRegisteredException()
                }
                exception is HttpRequestTimeoutException -> {
                    throw RequestTimeoutException()
                }

                else -> throw exception
            }
        }
    }

    override suspend fun logIn(email: String, password: String): Result<Unit> {
        return runCatching {
            authRemoteDataSource.logIn(email = email, password = password)
        }.recoverCatching { exception ->
            when {
                exception is AuthRestException &&
                        exception.message == "Invalid login credentials" -> {
                    throw InvalidCredentialsException()
                }

                exception is HttpRequestTimeoutException -> {
                    throw RequestTimeoutException()
                }

                else -> throw exception
            }
        }
    }

    override suspend fun signOut(): Result<Unit> {
        return runCatching {
            authRemoteDataSource.signOut()
        }
    }

    override suspend fun isUserLoggedIn(): Boolean {
        return authRemoteDataSource.isUserLoggedIn()
    }
}