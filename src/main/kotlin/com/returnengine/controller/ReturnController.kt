package com.returnengine.controller

import com.returnengine.dto.CreateReturnRequest
import com.returnengine.service.ReturnService
import io.micronaut.http.annotation.*
import jakarta.inject.Inject
import jakarta.validation.Valid

@Controller("/returns")
class ReturnController {

    @Inject
    lateinit var returnService: ReturnService

    @Post
    fun createReturn(@Body @Valid request: CreateReturnRequest) =
        returnService.createReturn(request)

    @Get
    fun getReturns(
        @QueryValue(defaultValue = "0") page: Int,
        @QueryValue(defaultValue = "10") size: Int
    ) = returnService.getReturns(page, size)


    @Put("/{id}/approve")
    fun approveReturn(id: String) =
        returnService.approveReturn(id)

    @Put("/{id}/reject")
    fun rejectReturn(id: String) =
        returnService.rejectReturn(id)


    @Get("/seller/{sellerId}")
    fun getReturnsBySeller(sellerId: String) =
        returnService.getReturnsBySeller(sellerId)
}