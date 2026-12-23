package scalau.generator

/**
 * File read/write utilities
 */
object Files {
	def using[A <: {def close(): Unit}, B](param: A)(f: A => B): B =
		try { f(param) } finally { param.close() }

	/**
	 * Writes the String text to file: fileName
	 */
	def writeToFile(fileName:String, text:String) =
	  using (new java.io.FileWriter(fileName)) {
	    fileWriter => fileWriter.write(text)
	  }

	/**
	 * @return A String containing the contents of the file <fileName> 
	 */
	def readFromFile(fileName:String): String =  using (scala.io.Source.fromFile(fileName))(_.mkString)

}
