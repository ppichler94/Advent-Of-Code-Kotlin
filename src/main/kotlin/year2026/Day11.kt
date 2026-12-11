package year2026

import lib.aoc.Day
import lib.aoc.Part
import lib.splitLines

fun main() {
  Day(11, 2026, PartA(), PartB()).run()
}

open class PartA : Part() {
  sealed interface Instruction {
    operator fun invoke(acc: Long): Long
  }

  data class Add(val x: Long, val condition: Condition?) : Instruction {
    override fun invoke(acc: Long): Long {
      if (condition?.invoke(acc) == false) {
        return acc
      }

      return acc + x
    }
  }

  data class Sub(val x: Long, val condition: Condition?) : Instruction {
    override fun invoke(acc: Long): Long {
      if (condition?.invoke(acc) == false) {
        return acc
      }

      return x - acc
    }
  }

  data class Condition(val type: ConditionType, val x: Long) {
    operator fun invoke(acc: Long): Boolean {
      return when (type) {
        ConditionType.Less -> acc < x
        ConditionType.Greater -> acc > x
      }
    }
  }

  enum class ConditionType {
    Less,
    Greater,
  }

  private fun String.toInstruction(): Instruction {
    val parts = split(" ")
    val condition =
      when {
        parts.size < 6 -> null
        parts[7] == "<" -> Condition(ConditionType.Less, parts[8].toLong())
        parts[7] == ">" -> Condition(ConditionType.Greater, parts[8].toLong())
        else -> throw Error("Invalid condition type: $this")
      }

    return when {
      parts[3] == "+" -> Add(parts[4].toLong(), condition)
      parts[3] == "-" -> Sub(parts[2].toLong(), condition)
      else -> throw Error("Invalid instruction: $this")
    }
  }

  private lateinit var instructions: List<Instruction>

  override fun parse(text: String) {
    instructions = text.splitLines().map { it.toInstruction() }
  }

  override fun compute(): String {
    var acc = 2026L
    instructions.forEach { acc = it(acc) }
    return acc.toString()
  }

  override val exampleAnswer = "3545"

  override val customExampleData =
    """
    acc = acc + 48 if acc < 460
    acc = 1538 - acc
    acc = 2109 - acc if acc > 1055
    acc = acc + 513
    acc = acc + -8 if acc > 1554
    acc = 3937 - acc
    acc = 4773 - acc if acc > 2385
    acc = acc + 1 if acc > 2380
    acc = 4765 - acc if acc < 2382
    acc = acc + -1 if acc < 2384
    acc = 4769 - acc if acc < 2385
    acc = acc + -359
    """
      .trimIndent()
}

class PartB : PartA() {
  override val exampleAnswer = "0"
}
