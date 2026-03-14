package com.returnengine.service

import com.returnengine.domain.Refund
import com.returnengine.domain.RefundStatus
import com.returnengine.repository.RefundRepository
import com.returnengine.kafka.producer.RefundEventProducer
import com.returnengine.events.RefundCreatedEvent
import jakarta.inject.Singleton
import java.util.UUID

@Singleton
class RefundService(
    private val refundRepository: RefundRepository,
    private val refundEventProducer: RefundEventProducer
) {

    fun createRefund(returnId: String, orderId: String, sellerId: String): Refund {

        val existingRefund = refundRepository.findByReturnId(returnId)

        if (existingRefund != null) {
            return existingRefund
        }

        val refund = Refund(
            id = UUID.randomUUID().toString(),
            returnId = returnId,
            orderId = orderId,
            sellerId = sellerId,
            amount = 100.0,
            status = RefundStatus.PENDING
        )

        val savedRefund = refundRepository.save(refund)

        val event = RefundCreatedEvent(
            refundId = savedRefund.id,
            orderId = savedRefund.orderId,
            status = savedRefund.status.name
        )

        refundEventProducer.sendRefundCreated(event)

        return savedRefund
    }

    fun updateRefundStatus(refundId: String, status: RefundStatus): Refund? {
        val refundOptional = refundRepository.findById(refundId)
        if (refundOptional.isPresent) {
            val refund = refundOptional.get()
            val updatedRefund = refund.copy(status = status)
            return refundRepository.update(updatedRefund)
        }
        return null
    }

    fun getRefundById(refundId: String): Refund? {
        return refundRepository.findById(refundId).orElse(null)
    }
}