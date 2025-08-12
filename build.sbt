ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.6.4"

lazy val root = (project in file("."))
  .settings(
    name := "storch-faiss"
  )
// https://mvnrepository.com/artifact/com.google.guava/guava
libraryDependencies += "com.google.guava" % "guava" % "33.4.8-jre"
// https://mvnrepository.com/artifact/org.apache.commons/commons-lang3
libraryDependencies += "org.apache.commons" % "commons-lang3" % "3.18.0"
// https://mvnrepository.com/artifact/org.apache.thrift/libthrift
libraryDependencies += "org.apache.thrift" % "libthrift" % "0.22.0"
