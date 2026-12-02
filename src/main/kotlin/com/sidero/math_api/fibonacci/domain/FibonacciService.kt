package com.sidero.math_api.fibonacci.domain

import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.stereotype.Service
import java.math.BigInteger

@Service
class FibonacciService(
    private val calculator: FibonacciCalculator,
) {
    private val logger = KotlinLogging.logger {}

    init {
        logger.info { "Fibonacci service initialized with algorithm=${calculator.name}" }
    }

    // TODO: implement timeout for this operation
    fun getFibonacciSeries(n: Int): List<BigInteger> {
        val maxSupportedValue = calculator.getMaxSupportedValue()
        if (n > maxSupportedValue) {
            throw FibonacciInputException("'n' must be less than or equal to $maxSupportedValue")
        }
        val answer = mutableListOf<BigInteger>()
        for (idx in 0 until n) {
            answer.add(calculator.calculate(idx))
        }
        return answer
    }

    fun getAlgorithm() = calculator.name
}

class FibonacciInputException(
    message: String,
) : IllegalArgumentException(message)
