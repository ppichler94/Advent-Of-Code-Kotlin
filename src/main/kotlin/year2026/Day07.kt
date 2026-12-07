package year2026

import lib.Position
import lib.aoc.Day
import lib.aoc.Part
import lib.math.Vector
import lib.math.div
import lib.math.minus
import lib.memoize
import lib.splitLines

fun main() {
  Day(7, 2026, PartA7(), PartB7()).run()
}

open class PartA7 : Part() {
  protected var getPositionMemoized = ::getPosition.memoize()
  protected lateinit var instructions: Map<String, String>

  override fun parse(text: String) {
    getPositionMemoized = ::getPosition.memoize()
    instructions = text.splitLines()
      .associate { line ->
        val (name, instruction) = line.split(" is ")
        name to instruction
      }
  }

  override fun compute(): String {
    return getPositionMemoized("SHOVEL").let { "${it[0]},${it[1]}" }
  }

  private fun getPosition(name: String): Position {
    val parts = instructions[name]!!.split(" ")
    if (parts[0] == "at") {
      val (x, y) = parts[1].split(",").map(String::toInt)
      return Position.at(x, y)
    }

    if (parts[0] == "between") {
      val a = getPositionMemoized(parts[1])
      val b = getPositionMemoized(parts[3])
      val offset = (b.position - a.position) / 2
      return a + offset
    }

    val (offsetX, offsetY) = parts[0].split(",").map(String::toInt)
    val origin = getPositionMemoized(parts[2])
    return origin + Vector.at(offsetX, offsetY)
  }

  override val exampleAnswer = "10185,13797"
}

class PartB7 : PartA7() {
  override fun compute(): String {
    if ("X" !in instructions) {
      return ""
    }
    return getPositionMemoized("X").let { "${it[0]},${it[1]}" }
  }

  override val exampleAnswer = ""
}
