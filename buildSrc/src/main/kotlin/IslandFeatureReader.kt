import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import org.gradle.language.jvm.tasks.ProcessResources
import java.io.FilterReader
import java.io.Reader
import java.io.StringReader

// Minecraft 26.3 flattened configured features and changed the block state and placement codecs.
// Convert nested inline features too, keeping the classic data as the single source of truth.
class IslandFeatureReader(input: Reader) : FilterReader(StringReader(
    JsonOutput.toJson(modernFeature(JsonSlurper().parse(input)))
))

private fun modernFeature(value: Any?): Any? {
    if (value is List<*>) return value.map(::modernFeature)
    if (value !is Map<*, *>) return value
    val fields = value.entries.associate { it.key.toString() to modernFeature(it.value) }.toMutableMap()
    if ("Name" in fields) {
        fields["id"] = fields.remove("Name")
        if ("Properties" in fields) fields["properties"] = fields.remove("Properties")
    }
    val config = fields.remove("config")
    if (config is Map<*, *>) config.forEach { (key, item) -> fields[key.toString()] = item }
    when (val type = fields["type"]) {
        "minecraft:simple_state_provider" -> return fields.getValue("state")
        "minecraft:weighted_state_provider", "minecraft:randomized_int_state_provider",
        "minecraft:rule_based_state_provider" -> fields["type"] = type.toString().removeSuffix("_state_provider")
        "minecraft:random_offset" -> {
            fields["type"] = "minecraft:offset"
            val horizontal = fields.remove("xz_spread") ?: 0
            fields["x"] = horizontal
            fields["z"] = horizontal
            fields["y"] = fields.remove("y_spread") ?: 0
        }
    }
    return fields
}

fun ProcessResources.convertIslandFeatures() {
    inputs.file(project.rootProject.file("buildSrc/src/main/kotlin/IslandFeatureReader.kt"))
    filesMatching(listOf("data/exosphere/worldgen/configured_feature/**", "data/exosphere/worldgen/placed_feature/**")) {
        path = path.replace("/configured_feature/", "/feature/")
        filter(IslandFeatureReader::class.java)
    }
}
