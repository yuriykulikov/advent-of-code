import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import kotlin.math.abs

/*
Day 3: Foggy Forest

Count grid-aligned squares with trees (#) at all four corners.
Other positions contain ground (.). Trees inside or along the edges are allowed.
*/
class Day3 {
    @Test
    fun silverTest() {
        countSquares(
            """
            #...#
            .....
            .....
            .....
            #...#
            """.trimIndent()
        ).shouldBe(1)
    }

    @Test
    fun silverTest1() {
        countSquares(
            """
            .#..#
            .....
            .....
            .#..#
            .....
            """.trimIndent()
        ).shouldBe(1)
    }

    @Test
    fun silverTest2() {
        countSquares(
            """
            .....
            .....
            .##..
            .##..
            .....
            """.trimIndent()
        ).shouldBe(1)
    }

    @Test
    fun silverTest3() {
        countSquares(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """.trimIndent()
        ).shouldBe(1)
    }

    @Test
    fun silverTest4() {
        countSquares(
            """
            #..#
            .##.
            .##.
            #..#
            """.trimIndent()
        ).shouldBe(2)
    }

    @Test
    fun silverTest5() {
        countSquares(
            """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """.trimIndent()
        ).shouldBe(2)
    }

    @Test
    fun silverTest6() {
        countSquares(
            """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """.trimIndent()
        ).shouldBe(2)
    }

    @Test
    fun silverTest7() {
        countSquares(
            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """.trimIndent()
        ).shouldBe(2)
    }

    @Test
    fun silverTest8() {
        countSquares(
            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """.trimIndent()
        ).shouldBe(5)
    }

    @Test
    fun silverTest9() {
        countSquares(
            """
            #####
            #####
            #####
            #####
            #####
            """.trimIndent()
        ).shouldBe(30)
    }

    @Test
    fun silver() {
        countSquares(loadResource("Day3"))
            .shouldBe(357)
    }

    @Test
    fun goldTest() {
        countSquaresWithRotation(
            """
            #...#
            .....
            .....
            .....
            #...#
            """.trimIndent()
        ).shouldBe(1)
    }

    @Test
    fun goldTest1() {
        countSquaresWithRotation(
            """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """.trimIndent()
        ).shouldBe(6)
    }

    @Test
    fun goldTest2() {
        countSquaresWithRotation(
            """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
                """.trimIndent()
        ).shouldBe(6)
    }

    @Test
    fun goldTest3() {
        countSquaresWithRotation(
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent()
        ).shouldBe(5)
    }

    @Test
    fun goldTest4() {
        countSquaresWithRotation(
            """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """.trimIndent()
        ).shouldBe(196)
    }

    @Test
    fun gold() {
        countSquaresWithRotation(loadResource("Day3"))
            .shouldBe(1588)
    }

    private fun countSquares(input: String): Int {
        val map = parseMap(input)
        val trees = map.filterValues { it == '#' }.keys
        val treesByX = trees.groupBy { it.x }
        val treesByY = trees.groupBy { it.y }

        return trees.flatMap { point ->
            treesByX.getValue(point.x).flatMap { sameX ->
                treesByY.getValue(point.y).mapNotNull { sameY ->
                    val side = abs(sameX.y - point.y)
                    val opposite = Point(sameY.x, sameX.y)
                    if (side > 0 && side == abs(sameY.x - point.x) && map[opposite] == '#') {
                        setOf(point, sameX, sameY, opposite)
                    } else {
                        null
                    }
                }
            }
        }.distinct().count()
    }

    private fun countSquaresWithRotation(input: String): Int {
        val map = parseMap(input)
        val trees = map.filterValues { it == '#' }.keys
        return trees
            // pairs of trees
            .flatMap { point ->
                trees.minus(point).map { other -> point to other }
            }
            // rectangles of trees
            .mapNotNull { (a, b) ->
                val vector = b - a
                check(a != b)
                val c = a + vector.rotateCW()
                val d = b + vector.rotateCW()
                setOf(a, b, c, d).takeIf { point -> point.all { it in trees } }
            }.distinct()
            .count()
    }

}
