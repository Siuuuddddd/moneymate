package com.siddhesh.moneymate.core.di

import android.content.Context
import androidx.room.Room
import com.siddhesh.moneymate.core.data.local.CoreRepositoryImpl
import com.siddhesh.moneymate.core.data.local.RoomSpendingDataSource
import com.siddhesh.moneymate.core.data.local.SpendingDatabase
import com.siddhesh.moneymate.core.domain.CoreRepository
import com.siddhesh.moneymate.core.domain.LocalSpendingDataSource
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val coreModule = module {
    single {
        Room.databaseBuilder(
            androidApplication(),
            SpendingDatabase::class.java,
            "spending_database_db"
        ).build()
    }

    single {
        androidApplication().getSharedPreferences(
            "spending_tracker_preferences",
            Context.MODE_PRIVATE
        )
    }

    single { get<SpendingDatabase>().dao }

    singleOf(::RoomSpendingDataSource).bind<LocalSpendingDataSource>()
    singleOf(::CoreRepositoryImpl).bind<CoreRepository>()
}