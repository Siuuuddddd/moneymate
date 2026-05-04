package com.siddhesh.moneymate.core.data.local

import com.siddhesh.moneymate.core.domain.Spending
import java.time.ZonedDateTime

fun SpendingEntity.toSpending(): Spending {
    return Spending(
        spendingId = spendingId,
        name = name,
        price = price,
        kilograms = kilograms,
        quantity = quantity,
        dateTimeUtc = ZonedDateTime.parse(dateTimeUtc)
    )
}

fun Spending.toSpendingEntity(): SpendingEntity {
    return SpendingEntity(
        spendingId = spendingId,
        name = name,
        price = price,
        kilograms = kilograms,
        quantity = quantity,
        dateTimeUtc = dateTimeUtc.toString()  // ZonedDateTime.toString() is consistent with ZonedDateTime.parse()
    )
}