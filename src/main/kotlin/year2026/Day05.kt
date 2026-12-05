package year2026

import lib.aoc.Day
import lib.aoc.Part

fun main() {
  Day(5, 2026, PartA5(), PartB5()).run()
}

open class PartA5 : Part() {
  sealed class Button {
    abstract fun apply(v: Int): Int
  }

  class ValueButton(val value: Int) : Button() {
    override fun apply(v: Int): Int {
      return (v.toString() + value.toString()).toInt()
    }
  }

  class MultiplyButton(val value: Int) : Button() {
    override fun apply(v: Int): Int {
      return value * v
    }
  }

  class DivideButton(val value: Int) : Button() {
    override fun apply(v: Int): Int {
      return v / value
    }
  }

  class ReplaceButton(val a: Int, val b: Int) : Button() { // [A] -> [B]
    override fun apply(v: Int): Int {
      return v.toString().replace(a.toString(), b.toString()).toInt()
    }
  }

  class OctButton : Button() {
    override fun apply(v: Int): Int {
      return v.toString(8).toInt()
    }
  }

  class BackspaceButton : Button() {
    override fun apply(v: Int): Int {
      val stringVal = v.toString()
      if (stringVal.length <= 1) {
        return 0
      }
      return stringVal.dropLast(1).toInt()
    }
  }

  private lateinit var buttons: List<Button>

  override fun parse(text: String) {
    buttons =
      text.split(" ").map {
        val content = it.drop(1).dropLast(1)
        when {
          content == "oct" -> OctButton()
          content == "bksp" -> BackspaceButton()
          content[0] == '*' -> MultiplyButton(content.drop(1).toInt())
          content[0] == '/' -> DivideButton(content.drop(1).toInt())
          "->" in content -> {
            val parts = content.split("->")
            ReplaceButton(parts[0].toInt(), parts[1].toInt())
          }
          else -> ValueButton(content.toInt())
        }
      }
  }

  override fun compute(): String {
    val possible = mutableSetOf(0)
    repeat(3) {
      possible.addAll(pressButtons(possible))
    }

    return possible.sum().toString()
  }

  protected fun pressButtons(values: Set<Int>): List<Int> {
    return values.flatMap { d ->
      buttons.map { b ->
        b.apply(d)
      }
    }
  }

  override val exampleAnswer = "4268"
}

class PartB5 : PartA5() {
  override fun compute(): String {
    val possible = mutableSetOf(0)
    var oldSize = possible.size
    while (true) {
      val newValues = pressButtons(possible).filter { it.toString().length <= 4 }
      possible.addAll(newValues)
      if (possible.size == oldSize) {
        break
      }
      oldSize = possible.size
    }

    return possible.sum().toString()
  }

  override val exampleAnswer = "35332647"
}
