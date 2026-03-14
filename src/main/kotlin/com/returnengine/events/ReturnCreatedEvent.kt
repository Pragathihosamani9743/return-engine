package com.returnengine.events

import io.micronaut.serde.annotation.Serdeable

@Serdeable
data class ReturnCreatedEvent(
    val returnId: String,
    val orderId: String,
    val sellerId: String
)