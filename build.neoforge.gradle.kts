plugins {
    id("net.neoforged.moddev") version "2.0.147"
    id("neoforge-mutex")
}

version = property("mod_version") as String
group = property("mod_group_id") as String
base.archivesName = "RealisticNametag-neoforge-${sc.current.version}"

val requiredJava = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    else -> JavaVersion.VERSION_17
}

val modId = property("mod_id") as String
val minecraftVersion = property("minecraft_version") as String
val neoVersion = property("neo_version") as String
val runRoot = "../../run/${sc.current.project}"
val compatLibs = rootProject.file("libs/${sc.current.project}")
val modVersion = property("mod_version") as String
val resourceProps = mapOf(
    "minecraft_version_range" to (findProperty("minecraft_version_range") as String? ?: "[$minecraftVersion]"),
    "neo_version_range" to "[${neoVersion.substringBeforeLast('.')},)",
    "resource_pack_format" to property("resource_pack_format") as String,
    "mod_id" to modId,
    "mod_name" to property("mod_name") as String,
    "mod_license" to property("mod_license") as String,
    "mod_version" to modVersion,
    "mod_authors" to property("mod_authors") as String,
    "mod_description" to property("mod_description") as String,
)

repositories {
    exclusiveContent {
        forRepository { maven("https://www.cursemaven.com") { name = "CurseForge" } }
        filter { includeGroup("curse.maven") }
    }
}

dependencies {
    implementation(property("configured_dependency") as String)
    runtimeOnly(fileTree(compatLibs) { include("*.jar") })
}

neoForge {
    version = neoVersion

    parchment {
        mappingsVersion = property("parchment_mappings_version") as String
        minecraftVersion = property("parchment_minecraft_version") as String
    }

    mods {
        register(modId) {
            sourceSet(sourceSets.main.get())
        }
    }

    runs {
        register("client") {
            client()
            gameDirectory = file("$runRoot/client")
        }

        register("client2") {
            client()
            gameDirectory = file("$runRoot/client2")
            programArguments.addAll("--username", "Dev2")
        }

        register("clientJoin") {
            client()
            gameDirectory = file("$runRoot/clientJoin")
            programArguments.addAll("--username", "Dev3", "--quickPlayMultiplayer", "localhost:25565")
        }

        register("server") {
            server()
            gameDirectory = file("$runRoot/server")
            programArgument("--nogui")
        }

        configureEach {
            systemProperty("forge.logging.markers", "REGISTRIES")
            logLevel = org.slf4j.event.Level.DEBUG
            systemProperty("mixin.debug.verbose", "true")
            systemProperty("mixin.debug.export", "true")
            systemProperty("mixin.dumpTargetOnFailure", "true")
        }
    }
}

java {
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava
    toolchain.languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
}

tasks {
    processResources {
        val props = resourceProps
        inputs.properties(props)
        filesMatching(listOf("META-INF/neoforge.mods.toml", "pack.mcmeta")) { expand(props) }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        inputs.property("mixin_java", mixinJava)
        filesMatching("*.mixins.json") { expand("java" to mixinJava) }

        exclude("fabric.mod.json", "META-INF/mods.toml")
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(jar.flatMap { it.archiveFile })
        into(rootProject.file("builds/$modVersion"))
    }
}
