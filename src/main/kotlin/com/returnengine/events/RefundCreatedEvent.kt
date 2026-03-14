package com.returnengine.events

import io.micronaut.serde.annotation.Serdeable

@Serdeable
data class RefundCreatedEvent(
    val refundId: String,
    val orderId: String,
    val status: String
)