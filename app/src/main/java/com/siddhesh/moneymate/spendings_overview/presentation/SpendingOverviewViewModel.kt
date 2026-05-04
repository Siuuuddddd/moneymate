package com.siddhesh.moneymate.spendings_overview.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.siddhesh.moneymate.core.domain.CoreRepository
import com.siddhesh.moneymate.core.domain.LocalSpendingDataSource
import com.siddhesh.moneymate.core.domain.Spending
import com.siddhesh.moneymate.spendings_overview.util.randomColor
import kotlinx.coroutines.launch
import java.time.ZonedDateTime

class SpendingOverviewViewModel(
    private val spendingDataSource: LocalSpendingDataSource,
    private val coreRepository: CoreRepository
) : ViewModel() {

    var state by mutableStateOf(SpendingOverviewState())
        private set

    fun onAction(action: SpendingOverviewAction) {
        when (action) {
            SpendingOverviewAction.LoadSpendingOverviewAndBalance -> {
                loadSpendingListAndBalance()
            }

            is SpendingOverviewAction.OnDateChange -> {
                val newDate = state.dateList[action.newDate]
                viewModelScope.launch {
                    state = state.copy(
                        pickedDate = newDate,
                        spendingList = getSpendingListByDate(newDate)
                    )
                }
            }

            is SpendingOverviewAction.OnDeleteSpending -> {
                viewModelScope.launch {
                    spendingDataSource.deleteSpending(action.spendingId)
                    val updatedDates = spendingDataSource.getAllDates()
                    state = state.copy(
                        spendingList = getSpendingListByDate(state.pickedDate),
                        dateList = updatedDates,
                        balance = coreRepository.getBalance() - spendingDataSource.getSpendBalance(),
                    )
                }
            }
        }
    }

    private fun loadSpendingListAndBalance() {
        viewModelScope.launch {
            val allDates = spendingDataSource.getAllDates()
            val latestDate = allDates.lastOrNull() ?: ZonedDateTime.now()

            state = state.copy(
                spendingList = getSpendingListByDate(latestDate),
                balance = coreRepository.getBalance() - spendingDataSource.getSpendBalance(),
                pickedDate = latestDate,
                dateList = allDates.reversed()
            )
        }
    }

    private suspend fun getSpendingListByDate(date: ZonedDateTime): List<Spending> {
        return spendingDataSource
            .getSpendingsByDate(date)
            .reversed()
            .map { it.copy(color = randomColor()) }
    }
}