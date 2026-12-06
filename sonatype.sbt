// sonatype stuff...

publishTo := {
  val centralSnapshots =
    "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value) Some("central-snapshots" at centralSnapshots)
  else localStaging.value
}

pomIncludeRepository := { _ => false }

licenses := Seq("APL2" -> url("https://opensource.org/licenses/Apache-2.0"))

homepage := Some(
  url("https://github.com/darrenjw/scala-glm/blob/master/README.md")
)

scmInfo := Some(
  ScmInfo(
    url("https://github.com/darrenjw/scala-glm"),
    "scm:git@github.com:darrenjw/scala-glm.git"
  )
)

developers := List(
  Developer(
    id = "darrenjw",
    name = "Darren J Wilkinson",
    email = "darrenjwilkinson@btinternet.com",
    url = url("https://github.com/darrenjw")
  )
)

publishMavenStyle := true

Test / publishArtifact := false

// eof
