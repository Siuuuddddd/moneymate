package com.siddhesh.moneymate.spending_details.di

import com.siddhesh.moneymate.spending_details.domain.UpsertSpendingUseCase
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import com.siddhesh.moneymate.spending_details.presentation.SpendingDetailsViewModel

val spendingDetailsModule = module {
    single { UpsertSpendingUseCase(get()) }
    viewModel { SpendingDetailsViewModel(get()) }
}