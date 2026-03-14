package com.returnengine.kafka.producer

import com.returnengine.events.RefundCreatedEvent
import io.micronaut.configuration.kafka.annotation.KafkaClient
import io.micronaut.configuration.kafka.annotation.Topic

@KafkaClient
interface RefundEventProducer {

    @Topic("refund-created")
    fun sendRefundCreated(event: RefundCreatedEvent)
}