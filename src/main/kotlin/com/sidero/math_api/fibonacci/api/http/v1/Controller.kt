package com.sidero.math_api.fibonacci.api.http.v1

import com.sidero.math_api.fibonacci.domain.Service
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/v1/fibonacci_series"])
class Controller(
    private val service: Service
) {
    @GetMapping
    fun getFibonacciSeries(
        @RequestParam(required = true)
        @Min(value = 1, message = "'n' must be positive and greater than 0")
        // TODO calculate what can be supported max
        @Max(value= Long.MAX_VALUE, message = "'n' must be less than ${Long.MAX_VALUE}")
        n: Long
    ): ResponseEntity<FibonacciSeriesResponse> = ResponseEntity.ok(
        FibonacciSeriesResponse.fromList(
            service.getFibonacciSeries(n)
        )
    )
}