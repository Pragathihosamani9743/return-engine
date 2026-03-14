package com.returnengine.domain

import io.micronaut.serde.annotation.Serdeable
import io.micronaut.data.annotation.Id
import io.micronaut.data.annotation.MappedEntity

@Serdeable
@MappedEntity
data class Refund(
    @field:Id
    val id: String,
    val returnId: String,
    val orderId: String,
    val sellerId: String,
    val amount: Double,
    val status: RefundStatus
)