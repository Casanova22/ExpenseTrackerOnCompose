package com.ceej.common.veyra.data.di

import com.ceej.common.veyra.data.remote.datasource.AuthRemoteDataSource
import com.ceej.common.veyra.data.remote.datasource.AuthRemoteDataSourceImpl
import com.ceej.common.domain.repository.AuthRepository
import com.ceej.common.veyra.data.repository.AuthRepositoryImpl
import com.ceej.common.veyra.data.supabase.SupabaseClientProvider
import io.github.jan.supabase.SupabaseClient
import org.koin.dsl.module


val dataModule = module {

    single<SupabaseClient>{
        SupabaseClientProvider.client
    }
    single<AuthRemoteDataSource>{
        AuthRemoteDataSourceImpl(
            supabaseClient = get()
        )
    }
    single<AuthRepository> {
        AuthRepositoryImpl(
            authRemoteDataSource = get()
        )
    }
}