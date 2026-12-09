import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

/*
From a brief conversation, you learn that the robot's job is to follow a long series of colorful waypoints,
automatically watering, fertilizing, and weeding as it travels. The Elves are trying to figure out how far
the robot's current program will take it.

The waypoints appear in a repeating pattern of six colors: red (r), orange (o), yellow (y), green (g),
blue (b), and violet (v). The robot starts at a red waypoint. So, the first few waypoints look like this:

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...

The robot has a program (your puzzle input) which tells it which color of waypoint to go to next. The robot
always goes to the very next waypoint of the indicated color. So, if the robot were at a red waypoint, an
instruction of o would cause it to travel a distance of 1 (to the waypoint directly in front of it), while
an instruction of r would cause it to travel a distance of 6 before it found the next red waypoint.

For example, using ^ to mark the robot's current position, suppose the robot had a program of obbvb:

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
^ initial robot position

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
 ^ robot travels distance 1 to next orange waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
    ^ robot travels distance 3 to next blue waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
          ^ robot travels distance 6 to next blue waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
           ^ robot travels distance 1 to next violet waypoint

roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
                ^ robot travels distance 5 to next blue waypoint

After these instructions, the robot has traveled a total distance of 16.

Here are a few more examples:

A robot with program roygbv would travel a total distance of 11.
A robot with program vbgyor would travel a total distance of 30.
A robot with program vvvvvv would travel a total distance of 35.
*/
class Day2 {
    // private val waypoints = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv"
    private val waypoints = "roygbv"
    @Test
    fun silverTest() {
        runRobotRun("obbvb")
            .shouldBe(16)
    }
    @Test
    fun silverTest1() {
        runRobotRun("roygbv")
            .shouldBe(11)
    }

    @Test
    fun silverTest2() {
        runRobotRun("vbgyor")
            .shouldBe(30)
    }

    @Test
    fun silverTest3() {
        runRobotRun("vvvvvv")
            .shouldBe(35)
    }

    @Test
    fun silver() {
        runRobotRun(loadResource("Day2"))
            .shouldBe(3492)
    }

    @Test
    fun goldTest() {
        runRobotRunGold("rybryb")
            .shouldBe(32)
    }

    @Test
    fun goldTest1() {
        runRobotRunGold("vrvbvg")
            .shouldBe(33)
    }

    @Test
    fun goldTest2() {
        runRobotRunGold("groovyyoyo")
            .shouldBe(55)
    }

    @Test
    fun goldTest3() {
        runRobotRunGold("roygbvroygbvroygbv")
            .shouldBe(103)
    }

    @Test
    fun gold() {
        runRobotRunGold(loadResource("Day2"))
            .shouldBe(5749)
    }

    private fun runRobotRun(program: String): Int {
        return program.fold(0) { state, next ->
            nextWaypoint(state, next)
        }
    }

    private fun nextWaypoint(pos: Int, next: Char): Int {
        val loops = pos / waypoints.length
        val curr = pos % waypoints.length
        val target = waypoints.indexOf(next)

        return when {
            target > curr -> loops * waypoints.length + target
            else -> (loops + 1) * waypoints.length + target
        }
    }

    private fun runRobotRunGold(input: String): Int {
        // so how do we rearrange?
        // we have a pool of instructions and we have waypoints.
        val mut = input.toMutableList()
        var pos = 0
        while (mut.isNotEmpty()){
            val next = mut.maxBy { nextWaypoint(pos, it) }
            mut.remove(next)
            pos = nextWaypoint(pos, next)
        }
        return pos
    }
}