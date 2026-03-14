package com.returnengine.repository

import com.returnengine.domain.Refund
import io.micronaut.data.mongodb.annotation.MongoRepository
import io.micronaut.data.repository.CrudRepository

@MongoRepository
interface RefundRepository : CrudRepository<Refund, String> {

    fun findByReturnId(returnId: String): Refund?
}