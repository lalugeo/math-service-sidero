package com.sidero.math_api.fibonacci.api.http.v1

import java.math.BigInteger

data class FibonacciSeriesResponse(
    val answer: List<BigInteger>,
    val algorithm: String,
) {
    companion object {
        fun fromList(
            answer: List<BigInteger>,
            algorithm: String,
        ) = FibonacciSeriesResponse(answer, algorithm)
    }
}
