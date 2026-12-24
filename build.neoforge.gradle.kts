plugins {
    id("net.neoforged.moddev") version "2.0.147"
    id("neoforge-mutex")
}

version = "${property("mod.version")}+${sc.current.version}"
val targetName = project.name
base.archivesName = "${property("mod.id") as String}-neoforge"

val requiredJava = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    sc.current.parsed >= "1.20.5" -> JavaVersion.VERSION_21
    sc.current.parsed >= "1.18" -> JavaVersion.VERSION_17
    sc.current.parsed >= "1.17" -> JavaVersion.VERSION_16
    else -> JavaVersion.VERSION_1_8
}

repositories {
    exclusiveContent {
        forRepository { mavenCentral() }
        filter {
            includeGroupByRegex("org[.]junit.*")
            includeGroup("org.opentest4j")
            includeGroup("com.google.code.gson")
            includeGroup("com.google.errorprone")
            includeGroup("org.apiguardian")
        }
    }

    /**
     * Restricts dependency search of the given [groups] to the [maven URL][url],
     * improving the setup speed.
     */
    fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
        forRepository { maven(url) { name = alias } }
        filter { groups.forEach(::includeGroup) }
    }
    strictMaven("https://www.cursemaven.com", "CurseForge", "curse.maven")
    strictMaven("https://api.modrinth.com/maven", "Modrinth", "maven.modrinth")
}

val terrain = when {
    sc.current.parsed >= "26.4" -> "26.4.1"
    sc.current.parsed >= "26.3" -> "26.3"
    sc.current.parsed >= "26.1" -> "classic"
    else -> "1.21.1"
}
sourceSets.main.get().resources.srcDir(rootProject.file("src/terrain/$terrain"))
sourceSets.main.get().resources.srcDir(rootProject.file("src/terrain/neoforge"))
sourceSets.main.get().resources.srcDir(rootProject.file("src/terrain/decor"))

dependencies {


}

neoForge {
    version = property("deps.neo_loader") as String

    mods {
        register("esw_fabric") {
            sourceSet(sourceSets.main.get())
        }
    }

    runs {
        register("client") {
            gameDirectory = file("../../run/${targetName}")
            client()
        }

        register("server") {
            gameDirectory = file("../../run/${targetName}")
            server()
            programArguments.add("--nogui")
        }
    }
}

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava

    toolchain {
        languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
    }
}

tasks {
    test { useJUnitPlatform() }
    processResources {
        if (sc.current.parsed >= "26.3") convertIslandFeatures()

        fun MutableMap<String, String>.register(key: String, value: String) {
            inputs.property(key, value)
            set(key, value)
        }

        val props = buildMap {
            register("id", sc.properties["mod.id"])
            register("name", sc.properties["mod.name"])
            register("version", sc.properties["mod.version"])
            register("minecraft", sc.properties["mod.mc_compat"])
        }

        filesMatching("META-INF/neoforge.mods.toml") { expand(props) }

        val stripRefmap = true
        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        filesMatching("*.mixins.json") {
            expand("java" to mixinJava)
            if (stripRefmap) filter { line -> if (line.contains("\"refmap\"")) "" else line }
        }

        exclude("fabric.mod.json", "*.ct", "*.classtweaker")
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
    }

    // Includes the license file in the built mod
    withType<Jar> {
        includeEmptyDirs = false
        val name = project.property("mod.id")
        inputs.property("mod_id", name)
        from("../../LICENSE") { rename { "$it-$name" } }
    }

    register<Copy>("buildAndCollect") {
        dependsOn("build")
        group = "build"
        description = "Builds mod jars and copies results to `build/libs/{mod version}/`"

        inputs.property("version", project.property("mod.version"))
        from(jar.flatMap { it.archiveFile }, named<Jar>("sourcesJar").flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
    }
}

// Bundle the matching release without putting client classes on the server classpath.
tasks.processResources {
    from(rootProject.file("libs/yo_telemetry/${project.name}"))
    from(rootProject.file("libs/yo_telemetry/metadata"))
}
