package com.sidero.math_api.fibonacci.service

import com.sidero.math_api.fibonacci.domain.Service
import org.junit.jupiter.api.BeforeEach
import java.math.BigInteger
import kotlin.test.Test
import kotlin.test.assertEquals

class ServiceTest {
    private lateinit var service: Service

    @BeforeEach
    fun init() {
        service = Service()
    }

    @Test
    fun `test fibonacci basic definitions`() {
        assertEquals(expected = BigInteger.ZERO, service.getFibonacci(0))
        assertEquals(expected = BigInteger.ONE, service.getFibonacci(1))
    }

    @Test
    fun `test fibonacci 6`() {
        assertEquals(expected = 8.toBigInteger(), service.getFibonacci(6))
    }

    @Test
    fun `test fibonacci series basic`() {
        assertEquals(expected = listOf<BigInteger>(BigInteger.ZERO, BigInteger.ONE, BigInteger.ONE), service.getFibonacciSeries(3))
    }

    @Test
    fun `test fibonacci series till 10`() {
        assertEquals(expected = listOf(0, 1, 1, 2, 3, 5, 8, 13, 21, 34).map{it.toBigInteger()}, service.getFibonacciSeries(10))
    }
}