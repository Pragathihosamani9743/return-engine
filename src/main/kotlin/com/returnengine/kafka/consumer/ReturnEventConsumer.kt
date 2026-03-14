package com.returnengine.kafka.consumer

import com.returnengine.events.ReturnCreatedEvent
import com.returnengine.service.RefundService
import io.micronaut.configuration.kafka.annotation.KafkaListener
import io.micronaut.configuration.kafka.annotation.Topic
import jakarta.inject.Inject

@KafkaListener(groupId = "return-service")
class ReturnEventConsumer {

    @Inject
    lateinit var refundService: RefundService

    @Topic("return-created")
    fun receive(event: ReturnCreatedEvent) {

        println("Return Event Received")

        refundService.createRefund(
            event.returnId,
            event.orderId,
            event.sellerId
        )
    }
}