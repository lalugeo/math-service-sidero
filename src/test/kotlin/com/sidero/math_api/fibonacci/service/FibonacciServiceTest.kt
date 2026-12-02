package com.sidero.math_api.fibonacci.service

import com.sidero.math_api.fibonacci.domain.FibonacciCalculator
import com.sidero.math_api.fibonacci.domain.FibonacciService
import org.junit.jupiter.api.BeforeEach
import org.mockito.Mockito.mock
import org.mockito.kotlin.eq
import org.mockito.kotlin.whenever
import java.math.BigInteger
import kotlin.test.Test
import kotlin.test.assertEquals

class FibonacciServiceTest {
    private lateinit var fibonacciService: FibonacciService
    private lateinit var fibonacciCalculator: FibonacciCalculator

    @BeforeEach
    fun init() {
        fibonacciCalculator = mock()
        fibonacciService = FibonacciService(fibonacciCalculator)
    }

    @Test
    fun `test fibonacci series`() {
        // given that
        whenever(fibonacciCalculator.getMaxSupportedValue()).thenAnswer { 10 }
        whenever(fibonacciCalculator.calculate(eq(0))).thenReturn(BigInteger.ZERO)
        whenever(fibonacciCalculator.calculate(eq(1))).thenReturn(BigInteger.ONE)
        whenever(fibonacciCalculator.calculate(eq(2))).thenReturn(BigInteger.ONE)

        // when and then
        assertEquals(expected = listOf<BigInteger>(BigInteger.ZERO, BigInteger.ONE, BigInteger.ONE), fibonacciService.getFibonacciSeries(3))
    }
}
