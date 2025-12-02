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


private fun BigIntegerRange.sumInvalidIds() : BigInteger {
    var sum = BigInteger.ZERO
    for ( i in this){
        println("Starting with $i")
        val stringValue = i.toString()
        val length = stringValue.length
        if (length.mod(2) == 0) {
            val firstHalf = stringValue.take(length / 2)
            val secondHalf = stringValue.takeLast(length / 2)
            if (firstHalf == secondHalf) {
                println("Same! $i")

                sum = sum.add(BigInteger.valueOf(i.toLong()))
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
