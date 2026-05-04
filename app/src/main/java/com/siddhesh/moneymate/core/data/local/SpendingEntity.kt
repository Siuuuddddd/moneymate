package com.siddhesh.moneymate.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.siddhesh.moneymate.core.domain.Spending
import java.time.ZonedDateTime

@Entity
data class SpendingEntity(
    @PrimaryKey(autoGenerate = true)
    val spendingId: Int? = null,
    val name: String,
    val price: Double,
    val kilograms: Double,
    val quantity: Double,
    val dateTimeUtc: String
)


