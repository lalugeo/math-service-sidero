package com.sidero.math_api.fibonacci.api.http.v1

import java.math.BigInteger

data class FibonacciSeriesResponse(
    val answer: List<BigInteger>
) {
    companion object {
        fun fromList(answer: List<BigInteger>) = FibonacciSeriesResponse(answer)
    }
}