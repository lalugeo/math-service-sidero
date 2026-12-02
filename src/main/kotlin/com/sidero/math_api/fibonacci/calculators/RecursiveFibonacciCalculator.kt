package com.sidero.math_api.fibonacci.calculators

import com.sidero.math_api.fibonacci.domain.FibonacciCalculator
import com.sidero.math_api.fibonacci.domain.FibonacciInputException
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component
import java.math.BigInteger

/**
 * A simple recursive algorithm. Fails for big numbers
 */
@Component
@ConditionalOnProperty(
    name = ["math_api.fibonacci.algorithm"],
    havingValue = "recursive",
)
class RecursiveFibonacciCalculator(
    @Value("\${math_api.fibonacci.algorithms.recursive.upper_limit_max_supported}") private var upperLimitMaxSupported: Int,
    override val name: String = "recursive",
) : FibonacciCalculator {
    override fun calculate(n: Int): BigInteger = runCatching {
        when (n) {
            0 -> BigInteger.ZERO // by definition
            1 -> BigInteger.ONE // by definition
            else -> calculate(n - 1) + calculate(n - 2)
        }
    }.getOrElse { error ->
        when (error) {
            is StackOverflowError -> throw FibonacciInputException("'n' is too large for the recursive algorithm with the current system resources")
            else -> throw error
        }
    }


    override fun getMaxSupportedValue(): Int {
        // TODO: this value depends on the JVM stack size
        // Implement logic to determine the effective size rather than a static value
        return upperLimitMaxSupported
    }
}
