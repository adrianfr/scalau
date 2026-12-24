package scalau

import scalau.units.Units_SI_extra._

class DimTest extends munit.FunSuite {

  def near(q: Quantity, expected: Double)(implicit loc: munit.Location): Unit =
    assertEqualsDouble(q.x, expected, 1e-9 * math.max(1.0, math.abs(expected)))

  test("unit conversions") {
    near(36.0._km__h, 10)
    near(36.0._km__hour, 10)
    assertEqualsDouble(10.0._m__s get "_km__h", 36, 1e-9)
    near(units.Units_SI.UnitSyntax(36.0)._km__h, 10)
    near(units.Units_Imperial.UnitSyntax(36.0)._km__h, 10)
    near(5._min, 300)
    near(25._ft, 7.62)
    near(2._lb, 0.90718474)
    near(500._gram, 0.5)
    near(units.Units_Imperial.UnitSyntax(2.0)._lb, 0.90718474)
    assertEqualsDouble(1._km get "_ft", 3280.839895013123, 1e-6)
  }

  test("every unit method agrees with its dimension's unit table") {
    near(3._Gy, 3)
    near(3._J__kg, 3)
    near(3._Sv, 3)
    val dose: AbsorbedDose = 3._J__kg
    assertEquals(dose, 3._Gy)
  }

  test("unknown unit") {
    val e = intercept[IllegalArgumentException](1._m get "_furlong")
    assert(e.getMessage.contains("_furlong") && e.getMessage.contains("_ft"), e.getMessage)
  }

  test("conversion to multiple units") {
    def check(q: Quantity, expected: (String, Double)*)(implicit loc: munit.Location): Unit = {
      val names = expected.map(_._1)
      val res = q.get(names.last, names.head, names.drop(1).dropRight(1): _*)
      assertEquals(res.keys.toList, names.toList)
      for ((u, n) <- expected) assertEqualsDouble(res(u), n, 1e-6)
    }
    check(5.5._ft, "_ft" -> 5, "_in" -> 6)
    check(-5.5._ft, "_ft" -> -5, "_in" -> -6)
    check(0._ft, "_ft" -> 0, "_in" -> 0)
    check(3725._s, "_hour" -> 1, "_min" -> 2, "_s" -> 5)
    for (n <- 1 to 1000) check(n._ft, "_ft" -> n, "_in" -> 0)
    for (n <- List(1e6, 1e9, 123456789.0)) check(n._ft, "_ft" -> n, "_in" -> 0)
    val large = 600000000.6._ft.get("_ft", "_in")
    assertEquals(large("_ft"), 600000000.0)
    assertEqualsDouble(large("_in"), 7.2, 1e-4)
    check(1._Toe - 40._J, "_Toe" -> 0, "_J" -> (4.1868e10 - 40))
    check(1._Toe + 40._J, "_Toe" -> 1, "_J" -> 40)
    val inf = new Length(Double.PositiveInfinity)
    assertEquals(inf.get("_mi", "_ft", "_in"), Map("_mi" -> Double.PositiveInfinity, "_ft" -> 0.0, "_in" -> 0.0))
    assertEquals((-inf).get("_ft", "_in"), Map("_ft" -> Double.NegativeInfinity, "_in" -> 0.0))
    assert(new Length(Double.NaN).get("_ft", "_in").values.forall(_.isNaN))
    val steps = List.fill(60)(0.1._ft).reduce(_ + _).get("_ft", "_in")   // exactly 6 feet, apart from rounding errors
    assertEquals(steps("_ft"), 6.0)
  }

  test("same dimension operations") {
    near(14.0._m + 25._ft, 21.62)
    near(14.0._m - 4._m, 10)
    near(10._m__s * 5, 50)
    near(10._m__s / 4.0, 2.5)
    assertEquals(10._m / 4._m, 2.5)
    assert(1._km > 1._m && 1._m < 1._km && 1._m >= 1._m && 1._m <= 1._m)
  }

