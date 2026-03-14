package com.returnengine.fixtures

import com.returnengine.domain.ReturnRequest
import com.returnengine.domain.ReturnStatus
import java.time.Instant
import java.util.UUID

class ReturnRequestBuilder {

    private var id: String = UUID.randomUUID().toString()
    private var orderId: String = "ORD1"
    private var sellerId: String = "SELLER1"
    private var reason: String = "Damaged"
    private var status: ReturnStatus = ReturnStatus.REQUESTED

    fun withOrderId(orderId: String) = apply { this.orderId = orderId }

    fun withSellerId(sellerId: String) = apply { this.sellerId = sellerId }

    fun withStatus(status: ReturnStatus) = apply { this.status = status }

    fun build(): ReturnRequest {
        return ReturnRequest(
            id = id,
            orderId = orderId,
            sellerId = sellerId,
            reason = reason,
            status = status,
            createdAt = Instant.now(),
            updatedAt = Instant.now()
        )
    }

    companion object {
        fun aReturn() = ReturnRequestBuilder()
    }
}