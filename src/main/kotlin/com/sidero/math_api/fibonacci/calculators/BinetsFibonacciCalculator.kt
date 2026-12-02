package com.sidero.math_api.fibonacci.calculators

import com.sidero.math_api.fibonacci.domain.FibonacciCalculator
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import java.math.RoundingMode
import kotlin.math.log10
import kotlin.math.sqrt

/**
 * Calculates the fibonacci number according to Binets Formula.
 * More details here: https://mathworld.wolfram.com/BinetsFormula.html
 */
@Component
@ConditionalOnProperty(
    name = ["math_api.fibonacci.algorithm"],
    havingValue = "binets",
)
class BinetsFibonacciCalculator(
    @Value("\${math_api.fibonacci.algorithms.binets.upper_limit_max_supported}") private var upperLimitMaxSupported: Int,
    override val name: String = "binets",
) : FibonacciCalculator {
    override fun calculate(n: Int): BigInteger {
        val goldenRatio = (1 + sqrt(5.0)) / 2
        // number of decimal digits in n'th fibonacci number is n * log(phi) as per binets formula
        // add 20 as a safety margin
        val precision = (n * log10(goldenRatio)).toInt() + 20
        // use this precision for all calculations underneath
        val mc = MathContext(precision, RoundingMode.HALF_EVEN)

        val sqrt5 = BigDecimal(5).sqrt(mc)
        val two = BigDecimal(2)

        // using the defined precision, find a better golden ratio
        // phi = (1 + sqrt(5)) / 2
        val goldenRatioPrecise = BigDecimal.ONE.add(sqrt5, mc).divide(two, mc)
        // psi = (1 - sqrt(5)) / 2
        val psi = BigDecimal.ONE.subtract(sqrt5, mc).divide(two, mc)

        // (phi^n - psi^n) / sqrt(5)
        return goldenRatioPrecise
            .pow(n, mc)
            .subtract(psi.pow(n, mc), mc)
            .divide(sqrt5, mc)
            .setScale(0, RoundingMode.HALF_UP)
            .toBigIntegerExact()
    }

    override fun getMaxSupportedValue(): Int {
        // TODO: this value depends also on the available system memory.
        // Run different 'n' values with memory profiling and find out a relationship between
        // system resources and the max supported value. transfer the logic here to determine
        // the effective upper limit dynamically
        return upperLimitMaxSupported
    }
}
