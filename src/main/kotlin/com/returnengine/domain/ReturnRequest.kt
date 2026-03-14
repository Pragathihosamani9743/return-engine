package com.returnengine.domain

import io.micronaut.serde.annotation.Serdeable
import io.micronaut.data.annotation.Id
import io.micronaut.data.annotation.MappedEntity
import java.time.Instant

@Serdeable
@MappedEntity
data class ReturnRequest(

    @field:Id
    val id: String? = null,

    val orderId: String,

    val sellerId: String,

    val reason: String,

    var status: ReturnStatus,

    val createdAt: Instant = Instant.now(),

    var updatedAt: Instant = Instant.now()
)