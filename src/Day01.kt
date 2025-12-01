var countZero = 0
fun solvePart1(): Int {
    val instructions = readInput("Day01")
    val start = 50
    val directionToSteps = instructions
        .map { instruction -> instruction[0] to instruction.drop(1).toInt() }

    val fold = directionToSteps.fold(start) { acc, next -> dial(acc, next) }
    println("countZero: $countZero")
    return fold
}

fun dial(acc: Int, next: Pair<Char, Int>): Int {
    val upperBound = 100
    val numberEffectiveDials = next.second.mod(upperBound)
    if (next.first == 'L') {
        val remainder = acc - numberEffectiveDials
        val returnValue = if (remainder >= 0) remainder
        else upperBound + remainder
        if (returnValue == 0) updateCountZero() // dirty side effect
        return returnValue

    }
    if (next.first == 'R') {
      val remainder = acc + numberEffectiveDials
        val returnValue = if (remainder < upperBound) remainder else if (remainder == upperBound) 0  else remainder - upperBound
        if (returnValue == 0) updateCountZero() // dirty side effect
        return returnValue
    }
    return -1
}

fun updateCountZero() { countZero++ }


