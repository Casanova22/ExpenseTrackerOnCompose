package com.ceej.common.expensetracker.data.remote.datasource

import com.ceej.common.expensetracker.data.remote.dto.UserDto

interface ProfileRemoteDataSource {

    suspend fun getProfile(userId: String): UserDto?

    suspend fun updateProfile(
        userId: String,
        fullName: String?
    ) : UserDto?
}