package scalau.generator

object CodeGen { 
  
  val s00 = (setName: String) => "/*\n * DO NOT MODIFY THIS FILE. It is code-generated from config/UnitsDef_" + setName + ".txt\n */\n"
  val s01 = "package scalau.units\n\n"  // top of the file
  val s02 = "import scalau._\n\n"

	val s03 = (setName: String) => "object Units_" + setName + " {\n\n"
	
	// template for the unit methods on numbers. Plain numbers must never convert to a dimension themselves,
	// otherwise things like  length + 5.0  would compile
	//	implicit class UnitSyntax(x: Double) extends DimDouble(x) {
	//		def _m: Length = new Length(x * 1.0)
	//		def _min: Time = new Time(x * 60.0)
	//	}
	val s11 = "\t// unit methods on numbers, e.g. 5.0._m\n\n\timplicit class UnitSyntax(x: Double) extends DimDouble(x) {\n"
	val s15 = (dim:String, altUnit: String, altFactor: Double, offset: Option[Double]) => 
	  "\t\tdef " + altUnit + ": " + dim + " = new " + dim + "(x * " + altFactor + offset.fold("")(" + " + _) + ")\n"
	val s19 = "\t}\n\n"
	
	// template for the classes defining a dimension. Everything that is the same for all quantities
	// of a dimension is in the companion object, to keep creating quantities cheap
	//	class Time(x:Double) extends Quantity(x) with Addable with Multipliable[Time] with Comparable {
	//		type Impl = Time
	//		def build(x:Double) = new Time(x)
	//		def baseUnits = "_s"
	//		def mainUnit = "_s"
	//		def allUnits = Time.allUnits
	//	}
	//	object Time {
	//		val allUnits = Map[String, Double]("_s" -> 1.0, "_min" -> 60.0)
	//		implicit val ordering: Ordering[Time] = Quantity.orderingOf[Time]
	//	}
	def dimClass(dim: DimRepr): String = {
	  val hasOffsets = dim.offsets.nonEmpty
	  s"""	class ${dim.name}(x:Double) extends Quantity(x) with Addable with Multipliable[${dim.name}] with Comparable {
	     |		type Impl = ${dim.name}
	     |		def build(x:Double) = new ${dim.name}(x)
	     |		def baseUnits = "${dim.baseUnits}"
	     |		def mainUnit = "${dim.mainUnit}"
	     |		def allUnits = ${dim.name}.allUnits
	     |${if (hasOffsets) s"\t\toverride def offsets = ${dim.name}.offsets\n" else ""}	}
	     |	object ${dim.name} {
	     |		val allUnits = ${mapCode(dim.allUnits)}
	     |${if (hasOffsets) s"\t\tval offsets = ${mapCode(dim.offsets)}\n" else ""}		implicit val ordering: Ordering[${dim.name}] = Quantity.orderingOf[${dim.name}]
	     |	}
	     |
	     |""".stripMargin
	}

	private def mapCode(m: Map[String, Double]) =
	  m.map { case (unit, num) => "\"" + unit + "\" -> " + num }.mkString("Map[String, Double](", ", ", ")")

	// templates for Operations: generate the 4 implicits for equation  A=B*C
	val s41 = "\t// Implicits for Dimensional Operations\n\n"   
  val s42 = (dimA: String, dimB: String, dimC: String) =>   //	implicit def Speed_x_Time(a:Speed, b:Time) = new Length(a.x * b.x) 
	  "\timplicit def " + dimB + "_x_" + dimC + "(a:" + dimB + ", b:" + dimC + "): " + dimA + " = new " + dimA + "(a.x * b.x)\n"
	val s43 = (dimA: String, dimB: String, dimC: String) =>   //	implicit def Length_d_Time(a:Length, b:Time, op:Null) = new Speed(a.x / b.x)"""
	  "\timplicit def " + dimA + "_d_" + dimB + "(a:" + dimA + ", b:" + dimB + ", op:Null): " + dimC + " = new " + dimC + "(a.x / b.x)\n"
	val s44 = (dim: String, root: String) => "\timplicit def sqroot(a: " + dim + ", op:SquareRoot.type): " + root + " = new " + root + "(scala.math.sqrt(a.x))\n"
	// for reciprocals, A=1/B
	val s45 = (dimA: String, dimB: String) =>   //	implicit def Double_d_Time(a:Double, b:Time, op:Null) = new Frequency(a / b.x)
	  "\timplicit def Double_d_" + dimB + "(a:Double, b:" + dimB + ", op:Null): " + dimA + " = new " + dimA + "(a / b.x)\n"

	// Close top level object
	val s99 = "}\n\n"
	

	 /**
	 * Main generator function
	 */
	def generate(setName: String, defFileName: String, scalaFileName: String): String = {
	  val code = render(setName, defFileName)
	  Files.writeToFile(scalaFileName, code)
	  code
	}

