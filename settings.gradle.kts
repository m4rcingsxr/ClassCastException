pluginManagement {
  val quarkusPluginVersion: String by settings
  val quarkusPluginId: String by settings
  repositories {
    mavenCentral()
    gradlePluginPortal()
    mavenLocal()
  }
  plugins {
    id(quarkusPluginId) version quarkusPluginVersion
  }
}
rootProject.name = "devservices"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include(":common")
include("application")
