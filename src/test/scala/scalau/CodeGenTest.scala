package scalau

import scalau.generator.{CodeGen, DimRepr, Files}

class CodeGenTest extends munit.FunSuite {

  for (set <- List("SI", "SI_extra", "Imperial"))
    test("Units_" + set + ".scala is up to date with its config") {
      assertEquals(
        Files.readFromFile("src/main/scala/scalau/units/Units_" + set + ".scala"),
        CodeGen.render(set, "src/main/config/UnitsDef_" + set + ".txt"))
    }

  for (set <- List("SI", "SI_extra", "Imperial"))
    test("operations in " + set + " are dimensionally correct") {
      val (dimDef, opsDef) = CodeGen.readDefs("src/main/config/UnitsDef_" + set + ".txt")
      val units = CodeGen.readDimensions(dimDef).map(d => d.name -> d.baseUnitsMap).toMap
      val counts = Set("Cycles", "Decays")   // counts have their own base unit, on purpose
      def times(a: Map[String, Int], b: Map[String, Int]) =
        (a.keySet ++ b.keySet).map(u => u -> (a.getOrElse(u, 0) + b.getOrElse(u, 0))).toMap.filter(_._2 != 0)
      for ((a, b, c) <- CodeGen.readOperations(opsDef) if !counts(a))
        assertEquals(times(units(b), units(c)), units(a), a + "=" + b + "*" + c)
      for ((a, b) <- CodeGen.readReciprocals(opsDef))
        assertEquals(times(units(a), units(b)), Map.empty[String, Int], a + "=1/" + b)
    }

  test("units have the same size in every set") {
    val all = for {
      set <- List("SI", "SI_extra", "Imperial")
      dim <- CodeGen.readDimensions(CodeGen.readDefs("src/main/config/UnitsDef_" + set + ".txt")._1)
      (unit, factor) <- dim.allUnits
    } yield unit -> (dim.name, factor, dim.offsets.get(unit))
    for ((unit, defs) <- all.groupBy(_._1)) assertEquals(defs.toSet.size, 1, unit + ": " + defs)
  }

  test("factors with an exponent and offsets") {
    val dim = DimRepr.parse("A; _a; _a; _b=1e+3; _c=2.5+1e+2")
    assertEquals(dim.allUnits, Map("_a" -> 1.0, "_b" -> 1000.0, "_c" -> 2.5))
    assertEquals(dim.offsets, Map("_c" -> 100.0))
  }

  test("base units") {
    assertEquals(BaseUnits.parse("_kg_m2__s3__A"), Map("kg" -> 1, "m" -> 2, "s" -> -3, "A" -> -1))
    for (bad <- List("m", "___m", "_m_", "_2")) intercept[IllegalArgumentException](BaseUnits.parse(bad))
  }

  test("a unit defined by two dimensions is rejected") {
    val dims = List("A; _m; _m; _x=2", "B; _s; _s; _x=3").map(DimRepr.parse)
    intercept[IllegalArgumentException](CodeGen.genDimImplCode(dims))
  }

  test("mistakes in dimensions are reported") {
    def check(line: String, expected: String)(implicit loc: munit.Location): Unit = {
      val e = intercept[IllegalArgumentException](DimRepr.parse(line))
      assert(e.getMessage.contains(expected), e.getMessage)
    }
    check("Mass; _kg; _kg; lb=0.45", "must start with an underscore")
    check("Mass; _kg", "needs a name, base units and a main unit")
    check("mass; _kg; _kg", "must start with a capital")
    check("Double; _kg; _kg", "can't be used")
    check("Area; _m2; _m2=5", "main unit can't have a factor")
    check("Area; _m2; _m2; _ha=10; _ha=20", "Units listed twice: _ha")
    check("Area; _m2; _m2; _ha=", "Expected _unit=factor")
    check("Area; _m2; _m2; _ha=ten", "Expected _unit=factor")
    check("Area; _m2; _m2; _ha=1+2+3", "Expected _unit=factor")
    check("Area; _m2; _m2; _ha=0", "greater than 0")
    check("Area; _m_m; _m2", "occurs twice")
  }

  test("mistakes in operations are reported, and nothing is written") {
    val dims = "##Dimensions##\nA; _a; _a\nB; _b; _b\nC; _c; _c\nD; _d; _d\n"
    def check(ops: String, expected: String, dims: String = dims)(implicit loc: munit.Location): Unit = {
      val config = java.nio.file.Files.createTempFile("UnitsDef", ".txt")
      val output = java.nio.file.Files.createTempFile("Units", ".scala")
      try {
        Files.writeToFile(config.toString, dims + ops)
        Files.writeToFile(output.toString, "old")
        val e = intercept[IllegalArgumentException](CodeGen.generate("X", config.toString, output.toString))
        assert(e.getMessage.contains(expected), e.getMessage)
        assertEquals(Files.readFromFile(output.toString), "old")
      } finally {
        java.nio.file.Files.delete(config)
        java.nio.file.Files.delete(output)
      }
    }
    check("##Operations##\nA=Bb*C", "Unknown dimension Bb in operation A=Bb*C")
    check("##Operations##\nA=1/X", "Unknown dimension X in operation A=1/X")
    for (bad <- List("Foo", "A=B", "A=B*", "A=B*C*D", "A=2/B", "A=B/C"))
      check("##Operations##\n" + bad, "Expected A=B*C or A=1/B: " + bad)
    check("##Operations##\nA=B*C\nD=C*B", "is defined by several operations: A=B*C, D=C*B")
    check("##Operations##\nA=B*C\nA=B*D", "A / B is defined by several operations")
    check("##Operations##\nA=B*B\nA=C*C", "square root of A is defined by several operations")
    check("##Operations##\nA=1/B\nC=1/B", "1 / B is defined by several operations")
    check("", "Section ##Operations## is missing")
    check("##Operations##\n", "Dimensions defined twice: A", dims + "A; _x; _x\n")
  }
}
