package days2026

import Day

fun main() {
    println(Day02.toString())
}

object Day02 : Day(2026, 2, "Fulminating Farmland") {
    val colorPattern = "roygbv"

    override fun beforeParts() {}

    override fun partOne(): Any {
        val program = inputString
        val wholePattern = colorPattern.repeat(program.length)
        var startIndex = 0
        var inc = 0

        program.toCharArray().forEach {
            val findIndex = wholePattern.indexOf(
                char = it,
                startIndex = startIndex + 1,
            )
            if (findIndex != -1) {
                inc += (findIndex - startIndex)
                startIndex = findIndex
            }
        }
        return inc

    }

    override fun partTwo(): Any {
        val program = inputString
        val wholePattern = colorPattern.repeat(program.length)
        var startIndex = 0
        var inc = 0

        val rearrangedProgram = rearrangeProgram(program)
        rearrangedProgram.toCharArray().forEach {
            val findIndex = wholePattern.indexOf(
                char = it,
                startIndex = startIndex + 1,
            )
            if (findIndex != -1) {
                inc += (findIndex - startIndex)
                startIndex = findIndex
            }
        }
        return inc
    }

    private fun rearrangeProgram(program: String): String {
        val newColorPattern = colorPattern.first() + colorPattern.reversed().take(colorPattern.length - 1)
        var newProgram = ""
        newColorPattern.forEachIndexed { index, char ->
            val count = program.count { it == char }
            newProgram += char.toString().repeat(count)
        }
        return newProgram
    }
}


