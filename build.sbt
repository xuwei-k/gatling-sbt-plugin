enablePlugins(BuildInfoPlugin, SbtPlugin, GatlingOssPlugin)

ThisBuild / sonatypeCredentialHost := "s01.oss.sonatype.org"

name := "gatling-sbt"
scalaVersion := "3.8.1"
sbtPlugin := true
githubPath := "gatling/gatling-sbt-plugin"
sbtPluginPublishLegacyMavenStyle := false

addSbtPlugin("com.github.sbt" % "sbt2-compat" % "0.1.0")

libraryDependencies ++= Seq(
  "org.scalatest" %% "scalatest"                         % "3.2.19" % Test,
  "io.gatling"     % "gatling-enterprise-plugin-commons" % "1.24.0",
  "io.gatling"     % "gatling-shared-cli"                % "0.0.7"
)

scriptedLaunchOpts := {
  scriptedLaunchOpts.value ++
    Seq(
      "-Xmx512m",
      "-Dgatling.data.enableAnalytics=false",
      "-Dplugin.version=" + version.value
    )
}

scalacOptions --= Seq("-release", "11")

scriptedBufferLog := false

pluginCrossBuild / sbtVersion := "2.0.0-RC9"
gatlingDevelopers := Seq(
  GatlingDeveloper(
    "slandelle@gatling.io",
    "Stéphane Landelle",
    true
  ),
  GatlingDeveloper(
    "sbrevet@gatling.io",
    "Sébastien Brevet",
    true
  ),
  GatlingDeveloper(
    "tpetillot@gatling.io",
    "Thomas Petillot",
    true
  )
)

buildInfoKeys := Seq[BuildInfoKey](name, version)
buildInfoPackage := "io.gatling.sbt"
