package com.returnengine.controller

import com.returnengine.domain.Refund
import com.returnengine.service.RefundService
import io.micronaut.http.annotation.*
import com.returnengine.domain.RefundStatus

@Controller("/refund")
class RefundController(
    private val refundService: RefundService
) {

    @Post("/create")
    fun createRefund(
        @QueryValue returnId: String,
        @QueryValue orderId: String,
        @QueryValue sellerId: String
    ): Refund {

        return refundService.createRefund(returnId, orderId, sellerId)
    }

    @Put("/status")
    fun updateRefundStatus(
        @QueryValue refundId: String,
        @QueryValue status: RefundStatus
    ): Refund? {

        return refundService.updateRefundStatus(refundId, status)
    }

    @Get("/{refundId}")
    fun getRefund(refundId: String): Refund? {
        return refundService.getRefundById(refundId)
    }
}