	/**
	 * @return the generated code, without writing it to a file
	 */
	def render(setName: String, defFileName: String): String = {
	  val (dimDef, opsDef) = readDefs(defFileName)
	  val dimList: List[DimRepr] = readDimensions(dimDef)
	  val dimClassesCode = genDimClasses(dimList)
	  val dimImplCode = genDimImplCode(dimList)
	  val opsList: List[(String, String, String)] = readOperations(opsDef)
	  val opsCode = genOperationsCode(opsList)
	  val reciprocalsCode = genReciprocalsCode(readReciprocals(opsDef))
	  s00(setName) + s01 + s02 + s03(setName) + dimClassesCode + dimImplCode + opsCode + reciprocalsCode + s99
	}
	
	/**
	 * @return the Dimensions and Operations sections as two separate strings
	 */
	def readDefs(fileName: String) = {
		val strData = Files.readFromFile(fileName)
		val elemData = strData.split("##")
		val dimDef = elemData.dropWhile(_!="Dimensions").tail.head
		val opsDef = elemData.dropWhile(_!="Operations").tail.head
		(dimDef, opsDef)
	}
	
	/**
	 * @return a list of DimRepr objects, parsed from Dimension description file
	 */
	def readDimensions(dimDefs: String): List[DimRepr] = {
	  val dimLines = getLines(dimDefs)
	  for {
	    line <- dimLines; 
	  	dim = DimRepr.parse(line)
	  }  yield dim
	}

	/**
	 * @return a list of Triples (A, B, C) where A=B*C - as dimensions
	 */
	def readOperations(opsDef: String): List[(String, String, String)] = {
 		val mkOpsTriple = (op:String) => {
		  val split1 = op.split('=')
		  val split2 = split1(1).split('*')
		  (split1(0).trim, split2(0).trim, split2(1).trim)
		}
 		getLines(opsDef) filter (_.contains('*')) map (mkOpsTriple)
	}

	/**
	 * @return a list of pairs (A, B) where A=1/B - as dimensions
	 */
	def readReciprocals(opsDef: String): List[(String, String)] =
	  getLines(opsDef) filterNot (_.contains('*')) map { op =>
	    val split1 = op.split('=')
	    val split2 = split1(1).split('/')
	    require(split2.size == 2 && split2(0).trim == "1", "expected A=B*C or A=1/B: " + op)
	    (split1(0).trim, split2(1).trim)
	  }

	/**
	 * @return the Dimension classes code	
	 */
	def genDimClasses(dimList: List[DimRepr]) = dimList.map(dimClass).mkString

	/**
	 * @return the implicit class with the unit methods on numbers
	 */
	def genDimImplCode(dimList: List[DimRepr]) = {
	  val implCode = new StringBuilder ++= s11
	  val units = for (dim <- dimList; (unit, factor) <- dim.allUnits.toList) yield (unit, dim, factor)
	  for ((unit, defs) <- units.groupBy(_._1))
	    require(defs.size == 1, "unit " + unit + " is defined by several dimensions: " + defs.map(_._2.name).mkString(", "))
	  for ((unit, dim, factor) <- units) implCode ++= s15(dim.name, unit, factor, dim.offsets.get(unit))
	  implCode ++= s19
	  implCode.toString
	}

	/**
	 * @return the operations implicits code
	 */
	def genOperationsCode(opsList: List[(String, String, String)]) = {
 		val opsCode = new StringBuilder ++= s41
	  for (op <- opsList) {
	    val square = op._2 == op._3    // true if this is a squaring operation
	    if (!square) opsCode ++= s42(op._1, op._2, op._3)
	    opsCode ++= s42(op._1, op._3, op._2)
	    if (!square) opsCode ++= s43(op._1, op._2, op._3)
	    opsCode ++= s43(op._1, op._3, op._2) 
	    if (square) opsCode ++= s44(op._1, op._2)
	    opsCode ++= "\n"
		}

		opsCode.toString
	}
	
	/**
	 * @return the implicits for dividing a number by a dimension
	 */
	def genReciprocalsCode(reciprocals: List[(String, String)]) =
	  reciprocals.map { case (a, b) => s45(a, b) + s45(b, a) + "\n" }.mkString

	def getLines(in:String): List[String] = {
	  val lines = in.linesIterator.toList
	  for { line <- lines
	  			s = line.split("//", 2).head.trim
	  			if (!s.isEmpty)
	  } yield s 
	}

	def main(args: Array[String]): Unit = {
	  val setName = if (args.size > 0) args(0) else "SI"   // generate the "SI" set by default
	  val defFile = """src/main/config/UnitsDef_""" + setName + ".txt"
	  val scalaFile = """src/main/scala/scalau/units/Units_""" + setName + ".scala"
	  generate(setName, defFile, scalaFile)
	}

}

