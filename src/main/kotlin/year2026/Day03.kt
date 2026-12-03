package year2026

import kotlin.math.min
import lib.Grid2d
import lib.Position
import lib.aoc.Day
import lib.aoc.Part
import lib.aoc.TestCase
import lib.math.Vector
import lib.math.times
import lib.splitLines

fun main() {
  Day(3, 2026, PartA3(), PartB3()).run()
}

open class PartA3 : Part() {
  data class Square(val trees: Set<Position>)

  protected lateinit var map: Grid2d<Char>

  override fun parse(text: String) {
    map = Grid2d.ofLines(text.splitLines())
  }

  override fun compute(): String {
    val trees = map.findAll(listOf('#'))
    val squares = mutableSetOf<Square>()

    trees.forEach {
      val maxSize = min(map.size[0] - it[0], map.size[1] - it[1])
      for (size in 1 until maxSize) {
        val topRight = it + Vector.RIGHT * size
        val bottomLeft = it + Vector.DOWN * size
        val bottomRight = it + Vector.at(1, 1) * size

        if (map[topRight] == '#' && map[bottomRight] == '#' && map[bottomLeft] == '#') {
          squares.add(Square(setOf(it, topRight, bottomLeft, bottomRight)))
        }
      }
    }

    return squares.size.toString()
  }

  override val exampleAnswer = "1"

  override val customExampleData =
    """
    #.###
    .##.#
    ##.##
    .#.#.
    .##.#
    """
      .trimIndent()

  override val testCases = sequence {
    yield(
      TestCase(
        "1 - 2 squares",
        """
        #..#
        .##.
        .##.
        #..#
        """
          .trimIndent(),
        "2",
      ),
    )
    yield(
      TestCase(
        "2 - 5 squares",
        """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """
          .trimIndent(),
        "5",
      ),
    )
    yield(
      TestCase(
        "3 - 30 squares",
        """
        #####
        #####
        #####
        #####
        #####
        """
          .trimIndent(),
        "30",
      ),
    )
  }
}

class PartB3 : PartA3() {

  override fun compute(): String {
    val trees = map.findAll(listOf('#'))
    val squares = mutableSetOf<Square>()

    // take two trees p and q from the list
    // then create two perpendicular positions r and s
    // if the positions r, s are trees and within the limits of the map, a square is found.
    for (i in trees.indices) {
      for (j in i + 1 until trees.size) {
        val p = trees[i]
        val q = trees[j]
        val dx = q[0] - p[0]
        val dy = q[1] - p[1]

        listOf(Vector.at(-dy, dx), Vector.at(dy, -dx)).forEach {
          val r = p + it
          val s = q + it
          if (r.isInLimits(map.limits) && s.isInLimits(map.limits) && map[r] == '#' && map[s] == '#') {
            squares.add(Square(setOf(p, q, r, s)))
          }
        }
      }
    }

    return squares.size.toString()
  }

  override val customExampleData =
    """
    .#...
    ....#
    .....
    #....
    ...#.
    """
      .trimIndent()

  override val exampleAnswer = "1"

  override val testCases = sequence {
    yield(
      TestCase(
        "1 - 6 squares",
        """
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..
        """
          .trimIndent(),
        "6",
      ),
    )
    yield(
      TestCase(
        "2 - 5 squares",
        """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """
          .trimIndent(),
        "5",
      ),
    )
    yield(
      TestCase(
        "3 - 196 squares",
        """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
        """
          .trimIndent(),
        "196",
      ),
    )
  }
}
