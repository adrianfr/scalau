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

  test("a unit without underscore is rejected") {
    intercept[IllegalArgumentException](DimRepr.parse("Mass; _kg; _kg; lb=0.45"))
  }
}
