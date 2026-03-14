package com.returnengine.service

import com.returnengine.domain.ReturnRequest
import com.returnengine.domain.ReturnStatus
import com.returnengine.dto.CreateReturnRequest
import com.returnengine.repository.ReturnRepository
import com.returnengine.kafka.producer.ReturnEventProducer
import com.returnengine.events.ReturnCreatedEvent
import com.returnengine.exception.ReturnNotFoundException
import jakarta.inject.Singleton
import java.util.UUID
import java.time.Instant
import io.micronaut.data.model.Page
import io.micronaut.data.model.Pageable

@Singleton
class ReturnService(
    private val returnRepository: ReturnRepository,
    private val returnEventProducer: ReturnEventProducer
) {

    fun createReturn(request: CreateReturnRequest): ReturnRequest {

        val returnRequest = ReturnRequest(
            id = UUID.randomUUID().toString(),
            orderId = request.orderId,
            sellerId = request.sellerId,
            reason = request.reason,
            status = ReturnStatus.REQUESTED,
            createdAt = Instant.now(),
            updatedAt = Instant.now()
        )

        val savedReturn = returnRepository.save(returnRequest)

        val event = ReturnCreatedEvent(
            returnId = savedReturn.id!!,
            orderId = savedReturn.orderId,
            sellerId = savedReturn.sellerId
        )

        returnEventProducer.sendReturnCreated(event)

        return savedReturn
    }


    fun getReturn(id: String): ReturnRequest {

        val returnRequest = returnRepository.findById(id)

        if (returnRequest.isEmpty) {
            throw ReturnNotFoundException("Return request not found")
        }

        return returnRequest.get()
    }


    fun approveReturn(id: String): ReturnRequest? {

        val returnRequest = returnRepository.findById(id).orElse(null)

        returnRequest?.status = ReturnStatus.APPROVED
        returnRequest?.updatedAt = Instant.now()

        return returnRequest?.let {
            returnRepository.update(it)
        }
    }


    fun rejectReturn(id: String): ReturnRequest? {

        val returnRequest = returnRepository.findById(id).orElse(null)

        returnRequest?.status = ReturnStatus.REJECTED
        returnRequest?.updatedAt = Instant.now()

        return returnRequest?.let {
            returnRepository.update(it)
        }
    }




    fun getReturns(page: Int, size: Int): Page<ReturnRequest> {
        return returnRepository.findAll(Pageable.from(page, size))
    }


    fun getReturnsBySeller(sellerId: String) =
        returnRepository.findBySellerId(sellerId)
}