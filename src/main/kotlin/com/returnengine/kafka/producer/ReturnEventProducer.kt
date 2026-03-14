package com.returnengine.kafka.producer

import com.returnengine.events.ReturnCreatedEvent
import io.micronaut.configuration.kafka.annotation.KafkaClient
import io.micronaut.configuration.kafka.annotation.Topic

@KafkaClient
interface ReturnEventProducer {

    @Topic("return-created")
    fun sendReturnCreated(event: ReturnCreatedEvent)
}