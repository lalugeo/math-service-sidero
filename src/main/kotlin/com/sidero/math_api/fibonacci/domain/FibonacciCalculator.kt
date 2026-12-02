package com.sidero.math_api.fibonacci.domain

import java.math.BigInteger

interface FibonacciCalculator {
    val name: String

    fun calculate(n: Int): BigInteger

    fun getMaxSupportedValue(): Int
}