  test("approximate comparison") {
    assert(3._ft != 36._in)   // the reason why =~ exists
    assert(3._ft =~ 36._in)
    assert(0.1._m + 0.2._m =~ 0.3._m)
    assert(!(1._m =~ 1.00001._m))
    assert(!(1._m =~ -1._m))
    assert(0._m =~ 0._m && !(0._m =~ 1e-20._m))
    val inf = new Length(Double.PositiveInfinity)
    assert(inf =~ inf && !(inf =~ 1._m) && !(inf =~ -inf))
    assert(!(new Length(Double.NaN) =~ 1._m))
    assert(1._m.isCloseTo(1.01._m, 2._cm) && !1._m.isCloseTo(1.03._m, 2._cm))
    assert((3._ft - 36._in).isCloseTo(0._m, 1e-9._m))
    assert(compileErrors("1._m =~ 1._m").isEmpty)
    assert(compileErrors("1._m =~ 1._s").nonEmpty)
  }

  test("toString") {
    val default = java.util.Locale.getDefault
    try {
      java.util.Locale.setDefault(java.util.Locale.GERMANY)
      assertEquals(1.5._m.toString, "1.5 _m (Length)")
      assertEquals(1e-9._m.toString, "1.0E-9 _m (Length)")
    } finally java.util.Locale.setDefault(default)
  }

  test("operations between dimensions") {
    val speed: Speed = new Length(99) / new Time(12)
    near(speed, 8.25)
    val len: Length = 1._m + 10._m__s * 5._min + new Length(44)
    near(len, 3045)
    val dist: Length = 33._m__s2 * 1.5._s * 1.5._s
    near(dist, 74.25)
    val root: Length = 16._m2.sqrt
    near(root, 4)
    val speedRoot: Speed = 9._m2__s2.sqrt
    near(speedRoot, 3)
  }

  test("mechanics") {
    val work: Energy = 10._N * 3._m
    near(work, 30)
    val force: Force = work / 3._m
    near(force, 10)
    val push: Force = 2._kPa * 3._m2
    near(push, 6000)
    val pressure: Pressure = push / 3._m2
    near(pressure, 2000)
    val expansion: Energy = 2._kPa * 3._m3
    near(expansion, 6000)
    val wave: Speed = 2._m * 5._Hz
    near(wave, 10)
    val fall: Speed = (2.0 * (10._m__s2 * 5._m)).sqrt
    near(fall, 10)
  }

  test("electricity") {
    val charge: ElectricCharge = 2._A * 1._min
    near(charge, 120)
    val stored: ElectricCharge = 3._F * 4._V
    near(stored, 12)
    val current: ElectricCurrent = 0.5._S * 4._V
    near(current, 2)
    val energy: Energy = 2._C * 12._V
    near(energy, 24)
    val volt: Voltage = energy / 2._C
    near(volt, 12)
    val f1: MagneticFlux = 3._V * 2._s
    val f2: MagneticFlux = 3._T * 2._m2
    val f3: MagneticFlux = 3._H * 2._A
    near(f1, 6); near(f2, 6); near(f3, 6)
  }

  test("rotation, momentum and density") {
    val density: Density = 3._kg / 2._m3
    near(density, 1.5)
    near(1._gram__cm3, 1000)
    near(1._lb__ft3 * new Volume(0.3048 * 0.3048 * 0.3048), 0.45359237)
    val momentum: Momentum = 2._kg * 3._m__s
    near(momentum, 6)
    val impulse: Momentum = 2._N * 3._s
    near(impulse, 6)
    val angular: AngularVelocity = 180._degree / 2._s
    near(angular, math.Pi / 2)
    near(60._rpm, 2 * math.Pi)
    val torque: Torque = 100._W / 50._rad__s
    near(torque, 2)
    val work: Energy = 2._N_m__rad * 3._rad
    near(work, 6)
    near(1._lbf_ft, 0.45359237 * 9.80665 * 0.3048)
  }

