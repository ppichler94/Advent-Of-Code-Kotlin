package year2026

import lib.aoc.Day
import lib.aoc.Part
import lib.aoc.TestCase

fun main() {
  Day(2, 2026, PartA2(), PartB2()).run()
}

open class PartA2 : Part() {
  protected lateinit var program: List<Int>

  override fun parse(text: String) {
    program = text.map { i ->
      when (i) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> throw IllegalArgumentException("Illegal character $i")
      }
    }
  }

  override fun compute(): String {
    var position = 0
    var totalDistance = 0
    program.forEach {
      totalDistance += distance(it, position)
      position = it
    }

    return totalDistance.toString()
  }

  private fun distance(instruction: Int, position: Int): Int {
    val distance = (instruction - position).mod(6)
    return if (distance == 0) {
      6
    } else {
      distance
    }
  }

  override val exampleAnswer = "16"
  override val customExampleData = "obbvb"

  override val testCases =
    sequence<TestCase> {
      yield(TestCase("roygbv", "roygbv", "11"))
      yield(TestCase("vbgyor", "vbgyor", "30"))
      yield(TestCase("vvvvvv", "vvvvvv", "35"))
    }
}

class PartB2 : PartA2() {
  override fun compute(): String {
    val instructions = program.groupingBy { it }.eachCount().toMutableMap()
    val totalInstructions = instructions.values.sum()
    var position = 0
    var totalDistance = 0

    val hasInstruction = { it: Int -> it in instructions && instructions[it]!! > 0 }

    repeat(totalInstructions) {
      for (distance in 6 downTo 1) {
        val instruction = (distance + position).mod(6)
        if (hasInstruction(instruction)) {
          instructions[instruction] = instructions[instruction]!! - 1
          totalDistance += distance
          position = instruction
          break
        }
      }
    }

    return totalDistance.toString()
  }

  override val exampleAnswer = "32"
  override val customExampleData = "rybryb"

  override val testCases =
    sequence<TestCase> {
      yield(TestCase("vrvbvg", "vrvbvg", "33"))
      yield(TestCase("groovyyoyo", "groovyyoyo", "55"))
      yield(TestCase("roygbvroygbvroygbv", "roygbvroygbvroygbv", "103"))
    }
}
