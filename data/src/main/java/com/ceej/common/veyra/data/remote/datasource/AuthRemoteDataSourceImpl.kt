package com.ceej.common.veyra.data.remote.datasource

import android.util.Log
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email

class AuthRemoteDataSourceImpl(
    private val supabaseClient: SupabaseClient
) : com.ceej.common.veyra.data.remote.datasource.AuthRemoteDataSource {

    override suspend fun signUp(
        email: String,
        password: String
    ) {
        Log.d("AUTH_SIGNUP", "Starting Supabase registration...")
        Log.d("AUTH_SIGNUP", "Email: $email")

        try {
            supabaseClient.auth.signUpWith(Email) {
                this.email = email
                this.password = password
            }

            Log.d("AUTH_SIGNUP", "Supabase sign-up request completed successfully.")
            Log.d(
                "AUTH_SIGNUP",
                "Current user: ${supabaseClient.auth.currentUserOrNull()?.id}"
            )

        } catch (e: Exception) {
            Log.e("AUTH_SIGNUP", "Supabase registration failed: ${e.message}", e)
            throw e
        }
    }

    override suspend fun logIn(
        email: String,
        password: String
    ) {
        supabaseClient.auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    override suspend fun signOut() {
        supabaseClient.auth.signOut()
    }

    override suspend fun isUserLoggedIn(): Boolean {
        return supabaseClient.auth.currentUserOrNull() != null
    }
}