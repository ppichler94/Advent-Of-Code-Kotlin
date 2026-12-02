package lib.aoc

import java.util.Locale
import lib.Util
import kotlin.time.Duration
import kotlin.time.Duration.Companion.microseconds
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds
import kotlin.time.DurationUnit
import kotlin.time.measureTimedValue

enum class PartName(val value: Int) {
    A(1), B(2)
}

data class TestCase(val name: String, val input: String, val expected: String)

abstract class Part {
    abstract fun parse(text: String)
    abstract fun compute(): String

    fun run(puzzle: Puzzle, partName: PartName) {
        val testSuccessful = runTests(puzzle.exampleData)
        if (testSuccessful) {
            val solution = runPuzzle(puzzle.inputData)
            puzzle.submit(partName, solution)
        }
    }

    private fun runTests(exampleInput: String): Boolean {
        println("Running tests...")
        val exampleData = customExampleData ?: exampleInput
        val exampleSuccessful = runTest(TestCase("Example", exampleData, exampleAnswer))
        val testsSuccessful = testCases.all { runTest(it) }
        return exampleSuccessful and testsSuccessful
    }

    private fun runTest(testCase: TestCase): Boolean {
        print("  ")
        val (_, parseRuntime) = measureTimedValue { parse(testCase.input) }
        val (solution, computeRuntime) = measureTimedValue { compute() }
        val successful = testCase.expected.isEmpty() || solution == testCase.expected
        print(Util.colored(">> ", if (successful) Util.Color.GREEN else Util.Color.RED))
        print("TestCase '${testCase.name}' ")
        if (successful) {
            print(Util.colored("OK", Util.Color.GREEN))
        } else {
            print(Util.colored("failed", Util.Color.RED))
            print(" Expected: ${testCase.expected}")
        }
        print(" Result: $solution ${formatTimings(parseRuntime, computeRuntime)}\n")
        return successful
    }

    private fun runPuzzle(inputData: String): String {
        println("Running puzzle...")
        val (_, parseRuntime) = measureTimedValue { parse(inputData) }
        val (solution, computeRuntime) = measureTimedValue { compute() }
        println("  >> ${formatTimings(parseRuntime, computeRuntime)}")
        return solution
    }

    open val testCases = sequence<TestCase> {}

    open val customExampleData: String?
        get() = null

    abstract val exampleAnswer: String
}

internal fun formatTimings(parseRuntime: Duration, computeRuntime: Duration): String {
    val totalRuntime = parseRuntime + computeRuntime
    return "Parse: ${formatDuration(parseRuntime)} Compute: ${formatDuration(computeRuntime)} Total: ${formatDuration(totalRuntime)}"
}

private fun formatDuration(duration: Duration): String {
    val (value, unit) = when {
        duration < 1.microseconds -> duration.toDouble(DurationUnit.NANOSECONDS) to "ns"
        duration < 1.milliseconds -> duration.toDouble(DurationUnit.MICROSECONDS) to "µs"
        duration < 1.seconds -> duration.toDouble(DurationUnit.MILLISECONDS) to "ms"
        else -> duration.toDouble(DurationUnit.SECONDS) to "s"
    }
    return String.format(Locale.ROOT, "%.2f %s", value, unit)
}