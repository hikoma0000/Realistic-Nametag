pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/") { name = "FabricMC" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.9.8"
    id("dev.kikugie.loom-back-compat") version "0.4.2"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        fun match(project: String, vararg loaders: String, version: String = project) {
            for (loader in loaders) version("$project-$loader", version).buildscript("build.$loader.gradle.kts")
        }

        match("1.18.2", "forge", "fabric")
        match("1.19.2", "forge", "fabric")
        match("1.19.4", "forge", "fabric")
        match("1.20.1", "forge", "fabric")
        match("1.20.2", "fabric")
        match("1.20.4", "neoforge", "fabric")
        match("1.20.6", "neoforge", "fabric")
        match("1.21.1", "neoforge", "fabric")
        match("1.21.4", "neoforge", "fabric")
        match("1.21.5", "neoforge", "fabric")
        match("1.21.8", "neoforge", "fabric")
        match("1.21.10", "neoforge", "fabric")
        match("1.21.11", "neoforge", "fabric")
        match("26.1.2", "neoforge", "fabric")
        match("26.2", "neoforge", "fabric")
        match("26.3", "neoforge", "fabric")
        vcsVersion = "1.21.1-neoforge"
    }
}

rootProject.name = "realisticnametag"
