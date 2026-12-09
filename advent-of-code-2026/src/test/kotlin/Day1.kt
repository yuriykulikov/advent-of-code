import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class Day1 {

    val testInput = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
""".trimIndent()

    @Test
    fun silverTest() {
        multiplyCommonGizmos(testInput)
            .shouldBe(186276)
    }
    @Test
    fun silver() {
        multiplyCommonGizmos(loadResource("Day1"))
            .shouldBe(186276)
    }

    @Test
    fun goldTest() {
        multiplyUncommonGizmos(testInput)
            .shouldBe(193050)
    }
    @Test
    fun gold() {
        multiplyUncommonGizmos(loadResource("Day1"))
            .shouldBe(80366627)
    }


    private fun multiplyCommonGizmos(input: String): Int =
        input.lines().map { it.toInt() }.groupBy { it }.entries.sortedByDescending { it.value.size }
            .map { it.key }.take(3)
            .reduce { l, r -> l * r }

    private fun multiplyUncommonGizmos(input: String): Int =
        input.lines().map { it.toInt() }.groupBy { it }.entries.sortedBy { it.value.size }
            .map { it.key }.take(3)
            .reduce { l, r -> l * r }



}