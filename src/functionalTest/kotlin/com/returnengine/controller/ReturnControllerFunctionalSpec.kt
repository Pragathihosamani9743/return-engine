package com.returnengine.controller
import io.kotest.core.spec.style.StringSpec
import io.micronaut.http.HttpRequest
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.extensions.kotest.annotation.MicronautTest
import io.micronaut.test.annotation.MockBean
import com.returnengine.kafka.producer.ReturnEventProducer
import com.returnengine.repository.ReturnRepository
import com.returnengine.fixtures.ReturnRequestBuilder
import io.mockk.every
import io.mockk.mockk
import jakarta.inject.Inject

@MicronautTest
class ReturnControllerFunctionalSpec : StringSpec() {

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

    init {

        "should create return via API" {

            val body = mapOf(
                "orderId" to "ORD200",
                "sellerId" to "SELLER2",
                "reason" to "Broken item"
            )

            val request = HttpRequest.POST("/returns", body)

            val response = client.toBlocking().retrieve(request)

            assert(response != null)
        }
    }
}