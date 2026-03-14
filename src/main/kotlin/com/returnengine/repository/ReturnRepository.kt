package com.returnengine.repository

import com.returnengine.domain.ReturnRequest
import io.micronaut.data.mongodb.annotation.MongoRepository
import io.micronaut.data.repository.PageableRepository

@MongoRepository
interface ReturnRepository : PageableRepository<ReturnRequest, String> {

    fun findBySellerId(sellerId: String): List<ReturnRequest>

}