  test("everyday units") {
    near(1._yd, 0.9144)
    near(100._cm, 1)
    near(16._oz, 0.45359237)
    near(1._mph, 1609.344 / 3600)
    near(1000._L, 1)
    near(1000._mL, 0.001)
    near(1._psi, 0.45359237 * 9.80665 / (0.0254 * 0.0254))
    near(units.Units_Imperial.UnitSyntax(1)._gallonUS, 231 * math.pow(0.0254, 3))
    near(units.Units_Imperial.UnitSyntax(1)._gallonUK, 0.00454609)
    near(units.Units_Imperial.UnitSyntax(1)._acre, 4840 * 0.9144 * 0.9144)
  }

  test("temperature") {
    near(20._degC, 293.15)
    near(32._degF, 273.15)
    near(212._degF, 373.15)
    near(-40._degF - -40._degC, 0)
    near(units.Units_SI.UnitSyntax(20)._degC, 293.15)
    assertEqualsDouble(300._K get "_degC", 26.85, 1e-9)
    assertEqualsDouble(100._degC get "_degF", 212, 1e-9)
    assertEqualsDouble((20._degC + 5._K) get "_degC", 25, 1e-9)
    intercept[IllegalArgumentException](300._K.get("_degC", "_K"))
  }

  test("negation, abs and ordering") {
    near(-(5._m), -5)
    near((-5)._m.abs, 5)
    val lengths = List(1._km, 2._m, 3._ft)
    assertEquals(lengths.max, 1._km)
    assertEquals(lengths.min, 3._ft)
    assertEquals(lengths.sorted, List(3._ft, 2._m, 1._km))
    assert(compileErrors("List(1._m, 1._s).max").nonEmpty)
    assertEquals(scala.collection.immutable.TreeSet(0.0._m, new Length(-0.0)).size, 1)
  }

  test("error messages for operations that are not allowed") {
    def check(errors: String, expected: String)(implicit loc: munit.Location): Unit =
      assert(errors.contains(expected), errors)
    check(compileErrors("1._m2 * 1._m2"), "Area * scalau.units.Units_SI_extra.Area is not an allowed operation")
    check(compileErrors("1._s / 1._m"), "Length is not an allowed operation")
    check(compileErrors("1._s.sqrt"), "Time has no square root")
    check(compileErrors("1._rad.sqrt"), "Angle has no square root")
    check(compileErrors("1.0 / 1._m"), "Length is not an allowed operation")
  }

  test("number on the left side") {
    val len: Length = 2.0 * 3._m
    near(len, 6)
    val len2: Length = 2 * 3._m
    near(len2, 6)
    val freq: Frequency = 1.0 / 2._s
    near(freq, 0.5)
    val time: Time = 1 / 4._Hz
    near(time, 0.25)
    val cond: Conductance = 1.0 / 5._ohm
    near(cond, 0.2)
  }

  test("equality") {
    val a: Any = 5._m
    val b: Any = 5._m
    assert(a == b)
    assertEquals(a.hashCode, b.hashCode)
    assertEquals(Set(a, b).size, 1)
    assert(5._m != 6._m)
    assert(a != 5._s)
    assert(a != 5.0)
    assertEquals[Any, Any](0.0._m, -0.0._m)
    assertEquals(0.0._m.hashCode, new Length(-0.0).hashCode)
    assert(5._m === 5._m)
    assert(5._m =!= 6._m)
  }

  test("dimension errors don't compile") {
    assert(compileErrors("1._m + 1._m").isEmpty)
    assert(compileErrors("1._m + 5.0").nonEmpty)
    assert(compileErrors("1._m < 5.0").nonEmpty)
    assert(compileErrors("val l: Length = 3.0").nonEmpty)
    assert(compileErrors("1._m + 1._s").nonEmpty)
    assert(compileErrors("1._m === 1._s").nonEmpty)
    assert(compileErrors("1._m2 * 1._m2").nonEmpty)
    assert(compileErrors("1._m._km").nonEmpty)
    assert(compileErrors("15._m * 42._min").nonEmpty)
  }

  test("custom operation") {
    implicit def mm(a: Length, b: Time): Length = new Length(a.x * b.x)
    near(15._m * 42._min, 37800)
  }
}
