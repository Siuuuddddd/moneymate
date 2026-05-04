package com.siddhesh.moneymate.core.data.local

import com.siddhesh.moneymate.core.domain.LocalSpendingDataSource
import com.siddhesh.moneymate.core.domain.Spending
import java.time.LocalDate
import java.time.ZonedDateTime

class RoomSpendingDataSource(
    private val dao: SpendingDao,
) : LocalSpendingDataSource {

    override suspend fun getAllSpendings(): List<Spending> {
        return dao.getAllSpendings().map { it.toSpending() }
    }

    override suspend fun getSpendingsByDate(
        dateTimeUtc: ZonedDateTime,
    ): List<Spending> {
        return dao.getAllSpendings().map { it.toSpending() }
            .filter { spending ->
                spending.dateTimeUtc.dayOfMonth == dateTimeUtc.dayOfMonth
                        && spending.dateTimeUtc.month == dateTimeUtc.month
                        && spending.dateTimeUtc.year == dateTimeUtc.year
            }
    }

    override suspend fun getAllDates(): List<ZonedDateTime> {
        val uniqueDates = mutableSetOf<LocalDate>()
        return dao.getAllDates()
            .map { ZonedDateTime.parse(it) }  // fix: use ZonedDateTime.parse instead of Instant.parse
            .filter {
                uniqueDates.add(it.toLocalDate())
            }
    }

    override suspend fun getSpending(id: Int): Spending {
        return dao.getSpending(id).toSpending()
    }

    override suspend fun upsertSpending(spending: Spending) {
        return dao.upsertSpending(spending.toSpendingEntity())
    }

    override suspend fun getSpendBalance(): Double {
        return dao.getBalance() ?: 0.0
    }

    override suspend fun deleteSpending(id: Int) {
        dao.deleteSpending(id)
    }
}