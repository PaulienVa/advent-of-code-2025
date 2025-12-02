import java.math.BigDecimal
import java.math.BigInteger

fun solveDay2Part1() {
    val instructions = readInput("Day02")
    val ranges = instructions
        .map { it.split(",") }
        .flatten()
        .filter { it.isNotBlank() }
        .map { it.split("-") }
        .map { (first, second) -> BigIntegerRange(BigInteger(first), BigInteger(second)) }
        .sumOf { it.sumInvalidIds() }
    println(ranges)
}

private fun BigIntegerRange.sumInvalidIds1() : BigInteger {
    var sum = BigInteger.ZERO
    for ( i in this){
        val stringValue = i.toString()
        val length = stringValue.length
        if (length.mod(2) == 0) {
            val firstHalf = stringValue.take(length / 2)
            val secondHalf = stringValue.takeLast(length / 2)
            if (firstHalf == secondHalf) {
                sum = sum.add(BigInteger.valueOf(i.toLong()))
            }
        }
    }
    return sum
}


private fun BigIntegerRange.sumInvalidIds() : BigInteger {
    var sum = BigInteger.ZERO
    for ( passwordInput in this){
        val stringValue = passwordInput.toString()
        val length = stringValue.length
        val halfway = length / 2

        for (i in halfway downTo 1) {
            val pattern = stringValue.take(i)
            val rest = stringValue.drop(i)
            if (rest.chunked(pattern.length).all { it == pattern }) {
                println("Yes! $stringValue matches $pattern")
                sum = sum.add(BigInteger.valueOf(passwordInput.toLong()))
                break
            }
        }
    }
    return sum

}

class BigIntegerRange(
                      override val start: BigInteger,
                      override val endInclusive: BigInteger
) : ClosedRange<BigInteger>, Iterable<BigInteger> {
    override fun iterator(): Iterator<BigInteger> {
        return object : Iterator<BigInteger> {
            var current = start
            override fun hasNext() = current <= endInclusive
            override fun next() = current++
        }
    }

}
