import org.junit.Assert
import org.junit.Test
import java.lang.Math.abs

class Day01 {
    companion object {
        fun part1(input: Iterable<String>) =
            input.map { if (it.startsWith('R'))  it.substring(1).toInt() else -it.substring(1).toInt()}
                .runningFold(50, { acum,it -> (100 + acum + it) % 100 })
                .count { it == 0 }

        fun part2(input: Iterable<String>) =
            part1(input) +
            input.map { if (it.startsWith('R'))  it.substring(1).toInt() else -it.substring(1).toInt()}
                .runningFold(50, { acum,it -> abs((acum + it) / 100) })
                .sum()

        @JvmStatic
        fun main(args: Array<String>) {
            val input = object {}.javaClass.getResource("Day01.txt")
                ?.readText()
                ?.split("\r\n")

            check(input != null)

            println("Day01 Part 1: ${part1(input)}")
            // println("Day01 Part 2: ${part2(input)}")
        }
    }
}

class TestDay01 {
    @Test
    fun test() {
        val input = listOf(
            "L68",
            "L30",
            "R48",
            "L5",
            "R60",
            "L55",
            "L1",
            "L99",
            "R14",
            "L82"
        )

        Assert.assertEquals(3, Day01.part1(input))
        Assert.assertEquals(6, Day01.part2(input))
    }
}