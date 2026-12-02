package com.sidero.math_api.fibonacci.service

import com.sidero.math_api.fibonacci.calculators.BinetsFibonacciCalculator
import com.sidero.math_api.fibonacci.calculators.RecursiveFibonacciCalculator
import com.sidero.math_api.fibonacci.domain.FibonacciCalculator
import java.math.BigInteger
import kotlin.test.Test
import kotlin.test.assertEquals

class CalculatorTest {
    private var calculators: List<FibonacciCalculator> = listOf(BinetsFibonacciCalculator(5), RecursiveFibonacciCalculator(5))

    @Test
    fun `test fibonacci basic definitions`() {
        calculators.forEach { calculator ->
            assertEquals(expected = BigInteger.ZERO, calculator.calculate(0))
            assertEquals(expected = BigInteger.ONE, calculator.calculate(1))
        }
    }

    @Test
    fun `test fibonacci 6`() {
        calculators.forEach { calculator ->
            assertEquals(expected = 8.toBigInteger(), calculator.calculate(6))
        }
    }

    // not all algorithm support this big value, so testing only binets algorithm
    @Test
    fun `test fibonacci 500`() {
        assertEquals(
            expected =
                "139423224561697880139724382870407283950070256587697307264108962948325571622863290691557658876222521294125"
                    .toBigInteger(),
            BinetsFibonacciCalculator(500).calculate(500),
        )
    }
}
