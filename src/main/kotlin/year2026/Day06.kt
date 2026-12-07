package year2026

import lib.MutableGrid2d
import lib.TraversalBreadthFirstSearch
import lib.aoc.Day
import lib.aoc.Part
import lib.splitLines
import kotlin.math.sqrt

fun main() {
  Day(6, 2026, PartA6(), PartB6()).run()
}

open class PartA6 : Part() {
  protected lateinit var graph: MutableMap<Int, MutableSet<Int>>

  override fun parse(text: String) {
    graph = mutableMapOf()
    text.splitLines().forEach { line ->
      val (idText, edgeText) = line.split("-")
      val id = idText.toInt()
      val edges = edgeText.split(',').map(String::toInt)
      graph.computeIfAbsent(id) { mutableSetOf() }.addAll(edges)
      edges.forEach { graph.computeIfAbsent(it) { mutableSetOf() }.add(id) }
    }
  }

  override fun compute(): String {
    while (graph.size > 1) {
      val border = graph.filter { it.value.size < 4 }.map { it.key }
      border.forEach {
        graph.remove(it)
        graph.values.forEach { edges -> edges.remove(it) }
      }
    }

    return graph.keys.first().toString()
  }

  override val exampleAnswer = "6"
}

class PartB6 : PartA6() {
  fun dist(a: Int, b: Int): Int {
    val t =
      TraversalBreadthFirstSearch<Int> { state, _ ->
          graph[state]!!
        }
        .startFrom(a)
        .goTo(b)

    return t.depth
  }

  override fun compute(): String {
    val corners = graph.entries.filter { it.value.size == 2 }.map { it.key }
    val n = sqrt(graph.size.toDouble()).toInt()

    val placed = mutableSetOf<Int>()
    val grid = MutableGrid2d( (0 until n).map { (0 until n).map { 0 }.toMutableList() }.toMutableList() )

    grid[0, 0]= corners[0]
    placed.add(corners[0])

    for (x in 1 until n) {
      val neighbors = graph[grid[x-1, 0]]!!
      grid[x, 0] = neighbors.first {
        graph[it]!!.size <= 3 && it !in placed
      }
      placed.add(grid[x, 0])
    }

    for (y in 1 until n) {
      val neighbors = graph[grid[0, y - 1]]!!
      grid[0, y] = neighbors.first {
        graph[it]!!.size <= 3 && it !in placed
      }
      placed.add(grid[0, y])
    }

    for (y in 1 until n) {
      for (x in 1 until n) {
        val neighbors = graph[grid[x, y-1]]!!
        grid[x, y] = neighbors.first {
          grid[x, y - 1] in graph[it]!! && grid[x-1, y] in graph[it]!! && it !in placed
        }
        placed.add(grid[x, y])
      }
    }

    val pos1 = grid.findAll { it == 1 }.first()
    val pos2 = grid.findAll { it == 2 }.first()
    val pos3 = grid.findAll { it == 3 }.first()
    val pos2026 = grid.findAll { it == 2026 }.first()



    return ""
  }
}
