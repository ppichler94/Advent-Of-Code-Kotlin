package year2026

import lib.aoc.Day
import lib.aoc.Part
import lib.splitLines

fun main() {
  Day(4, 2026, PartA4(), PartB4()).run()
}

open class PartA4 : Part() {
  protected lateinit var barcodes: List<String>

  override fun parse(text: String) {
    barcodes = text.splitLines()
  }

  override fun compute(): String {
    return barcodes
      .sumOf { barcode ->
        findLength(barcode)
      }
      .toString()
  }

  fun findLength(barcode: String): Int {
    val distinct =
      buildSet {
        add('?')
        addAll(barcode.asIterable())
      }
        .size - 1

    if (distinct == 0) {
      return 1
    }

    for (length in distinct..barcode.length) {
      val groups = barcode.windowed(length, length, true)

      if (
        (0..groups[0].length).all { i ->
          val differentColors =
            buildSet {
              add('?')
              groups.forEach { add(it.getOrElse(i) { '?' }) }
            }
              .size - 1

          differentColors <= 1
        }
      ) {
        return length
      }
    }

    throw IllegalStateException("Should not be reached")
  }

  override val exampleAnswer = "16"
}

class PartB4 : PartA4() {
  override fun parse(text: String) {
    barcodes = listOf(text.replace("\n", ""))
  }

  override val customExampleData =
    """
    rro??
    ?g
    ?g???
    ??r?????
    ??g?
    ??
    yy?v?o
    ???v
    b?g??
    ?y??v?or
    ????r?o
    ??
    ?????
    ?r??v?r
    """
      .trimIndent()

  override val exampleAnswer = "16"
}
