package scalau

import scala.annotation.implicitNotFound
import scala.collection.immutable.ListMap

/**
 * Generic Dimension class. 
 * The concrete type (Impl) is specified in the generated classes 
 */
trait Dimension {
  type Impl <: Quantity
  def build(x:Double): Impl
  def baseUnits: String                  // string representation of base units. e.g.: "_kg_m2__s3"
  def mainUnit: String                   // e.g. "_W"
  def allUnits: Map[String, Double]      // e.g. ("_J__s" -> 1.0, "_hp" -> 745.699872)
  def offsets: Map[String, Double] = Map.empty   // zero points that differ from the main unit's, e.g. ("_degC" -> 273.15)
  def name = getClass().getSimpleName()  // e.g. "Power"
  override def toString() = name

  /**
   * Base units as a Map. For example: "_kg_m2__s2"  ==>  Map("kg"->1, "m"->2, "s"->(-2))
   */
  def baseUnitsMap: Map[String, Int] = BaseUnits.parse(baseUnits)
}

object Quantity {
  /**
   * Used by the generated classes, so that sorted, max and min work on collections of one dimension
   */
  def orderingOf[Q <: Quantity]: Ordering[Q] =
    (a, b) => if (a.x == b.x) 0 else java.lang.Double.compare(a.x, b.x)   // compare alone tells 0.0 and -0.0 apart
}

/**
 * Quantity class. Holds a numeric value linked to a Dimension
 */
abstract class Quantity (val x: Double) extends Dimension {
  
  /**
   * @return the Double (scalar) value of the Quantity in the main unit
   */
  def get = x
  
  /**
   * Plain unit conversion
   * @return a scalar(Double) value representing the equivalent Quantity in the given unit 
   */
  def get(unit: String): Double = (x - offsets.getOrElse(unit, 0.0)) / factor(unit)

  private def factor(unit: String): Double = allUnits.getOrElse(unit,
    throw new IllegalArgumentException(
      "Unknown unit " + unit + " for " + name + "; expected one of: " + allUnits.keys.toList.sorted.mkString(", ")))

  /**
   * Splits the Quantity over multiple units, e.g. get("_ft", "_in") for feet and inches.
   * Every unit gets a whole number, except the smallest one, which gets the remainder.
   * If the Quantity is infinite, the largest unit gets Infinity and the others get 0.
   * @return the amount for each unit, from the largest unit to the smallest. The amounts add up to this Quantity
   */
  def get(unit1: String, unit2: String, moreUnits: String*): Map[String, Double] = {
    val units = (unit1 :: unit2 :: moreUnits.toList).distinct.sortBy(u => -factor(u))
    for (u <- units) require(!offsets.contains(u), "Can't split into " + u + ", because its zero point is not 0 " + mainUnit)
    val sign = if (x < 0) -1.0 else 1.0
    var rest = math.abs(x)
    val whole = units.init.map { u =>
      val amount = rest / factor(u)
      val nearest = math.rint(amount)
      // rounding errors must not turn exactly 6 feet into 5 feet and 12 inches
      val roundingError = 8 * math.max(math.ulp(amount), math.ulp(x) / factor(u))
      val n = if (math.abs(amount - nearest) <= roundingError) nearest else math.floor(amount)
      rest = if (n.isInfinite) 0.0 else math.max(0.0, rest - n * factor(u))
      u -> n
    }
    val amounts = whole :+ (units.last -> rest / factor(units.last))
    ListMap.from(amounts.map { case (u, n) => u -> (sign * n + 0.0) })   // + 0.0 turns -0.0 into 0.0
  }
  
  /**
   * Quantities are equal if they have the same dimension and the same value
   */
  override def equals(other: Any): Boolean = other match {
    case that: Quantity => (this eq that) || (getClass == that.getClass && x == that.x)
    case _ => false
  }
  override def hashCode: Int = (getClass, x).##

  /**
   * The exact value in the main unit, formatted the same way on every system. For example: "7.62 _m (Length)"
   */
  override def toString() = s"$x $mainUnit ($name)"
}

/**
 * Addition, Subtraction with identical Dimensions
 * Multiplication, Division with scalars
 * In all these cases the result is of the same dimension
 */
trait Addable {
  self: Quantity =>

  def +(other: Impl): Impl = build(x + other.x)
  def -(other: Impl): Impl = build(x - other.x)
  def unary_- : Impl = build(-x)
  def abs: Impl = build(math.abs(x))

  def *(num: Double): Impl = build(x * num)
  def /(num: Double): Impl = build(x / num)

  /**
   * Division with same dimension => scalar
   */
  def /(other: Impl): Double = x / other.x
}

/**
 * Marks the implicits for square roots. It can't be Null, because then multiplication implicits would match too
 */
object SquareRoot

/**
 * Multiplication and Division with other dimensions, and square root.
 * The implicits calculate the result and specify its type. Without an implicit, the operation is not allowed
 */
trait Multipliable[A <: Quantity] {
  self: A =>

  def *[B <: Quantity, Res <: Quantity](other: B)(implicit
      @implicitNotFound("${A} * ${B} is not an allowed operation") mult: (A, B) => Res): Res =
    mult(self, other)

  def /[B <: Quantity, Res <: Quantity](other: B)(implicit
      @implicitNotFound("${A} / ${B} is not an allowed operation") divide: (A, B, Null) => Res): Res =
    divide(self, other, null)

  def sqrt[Res <: Quantity](implicit
      @implicitNotFound("${A} has no square root") sqroot: (A, SquareRoot.type) => Res): Res =
    sqroot(self, SquareRoot)
}

/**
 * Basic comparison operators. Will accept only the same Dimension
 */
trait Comparable {
  self: Quantity =>
  def >(other: Impl) = x > other.x
  def >=(other: Impl) = x >= other.x
  def <(other: Impl) = x < other.x
  def <=(other: Impl) = x <= other.x
  // Unlike == and !=, which accept anything, these don't compile for different dimensions
  def ===(other: Impl) = x == other.x
  def =!=(other: Impl) = x != other.x

  /**
   * Approximately equal: ignores rounding errors, by allowing a relative difference of 1e-9.
   * Only 0 is approximately equal to 0. Use isCloseTo if the expected value is 0
   */
  def =~(other: Impl): Boolean = differsAtMost(other, 1e-9 * math.max(math.abs(x), math.abs(other.x)))

  /**
   * Approximately equal, with the largest difference that is allowed
   */
  def isCloseTo(other: Impl, tolerance: Impl): Boolean = differsAtMost(other, tolerance.x)

  private def differsAtMost(other: Impl, max: Double) = {
    val difference = math.abs(x - other.x)
    x == other.x || (!difference.isInfinite && difference <= max)
  }
}
