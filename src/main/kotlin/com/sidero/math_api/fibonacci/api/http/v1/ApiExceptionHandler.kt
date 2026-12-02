package com.sidero.math_api.fibonacci.api.http.v1

import com.sidero.math_api.fibonacci.domain.FibonacciInputException
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ApiExceptionHandler {
    @ExceptionHandler(FibonacciInputException::class)
    fun invalidInput(exception: FibonacciInputException): ProblemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.message)
}
