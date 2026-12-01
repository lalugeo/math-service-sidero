package com.sidero.math_api.fibonacci.domain

import org.springframework.stereotype.Service
import java.math.BigInteger

@Service
class Service {
    fun getFibonacciSeries(n: Long): List<BigInteger> {
        require(n >= 0) { "n must be non-negative and greater than 0" }

        val answer = mutableListOf<BigInteger>()
        for (idx in 0 until n) {
            answer.add(getFibonacci(idx))
        }
        return answer
    }

    fun getFibonacci(nIdx: Long): BigInteger = when (nIdx) {
        0L -> BigInteger.ZERO // by definition
        1L -> BigInteger.ONE // by definition
        else -> getFibonacci(nIdx - 1) + getFibonacci(nIdx - 2)
    }
}