package lib.aoc

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.microseconds
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.nanoseconds
import kotlin.time.Duration.Companion.seconds

class PartTimingTest {
    @Test
    fun formatTimingsUsesAdaptiveUnitsAndTwoDecimalPlaces() {
        assertEquals("Parse: 999.00 ns Compute: 1.00 µs Total: 2.00 µs", formatTimings(999.nanoseconds, 1.microseconds))
        assertEquals("Parse: 1.00 ms Compute: 1.25 ms Total: 2.25 ms", formatTimings(1.milliseconds, 1.25.milliseconds))
        assertEquals("Parse: 1.00 s Compute: 1.25 s Total: 2.25 s", formatTimings(1.seconds, 1.25.seconds))
    }
}