package scalau

import scalau.units.Units_SI_extra._

/**
 * A rough comparison of the speed of quantities and plain Doubles. Run it with: sbt "Test/runMain scalau.SpeedTest"
 */
object SpeedTest {

  val n = 5000000

  def quantities(): Double = {
    var sum = 0.0._m2__s2
    var i = 0
    while (i < n) { sum = sum + i._m__s * 4.5._m__s; i += 1 }
    sum.x
  }

  def doubles(): Double = {
    var sum = 0.0
    var i = 0
    while (i < n) { sum = sum + i * 4.5; i += 1 }
    sum
  }

  def nanosPerStep(code: () => Double): Double = {
    val t1 = System.nanoTime
    val res = code()
    val time = System.nanoTime - t1
    require(res > 0)   // also keeps the calculation from being optimized away
    time.toDouble / n
  }

  def main(args: Array[String]): Unit =
    for ((label, code) <- List[(String, () => Double)]("Quantity" -> (() => quantities()), "Double" -> (() => doubles()))) {
      val best = List.fill(10)(nanosPerStep(code)).min   // the first runs only warm up the JVM
      println(f"$label%-10s $best%.2f ns per multiplication and addition")
    }
}
