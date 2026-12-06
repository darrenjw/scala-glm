// sbt build file for scala-glm

name := "scala-glm"
organization := "com.github.darrenjw"
version := "1.0-SNAPSHOT"

scalacOptions ++= Seq(
  "-unchecked",
  "-deprecation",
  "-feature"
)

libraryDependencies ++= Seq(
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "org.scalactic" %% "scalactic" % "3.2.20" % "test",
  "org.scalatestplus" %% "scalacheck-1-20" % "3.2.20.0" % "test",
  "org.scalanlp" %% "breeze" % "2.1.0",
  "org.scalanlp" %% "breeze-viz" % "2.1.0",
  // "org.scalanlp" %% "breeze-natives" % "2.1.0",
  // "dev.ludovic.netlib" % "blas" % "3.0.3" withSources(),
  ("org.ddahl" %% "rscala" % "3.2.19" % "test").cross(CrossVersion.for3Use2_13)
)

mdocIn := file("mdoc/")

mdocOut := file("docs/")

enablePlugins(MdocPlugin)

scalaVersion := "3.9.0"

crossScalaVersions := Seq("2.12.21", "2.13.18", "3.9.0")

ThisBuild / versionScheme := Some("strict")

fork := true

// eof
