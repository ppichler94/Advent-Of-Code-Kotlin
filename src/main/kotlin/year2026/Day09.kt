package year2026

import lib.Grid2d
import lib.MutableGrid2d
import lib.Position
import lib.aoc.Day
import lib.aoc.Part
import lib.math.Vector
import lib.splitLines

fun main() {
  Day(9, 2026, PartA9(), PartB9()).run()
}

open class PartA9 : Part() {
  private lateinit var grid: MutableGrid2d<Char>

  override fun parse(text: String) {
    grid = Grid2d.ofLines(text.splitLines()).toMutable()
  }

  override fun compute(): String {
    replaceDamagedTraces()
    return getPrintingTime().toString()
  }

  private fun replaceDamagedTraces() {
    while (true) {
      val damaged = grid.findAll(listOf('.'))
      var replaced = 0
      damaged.forEach {
        val newChar = getTrace(it)
        grid[it] = newChar
        if (newChar != '.') {
          replaced++
        }
      }
      if (replaced == 0) {
        break
      }
    }
  }

  private fun getPrintingTime(): Long {
    var time = 0L
    grid.content.forEachIndexed { y, line ->
      line.forEachIndexed { x, c ->
        time += c.printingTime() * Position.at(x, y).factor()
      }
    }
    return time
  }

  private fun getTrace(pos: Position): Char {
    val top = grid.getOrNull(pos + Vector.UP)?.let { (if (it == '.') 0 else getCode(it)) and 0b0100 } ?: 0
    val left = grid.getOrNull(pos + Vector.LEFT)?.let { (if (it == '.') 0 else getCode(it)) and 0b1000 } ?: 0
    val bottom = grid.getOrNull(pos + Vector.DOWN)?.let { (if (it == '.') 0 else getCode(it)) and 0b0001 } ?: 0
    val right = grid.getOrNull(pos + Vector.RIGHT)?.let { (if (it == '.') 0 else getCode(it)) and 0b0010 } ?: 0

    val c = getChar(((top or left or bottom or right) shl 2) % 15)

    if (c != null) {
      return c
    }

    val top1 = grid.getOrNull(pos + Vector.UP)?.let { getCode(it) and 0b0100 } ?: 0
    val left1 = grid.getOrNull(pos + Vector.LEFT)?.let { getCode(it) and 0b1000 } ?: 0
    val bottom1 = grid.getOrNull(pos + Vector.DOWN)?.let { getCode(it) and 0b0001 } ?: 0
    val right1 = grid.getOrNull(pos + Vector.RIGHT)?.let { getCode(it) and 0b0010 } ?: 0

    return getChar(((top1 or left1 or bottom1 or right1) shl 2) % 15) ?: '.'
  }

  private fun getChar(code: Int): Char? {
    return when (code) {
      0b1111 -> '.'
      0b0101 -> '|'
      0b1010 -> '-'
      0b1100 -> 'F'
      0b0110 -> '7'
      0b1001 -> 'L'
      0b0011 -> 'J'
      else -> null
    }
  }

  /**
   * Encodes the chars into a bitmask The bits for the directions are RDLU with R - right, D - down, L - left, U - up
   */
  private fun getCode(char: Char): Int {
    return when (char) {
      '.' -> 0b1111
      '|' -> 0b0101
      '-' -> 0b1010
      'F' -> 0b1100
      '7' -> 0b0110
      'L' -> 0b1001
      'J' -> 0b0011
      '#' -> 0b0000
      else -> throw IllegalArgumentException("Unrecognized char: $char")
    }
  }

  private fun Position.factor(): Long {
    return this[0] * 1000L + this[1] + 1L
  }

  private fun Char.printingTime(): Long {
    return when (this) {
      '|' -> 2
      '-' -> 3
      'F' -> 5
      '7' -> 7
      'L' -> 11
      'J' -> 13
      else -> 0
    }
  }

  private fun MutableGrid2d<Char>.print() {
    println()
    content.forEach { line ->
      println(line.joinToString(""))
    }
  }

  override val exampleAnswer = "1853455"

  override val customExampleData =
    """
    ..........
    .|.F..|...
    ..|....-..
    ...L.F-..J
    L...#...-.
    .....-...|
    ..7#L..|..
    |.........
    ..||..-.-.
    ..........
    """
      .trimIndent()
}

class PartB9 : PartA9() {}
