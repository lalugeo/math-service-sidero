package com.sidero.math_api.fibonacci.api.http.v1

import com.sidero.math_api.fibonacci.domain.FibonacciService
import jakarta.validation.constraints.Min
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/v1/fibonacci_series"])
class FibonacciController(
    private val fibonacciService: FibonacciService,
) {
    @GetMapping
    fun getFibonacciSeries(
        @RequestParam(required = true)
        @Min(value = 1, message = "'n' must be positive and greater than 0")
        // max value is depended on the calculation algorithm
        n: Int,
        // TODO: make algorithm to be selectable from user input
    ): ResponseEntity<FibonacciSeriesResponse> =
        ResponseEntity.ok(
            FibonacciSeriesResponse.fromList(
                fibonacciService.getFibonacciSeries(n),
                algorithm = fibonacciService.getAlgorithm(),
            ),
        )
}
