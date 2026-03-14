package com.returnengine.dto

import io.micronaut.serde.annotation.Serdeable
import jakarta.validation.constraints.NotBlank

@Serdeable
data class CreateReturnRequest(

    @field:NotBlank
    val orderId: String,

    @field:NotBlank
    val sellerId: String,

    @field:NotBlank
    val reason: String
)