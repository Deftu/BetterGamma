package dev.deftu.bettergamma.config

import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import dev.deftu.bettergamma.BetterGamma
import org.polyfrost.oneconfig.api.config.v1.ConfigManager
import java.nio.file.Files
import java.nio.file.Path

/**
 * 1.8.9 keeps its own config, since it wants different defaults, while every modern version shares one.
 * Launchers that use one game folder for every version would otherwise carry settings between them.
 */
object ConfigFile {
    private const val SHARED = "bettergamma.json"

    //? if <1.9 {
    /*const val NAME = "bettergamma-1.8.9.json"
    *///?} else {
    const val NAME = SHARED
    //?}

    /** OneConfig keeps configs in the active profile's folder, which is only `config` when no profile is open */
    val folder: Path
        get() = ConfigManager.active().folder

    val path: Path
        get() = folder.resolve(NAME)

    private val gson = GsonBuilder().setPrettyPrinting().create()

    private fun read(file: Path): JsonObject? =
        gson.fromJson(Files.readAllLines(file).joinToString("\n"), JsonObject::class.java)

    /** Starts 1.8.9 from the shared config when it has none of its own, so existing settings carry over once */
    fun seed() {
        if (NAME == SHARED || Files.exists(path)) return
        val shared = folder.resolve(SHARED)
        if (!Files.isRegularFile(shared)) return

        runCatching {
            val json = read(shared) ?: return
            json.remove("enabled")
            json.remove("fullbright")
            Files.write(path, gson.toJson(json).toByteArray())
        }.onFailure { BetterGamma.LOGGER.error("Couldn't copy the shared {} config", BetterGamma.NAME, it) }
    }

    /**
     * Fullbright used to be its own switch under the mod toggle. It was only ever on when both were,
     * so that's folded into the toggle before OneConfig reads the file and drops the old key.
     */
    fun foldFullbrightSwitch() {
        if (!Files.isRegularFile(path)) return
        runCatching {
            val json = read(path) ?: return
            val fullbright = json.get("fullbright")?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isBoolean }?.asBoolean ?: return
            val enabled = json.get("enabled")?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isBoolean }?.asBoolean ?: true
            json.remove("fullbright")
            json.addProperty("enabled", enabled && fullbright)
            Files.write(path, gson.toJson(json).toByteArray())
        }.onFailure { BetterGamma.LOGGER.error("Couldn't update the {} config", BetterGamma.NAME, it) }
    }
}
