package com.returnengine.controller

import com.returnengine.dto.CreateReturnRequest
import com.returnengine.domain.ReturnRequest
import com.returnengine.domain.ReturnStatus
import com.returnengine.fixtures.ReturnRequestBuilder
import io.micronaut.http.HttpRequest
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.annotation.MockBean
import com.returnengine.kafka.producer.ReturnEventProducer
import com.returnengine.repository.ReturnRepository
import io.mockk.every
import io.mockk.mockk
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.time.Instant
import java.util.UUID

@MicronautTest
class ReturnControllerTest {

    @Inject
    @field:Client("/")
    lateinit var client: HttpClient

    @MockBean(ReturnEventProducer::class)
    fun returnEventProducer(): ReturnEventProducer = mockk(relaxed = true)

    @MockBean(ReturnRepository::class)
    fun returnRepository(): ReturnRepository = mockk {
        every { save(any()) } returns ReturnRequestBuilder.aReturn()
            .withOrderId("ORD200")
            .withSellerId("SELLER2")
            .build()
    }

    @Test
    fun testCreateReturnApi() {

        val requestBody = CreateReturnRequest(
            orderId = "ORD200",
            sellerId = "SELLER2",
            reason = "Broken item"
        )

        val request = HttpRequest.POST("/returns", requestBody)

        val response = client.toBlocking().retrieve(request)

        assertNotNull(response)
    }
}