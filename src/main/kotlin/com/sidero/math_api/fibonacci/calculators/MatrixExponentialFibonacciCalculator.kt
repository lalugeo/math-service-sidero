package com.sidero.math_api.fibonacci.calculators

import com.sidero.math_api.fibonacci.domain.FibonacciCalculator
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component
import java.math.BigInteger

/**
 * Matrix exponential fibonacci algorithm
 * Not yet implemented.
 */
@Component
@ConditionalOnProperty(
    name = ["math_api.fibonacci.algorithm"],
    havingValue = "matrix",
)
class MatrixExponentialFibonacciCalculator(
    override val name: String = "matrix",
) : FibonacciCalculator {
    override fun calculate(n: Int): BigInteger {
        TODO("Not yet implemented")
    }

    override fun getMaxSupportedValue(): Int {
        TODO("Not yet implemented")
    }
}
