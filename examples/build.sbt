name := "scala-glm-examples"

version := "0.2"

scalacOptions ++= Seq(
  "-unchecked",
  "-deprecation",
  "-feature"
)

libraryDependencies ++= Seq(
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "com.github.darrenjw" %% "scala-glm" % "1.0-SNAPSHOT",
  ("org.ddahl" %% "rscala" % "3.2.19").cross(CrossVersion.for3Use2_13)
)

scalaVersion := "3.9.0"
