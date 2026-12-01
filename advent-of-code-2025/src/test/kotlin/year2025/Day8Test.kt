package year2025

import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import loadResource
import org.junit.jupiter.api.Test
import kotlin.math.abs

class Day8Test {
    private val example = """
162,817,812
57,618,57
906,360,560
592,479,940
352,342,300
466,668,158
542,29,236
431,825,988
739,650,466
52,470,668
216,146,977
819,987,18
117,168,530
805,96,715
346,949,466
970,615,88
941,993,340
862,61,35
984,92,344
425,690,689
        """.trimIndent()

    data class Point3D(
        val x: Int,
        val y: Int,
        val z: Int,
    ) {
        override fun toString(): String {
            return "$x,$y,$z"
        }
    }

    @Test
    fun `Silver example - multiply together the sizes of the three largest circuits`() {
        connectCircuits(example, 10).shouldBe(40)
    }

    @Test
    fun `Silver - multiply together the sizes of the three largest circuits`() {
        connectCircuits(loadResource("Day8"), 1000).shouldBe(121770)
    }

    @Test
    fun `Gold example - connect to one`() {
        connectCircuitsUntilConnected(example).shouldBe(25272)
    }

    @Test
    fun `Gold - connect to one`() {
        connectCircuitsUntilConnected(loadResource("Day8")).shouldBe(7893123992)
    }

    private fun connectCircuits(input: String, howMany: Int): Long {
        val circuits = Circuits()
        val junctions = input.lines().map { line ->
            val (x, y, z) = line.split(",").map { it.toInt() }
            Point3D(x, y, z)
        }
        connectionsSortedByDistance(junctions).take(howMany).forEach { (l, r) ->
            circuits.connect(l, r)
        }

        return circuits
            .sets
            .sortedByDescending { it.size }
            .take(3)
            .map { it.size.toLong() }
            .reduce { l, r -> l * r }

    }

    private fun connectionsSortedByDistance(junctions: List<Point3D>): List<Pair<Point3D, Point3D>> {
        val byDistance = junctions
            .asSequence()
            .flatMapIndexed { index, l -> junctions.drop(index + 1).map { r -> l to r } }
            .map { it to distance(it.first, it.second) }
            .sortedBy { (_, d) -> d }
            .map { it.first }
            .onEach { (l, r) -> check(l != r) }
            .toList()

        byDistance.shouldHaveSize(junctions.size * (junctions.size - 1) / 2)
        return byDistance
    }

    private fun connectCircuitsUntilConnected(input: String): Long {
        val circuits = Circuits()
        val junctions = input.lines().map { line ->
            val (x, y, z) = line.split(",").map { it.toInt() }
            Point3D(x, y, z)
        }
        val connectionsSortedByDistance = connectionsSortedByDistance(junctions)
        connectionsSortedByDistance.forEach { (l, r) ->

            circuits.connect(l, r)
            if (circuits.sets.size == 1 && circuits.sets.first().size == junctions.size) {
                return l.x.toLong() * r.x.toLong()
            }
        }
        error("Should not get there")
    }

    class Circuits {
        val sets: MutableSet<MutableSet<Point3D>> = mutableSetOf()

        fun connect(
            a: Point3D,
            b: Point3D,
        ) {
            val aSet = sets.firstOrNull { a in it }
            val bSet = sets.firstOrNull { b in it }
            when {
                aSet == null && bSet == null -> {
                    sets.add(mutableSetOf(a, b))
                }
                aSet == bSet -> Unit
                aSet != null && bSet != null -> {
                    // this works
                    sets.removeIf { it == aSet }
                    sets.removeIf { it == bSet }
                    // this does not work
                    // sets.remove (aSet)
                    // sets.remove (bSet)
                    val joined = mutableSetOf<Point3D>()
                    joined.addAll(aSet)
                    joined.addAll(bSet)
                    sets.add(joined)
                }

                aSet != null && bSet == null -> {
                    aSet.add(b)
                }

                aSet == null && bSet != null -> {
                    bSet.add(a)
                }
            }
        }
    }


    private fun distance(a: Point3D, b: Point3D): Long {
        return abs(a.x - b.x).pow(2) + abs(a.y - b.y).pow(2) + abs(a.z - b.z).pow(2)
    }
}