organization := "Scalau"

name := "Scalau"

version := "0.3-SNAPSHOT"

scalaVersion := "2.13.18"

licenses := Seq(License.MIT)

scalacOptions ++= Seq("-deprecation", "-feature", "-language:_")

libraryDependencies += "org.scalameta" %% "munit" % "1.3.7" % Test

// sbt reuses the results of tests if nothing changed. The tests also read these files, so changes in them count too
Test / extraTestDigests ++= Def.uncached {
  val main = baseDirectory.value / "src" / "main"
  val files = (main / "config" ** "*.txt").get() ++ (main / "scala" / "scalau" / "units" ** "*.scala").get()
  files.sorted.map(file => sbt.util.Digest.sha256Hash(file.toPath))
}
