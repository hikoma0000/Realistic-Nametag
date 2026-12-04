plugins {
    id("net.neoforged.moddev.legacyforge") version "2.0.147"
    id("neoforge-mutex")
}

version = property("mod_version") as String
group = property("mod_group_id") as String
base.archivesName = "RealisticNametag-forge-${sc.current.version}"

val requiredJava = when {
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    sc.current.parsed >= "1.18" -> JavaVersion.VERSION_17
    else -> JavaVersion.VERSION_1_8
}

val modId = property("mod_id") as String
val mcVersion = property("minecraft_version") as String
val forgeLoaderVersion = property("forge_version") as String
val runRoot = "../../run/${sc.current.project}"
val compatLibs = rootProject.file("libs/${sc.current.project}")
val modVersion = property("mod_version") as String
val resourceProps = mapOf(
    "minecraft_version_range" to (findProperty("minecraft_version_range") as String? ?: "[$mcVersion]"),
    "forge_version_range" to (findProperty("forge_version_range") as String? ?: "[${forgeLoaderVersion.substringBefore('.')},)"),
    "resource_pack_format" to property("resource_pack_format") as String,
    "mod_id" to modId,
    "mod_name" to property("mod_name") as String,
    "mod_license" to property("mod_license") as String,
    "mod_version" to modVersion,
    "mod_authors" to property("mod_authors") as String,
    "mod_description" to property("mod_description") as String,
)

repositories {
    flatDir { dirs(compatLibs) }
    exclusiveContent {
        forRepository { maven("https://www.cursemaven.com") { name = "CurseForge" } }
        filter { includeGroup("curse.maven") }
    }
}

legacyForge {
    enable {
        forgeVersion = "$mcVersion-$forgeLoaderVersion"
    }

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
            systemProperty("mixin.debug.export", "true")
        }
    }
}

dependencies {
    annotationProcessor("org.spongepowered:mixin:${property("mixin_version")}:processor")
    compileOnly(annotationProcessor("io.github.llamalad7:mixinextras-common:${property("mixinextras_version")}")!!)
    implementation(jarJar("io.github.llamalad7:mixinextras-forge:${property("mixinextras_version")}")!!)

    (findProperty("configured_dependency") as String?)?.let { modImplementation(it) }
    compatLibs.listFiles { file -> file.extension == "jar" }?.forEach { modRuntimeOnly(":${it.nameWithoutExtension}") }
}

mixin {
    add(sourceSets.main.get(), "$modId.refmap.json")
    config("$modId.mixins.json")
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
        filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta")) { expand(props) }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        val refmapLine = "  \"refmap\": \"$modId.refmap.json\","
        inputs.property("mixin_java", mixinJava)
        inputs.property("mixin_refmap", refmapLine)
        filesMatching("*.mixins.json") {
            expand("java" to mixinJava, "network_mixins" to "\"network.ServerLoginPacketListenerImplMixin\"")
            filter { line -> if (line.trimStart().startsWith("\"package\"")) "$line\n$refmapLine" else line }
        }

        exclude("fabric.mod.json", "META-INF/neoforge.mods.toml")
    }

    jar {
        val mixinConfig = "$modId.mixins.json"
        manifest.attributes("MixinConfigs" to mixinConfig)
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(named<Jar>("reobfJar").flatMap { it.archiveFile })
        into(rootProject.file("builds/$modVersion"))
    }
}
