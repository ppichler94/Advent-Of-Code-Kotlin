package year2026

import lib.aoc.Day
import lib.aoc.Part
import lib.splitLines
import kotlin.math.ceil
import kotlin.math.sqrt

fun main() {
  Day(8, 2026, PartA8(), PartB8()).run()
}

open class PartA8 : Part() {
  private lateinit var seed: String
  protected var start: Long = 0
  private var length: Int = 0

  override fun parse(text: String) {
    val lines = text.splitLines()
    seed = lines[0].split(": ")[1]
    start = lines[1].split(": ")[1].toLong()
    length = lines[2].split(": ")[1].toInt()
  }

  override fun compute(): String {
    var password = ""
    repeat(length) {
      val seedIndex = findCharPos(start + it).toInt() - 1
      password += seed[seedIndex]
    }

    return password
  }

  fun findCharPos(pos: Long): Long {
    var pos = pos
    while (pos > seed.length) {
      val triOffset = pos - seed.length
      val n = ceil((-1.0 + sqrt(1.0 + 8.0 * triOffset)) / 2.0).toLong()
      assert(n > 0)

      val triNumber = n * (n + 1) / 2
      val offset = triOffset - triNumber + n

      pos = 2 * n - offset

    }
      return pos
  }

  override val exampleAnswer = "dceacbed"
}

class PartB8 : PartA8() {
  override fun config() {
    start += 100_000_000_000_000
  }

  override val exampleAnswer = "edebcaac"
}
