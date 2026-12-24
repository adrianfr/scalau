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

  private val DimensionName = "\\p{Lu}[\\p{L}\\p{N}]*"
  private val UnitName = "__?\\p{L}[\\p{L}\\p{N}_]*"

  // the generated code uses these names itself
  private val reserved = Set("Double", "String", "Map", "Null", "Ordering", "Quantity", "Addable", "Multipliable",
    "Comparable", "SquareRoot", "DimDouble", "UnitSyntax")

  def parse(line: String): DimRepr = {
    def check(ok: Boolean, problem: => String) = require(ok, problem + ", in: " + line)

    val elem = line.split(';').map(_.trim).toList
    check(elem.size > 2, "A dimension needs a name, base units and a main unit")
    val name :: baseUnits :: mainUnit :: _ = elem: @unchecked
    check(name.matches(DimensionName), "A dimension name must start with a capital and have only letters and digits: " + name)
    check(!reserved(name), "This name can't be used for a dimension: " + name)
    check(!mainUnit.contains('='), "The main unit can't have a factor: " + mainUnit)

    val units = elem.drop(2).map(parseUnit(_, check(_, _)))
    val names = units.map(_._1)
    check(names.distinct == names, "Units listed twice: " + names.diff(names.distinct).distinct.mkString(", "))
    val allUnits = units.map { case (unit, factor, _) => unit -> factor }.toMap
    val offsets = units.collect { case (unit, _, Some(offset)) => unit -> offset }.toMap

    DimRepr(name, baseUnits, BaseUnits.parse(baseUnits), mainUnit, allUnits, offsets)
  }

  /**
   * Parses "_unit", "_unit=factor" or "_unit=factor+offset"
   */
  private def parseUnit(str: String, check: (Boolean, => String) => Unit): (String, Double, Option[Double]) = {
    val xs = str.split("=", -1).map(_.trim)
    val name = xs(0)
    check(name.matches(UnitName), "A unit name must start with an underscore and a letter: " + str)
    check(xs.size <= 2, "Expected _unit=factor or _unit=factor+offset: " + str)
    if (xs.size == 1) (name, 1.0, None)
    else {
      val nums = xs(1).split("(?<![eE])\\+", -1).map(_.trim.toDoubleOption.filter(n => !n.isNaN && !n.isInfinite))   // the + in 1e+3 is not an offset
      check(nums.size <= 2 && nums.forall(_.isDefined), "Expected _unit=factor or _unit=factor+offset: " + str)
      check(nums(0).exists(_ > 0), "A factor must be greater than 0: " + str)
      (name, nums(0).get, nums.lift(1).flatten)
    }
  }
}
