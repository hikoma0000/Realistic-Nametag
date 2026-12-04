plugins {
    id("dev.kikugie.loom-back-compat")
}

version = property("mod_version") as String
base.archivesName = "RealisticNametag-fabric-${sc.current.version}"

val requiredJava = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    else -> JavaVersion.VERSION_17
}

val runRoot = "../../run/${sc.current.project}"
val compatLibs = rootProject.file("libs/${sc.current.project}")
val modVersion = property("mod_version") as String
val minecraftVersion = property("minecraft_version") as String
val fabricLoaderVersion = property("fabric_loader_version") as String
val resourceProps = mapOf(
    "id" to property("mod_id") as String,
    "name" to property("mod_name") as String,
    "version" to modVersion,
    "authors" to property("mod_authors") as String,
    "description" to property("mod_description") as String,
    "license" to property("mod_license") as String,
    "minecraft" to (findProperty("minecraft_version_range") as String? ?: minecraftVersion),
    "loader" to fabricLoaderVersion.substringBeforeLast('.'),
    "fabric_api_id" to if (sc.current.parsed <= "1.19.4") "fabric" else "fabric-api",
)

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    loomx.applyMojangMappings()

    modImplementation("net.fabricmc:fabric-loader:$fabricLoaderVersion")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("fabric_api_version")}")
    modRuntimeOnly(fileTree(compatLibs) { include("*.jar") })
}

loom {
    fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")

    runConfigs.all {
        preferGradleTask = true
        jvmArguments.add("-Dmixin.debug.export=true")
    }

    runs {
        named("client") { runDirectory = file("$runRoot/client") }
        named("server") {
            runDirectory = file("$runRoot/server")
            programArguments.add("--nogui")
        }
        register("client2") {
            client()
            runDirectory = file("$runRoot/client2")
            programArguments.addAll("--username", "Dev2")
        }
        register("clientJoin") {
            client()
            runDirectory = file("$runRoot/clientJoin")
            programArguments.addAll("--username", "Dev3", "--quickPlayMultiplayer", "localhost:25565")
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
        filesMatching("fabric.mod.json") { expand(props) }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        val networkMixins = if (sc.current.parsed >= "1.20.5") "\"network.ServerConfigurationPacketListenerImplAccessor\"" else ""
        inputs.property("mixin_java", mixinJava)
        inputs.property("network_mixins", networkMixins)
        filesMatching("*.mixins.json") { expand("java" to mixinJava, "network_mixins" to networkMixins) }

        exclude("META-INF/neoforge.mods.toml", "META-INF/mods.toml", "pack.mcmeta")
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(loomx.modJar.flatMap { it.archiveFile })
        into(rootProject.file("builds/$modVersion"))
    }
}
