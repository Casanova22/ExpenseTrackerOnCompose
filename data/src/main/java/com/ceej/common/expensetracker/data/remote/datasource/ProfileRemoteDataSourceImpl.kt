package com.ceej.common.expensetracker.data.remote.datasource

import com.ceej.common.expensetracker.data.remote.dto.UserDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from

class ProfileRemoteDataSourceImpl(
    private val supabaseClient: SupabaseClient
) : ProfileRemoteDataSource {

    override suspend fun getProfile(userId: String): UserDto?{
        return supabaseClient
            .from("profiles")
            .select {
                filter {
                    eq("id", userId)
                }
            }
            .decodeSingleOrNull<UserDto>()
    }

    override suspend fun updateProfile(
        userId: String,
        fullName: String?
    ): UserDto? {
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