package com.siddhesh.moneymate.core.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface SpendingDao {

    @Upsert
    suspend fun upsertSpending(entity: SpendingEntity)

    @Query("SELECT * FROM SpendingEntity")
    suspend fun getAllSpendings(): List<SpendingEntity>

    @Query("SELECT DISTINCT dateTimeUtc FROM SpendingEntity")
    suspend fun getAllDates(): List<String>

    @Query("SELECT * FROM SpendingEntity WHERE dateTimeUtc LIKE :date || '%'")
    suspend fun getSpendingsByDate(date: String): List<SpendingEntity>

    @Query("SELECT * FROM SpendingEntity WHERE spendingId = :id")
    suspend fun getSpending(id: Int): SpendingEntity

    @Query("SELECT SUM(price) FROM SpendingEntity")
    suspend fun getBalance(): Double?

    @Query("DELETE FROM spendingentity WHERE spendingId = :id")
    suspend fun deleteSpending(id: Int)
}