package com.siddhesh.moneymate

import android.app.Application
import com.siddhesh.moneymate.balance.di.balanceModule
import com.siddhesh.moneymate.core.di.coreModule
import com.siddhesh.moneymate.spending_details.di.spendingDetailsModule
import com.siddhesh.moneymate.spendings_overview.di.spendingOverviewModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                coreModule,
                spendingOverviewModule,
                spendingDetailsModule,
                balanceModule
            )
        }
    }
}