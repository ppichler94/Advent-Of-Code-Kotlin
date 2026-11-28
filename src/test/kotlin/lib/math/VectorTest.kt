package lib.math

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class VectorTest {
    @Test
    fun distanceToUsesAllComponents() {
        assertEquals(5.0f, Vector(listOf(1, 2, 2)).distanceTo(Vector(listOf(4, 6, 2))))
    }

    @Test
    fun distanceToRequiresMatchingDimensions() {
        assertFailsWith<IllegalArgumentException> {
            Vector(listOf(1)).distanceTo(Vector(listOf(1, 2)))
        }
    }
}