package com.returnengine.service

import com.returnengine.domain.ReturnRequest
import com.returnengine.domain.ReturnStatus
import com.returnengine.dto.CreateReturnRequest
import com.returnengine.fixtures.ReturnRequestBuilder
import com.returnengine.kafka.producer.ReturnEventProducer
import com.returnengine.repository.ReturnRepository
import io.kotest.core.spec.style.StringSpec
import io.mockk.*
import java.time.Instant
import java.util.Optional
import java.util.UUID

class ReturnServiceSpec : StringSpec({

    "should create return and send kafka event" {

        val repo = mockk<ReturnRepository>()
        val producer = mockk<ReturnEventProducer>(relaxed = true)
        val service = ReturnService(repo, producer)

        val request = CreateReturnRequest(
            orderId = "ORD1",
            sellerId = "SELLER1",
            reason = "Damaged"
        )

        val saved = ReturnRequestBuilder.aReturn()
            .withOrderId("ORD1")
            .withSellerId("SELLER1")
            .build()

        every { repo.save(any()) } returns saved

        val result = service.createReturn(request)

        verify { producer.sendReturnCreated(any()) }
        assert(result.status == ReturnStatus.REQUESTED)
    }

    "should return null when return not found" {

        val repo = mockk<ReturnRepository>()
        val producer = mockk<ReturnEventProducer>(relaxed = true)
        val service = ReturnService(repo, producer)

        every { repo.findById(any()) } returns Optional.empty()

        val result = service.getReturn("INVALID_ID")

        assert(result == null)
    }

    "should approve return request" {

        val repo = mockk<ReturnRepository>()
        val producer = mockk<ReturnEventProducer>(relaxed = true)
        val service = ReturnService(repo, producer)

        val returnRequest = ReturnRequest(
            id = "1",
            orderId = "ORD1",
            sellerId = "SELLER1",
            reason = "Damaged",
            status = ReturnStatus.REQUESTED,
            createdAt = Instant.now(),
            updatedAt = Instant.now()
        )

        every { repo.findById("1") } returns Optional.of(returnRequest)
        every { repo.update(any()) } returns returnRequest

        val result = service.approveReturn("1")

        assert(result?.status == ReturnStatus.APPROVED)
    }
})
