package days2026

import Day

fun main() {
    println(Day01.toString())
}

object Day01 : Day(2026, 1, "Dusty Shed") {
    private val list1 = mutableListOf<Int>()

    override fun beforeParts() {}

    // The three most common IDs on the list
    override fun partOne(): Any {
        val groupedMapByKey: Map<String, List<String>> = inputStringList.sorted().groupBy { it }
        val topThree = groupedMapByKey.entries
            .sortedByDescending { it.value.size }
            .take(3)
            .flatMap { it.value }
            .toSet()
            .map { it.toInt() }
            .toList()

        return topThree.fold(1) { result, number -> result * number }

    }

    // The three least common IDs on the list
    override fun partTwo(): Any {
        val groupedMapByKey: Map<String, List<String>> = inputStringList.sorted().groupBy { it }
        val topThree = groupedMapByKey.entries
            .sortedBy { it.value.size }
            .take(3)
            .flatMap { it.value }
            .toSet()
            .map { it.toInt() }
            .toList()

        return topThree.fold(1) { result, number -> result * number }
    }
}


