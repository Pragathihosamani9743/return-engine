package com.returnengine.exception

import io.micronaut.http.HttpRequest
import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.Produces
import io.micronaut.http.server.exceptions.ExceptionHandler
import jakarta.inject.Singleton

@Produces
@Singleton
class GlobalExceptionHandler :
    ExceptionHandler<ReturnNotFoundException, HttpResponse<Any>> {

    override fun handle(
        request: HttpRequest<*>,
        exception: ReturnNotFoundException
    ): HttpResponse<Any> {

        val error = mapOf(
            "error" to "RETURN_NOT_FOUND",
            "message" to exception.message
        )

        return HttpResponse.notFound(error)
    }
}