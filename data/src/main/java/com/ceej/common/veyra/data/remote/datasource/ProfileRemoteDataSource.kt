package com.ceej.common.veyra.data.remote.datasource

import com.ceej.common.veyra.data.remote.dto.UserDto

interface ProfileRemoteDataSource {

    suspend fun getProfile(userId: String): com.ceej.common.veyra.data.remote.dto.UserDto?

    suspend fun updateProfile(
        userId: String,
        fullName: String?
    ) : com.ceej.common.veyra.data.remote.dto.UserDto?
}