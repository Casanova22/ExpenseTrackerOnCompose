package com.ceej.common.veyra.data.remote.datasource

import com.ceej.common.veyra.data.remote.dto.UserDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from

class ProfileRemoteDataSourceImpl(
    private val supabaseClient: SupabaseClient
) : com.ceej.common.veyra.data.remote.datasource.ProfileRemoteDataSource {

    override suspend fun getProfile(userId: String): com.ceej.common.veyra.data.remote.dto.UserDto?{
        return supabaseClient
            .from("profiles")
            .select {
                filter {
                    eq("id", userId)
                }
            }
            .decodeSingleOrNull<com.ceej.common.veyra.data.remote.dto.UserDto>()
    }

    override suspend fun updateProfile(
        userId: String,
        fullName: String?
    ): com.ceej.common.veyra.data.remote.dto.UserDto? {
        return supabaseClient
            .from("profiles")
            .update({
                set("full_name", fullName)
            }) {
                filter {
                    eq("id", userId)
                }
            }
            .decodeSingleOrNull()
    }
}