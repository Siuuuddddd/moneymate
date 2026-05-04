package com.siddhesh.moneymate.balance.di

import com.siddhesh.moneymate.balance.presentation.BalanceViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module


val balanceModule = module {
    viewModel { BalanceViewModel(get()) }
}