package scalau

import scala.annotation.implicitNotFound

/**
 * Operations with a number on the left side: 2.0 * length, 1.0 / time.
 * The generated UnitSyntax classes extend this
 */
class DimDouble (d: Double) {
  def /[B <: Quantity, Res <: Quantity](other: B)(implicit
      @implicitNotFound("number / ${B} is not an allowed operation") divide: (Double, B, Null) => Res): Res =
    divide(d, other, null)

  def *(other: Quantity): other.Impl = other.build(d * other.x)
}
