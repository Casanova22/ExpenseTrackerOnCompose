package com.ceej.veyra

import android.app.Application
import com.ceej.common.veyra.data.di.dataModule
import di.domainModule
import com.ceej.veyra.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class ExpenseTrackerApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@ExpenseTrackerApplication)

            modules(
                dataModule,
                domainModule,
                appModule
            )
        }
    }
}