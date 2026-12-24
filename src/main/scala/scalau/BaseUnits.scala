package scalau

object BaseUnits {
  private val Unit = "(_+)(\\p{L}+)(\\d*)".r

  /**
   * Parses base units into a Map of exponents. For example: "_kg_m2__s2"  ==>  Map("kg"->1, "m"->2, "s"->(-2))
   */
  def parse(baseUnits: String): Map[String, Int] = {
    val units = Unit.findAllMatchIn(baseUnits).toList
    require(units.map(_.matched).mkString == baseUnits, "Can't parse base units: " + baseUnits)
    val names = units.map(_.group(2))
    require(names.distinct == names, "The same base unit occurs twice in " + baseUnits)
    units.map { m =>
      val underscores = m.group(1).length
      require(underscores <= 2, "Too many underscores before " + m.group(2) + " in " + baseUnits)
      val exponent = if (m.group(3).isEmpty) 1 else m.group(3).toInt
      m.group(2) -> (if (underscores == 1) exponent else -exponent)
    }.toMap
  }
}
