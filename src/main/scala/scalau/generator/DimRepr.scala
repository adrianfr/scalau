package scalau.generator

import scalau.BaseUnits

/**
 * A Dimension object representation
 */
case class DimRepr(name: String,
                   baseUnits: String,
                   baseUnitsMap: Map[String, Int],
                   mainUnit: String,
                   allUnits: Map[String, Double],   // size of each unit in the main unit
                   offsets: Map[String, Double])    // zero points of the units that have one, in the main unit

/**
 * A parser and builder for Dimension objects
 */
object DimRepr {

  def parse(line: String): DimRepr = {
    val elem = line.split(';').map(_.trim)
    require(elem.size>2)
    val name = elem(0)
    val baseUnits = elem(1)
    val mainUnit = elem(2)
    val units = elem.drop(2).map(parseUnit)
    val allUnits = units.map { case (unit, factor, _) => unit -> factor }.toMap
    val offsets = units.collect { case (unit, _, Some(offset)) => unit -> offset }.toMap

    DimRepr(name, baseUnits, BaseUnits.parse(baseUnits), mainUnit, allUnits, offsets)
  }

  /**
   * Parses "_unit", "_unit=factor" or "_unit=factor+offset"
   */
  private def parseUnit(str: String): (String, Double, Option[Double]) = {
    val xs = str.split('=')
    require(xs.size == 1 || xs.size == 2, "wrong allUnits description: " + str)
    require(xs(0).startsWith("_"), "unit names must start with an underscore: " + str)
    if (xs.size == 1) (xs(0), 1.0, None)
    else {
      val nums = xs(1).split("(?<![eE])\\+").map(_.toDouble)   // the + in 1e+3 is not an offset
      require(nums.size <= 2, "wrong allUnits description: " + str)
      (xs(0), nums(0), nums.lift(1))
    }
  }
}
