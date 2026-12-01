package year2026

import lib.aoc.Day
import lib.aoc.Part
import lib.splitLines

fun main() {
  Day(1, 2026, PartA1(), PartB1()).run()
}

open class PartA1 : Part() {
  protected lateinit var numbers: List<Int>

  override fun parse(text: String) {
    numbers = text.splitLines().map { it.toInt() }
  }

  override fun compute(): String {
    return numbers
      .groupBy { it }
      .mapValues { it.value.size }
      .entries
      .sortedBy { it.value }
      .reversed()
      .take(3)
      .map { it.key }
      .fold(1) { acc, it -> acc * it }
      .toString()
  }

  override val exampleAnswer = "186276"
}

class PartB1 : PartA1() {
  override fun compute(): String {
    return numbers
      .groupBy { it }
      .mapValues { it.value.size }
      .entries
      .sortedBy { it.value }
      .take(3)
      .map { it.key }
      .fold(1) { acc, it -> acc * it }
      .toString()
  }

  override val exampleAnswer = "193050"
}
