package dev.deftu.bettergamma.config

import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import dev.deftu.bettergamma.BetterGamma
import net.fabricmc.loader.api.FabricLoader
import org.polyfrost.oneconfig.api.notifications.v1.NotificationAction
import java.nio.file.Files
import java.nio.file.Path
import kotlin.math.abs
import kotlin.math.roundToInt
//? if >=1.9 {
import com.mojang.blaze3d.platform.InputConstants
//?}

/** Brings settings over from other fullbright mods. Their own config files are only ever read. */
object ConfigImport {
    enum class Source(val label: String, val modId: String, private val fileName: String, private val usesOneConfig: Boolean) {
        POLYFULLBRIGHT("PolyFullBright", "fullbright", "fullbright.json", true),
        GAMMA_UTILS("Gamma Utils", "gammautils", "gammautils.json", false);

        // A OneConfig mod's settings follow the active profile, but may still be in config from before it was opened
        val file: Path
            get() {
                val root = configDir.resolve(fileName)
                if (!usesOneConfig) return root
                return ConfigFile.folder.resolve(fileName).takeIf(Files::isRegularFile) ?: root
            }

        val isAvailable: Boolean
            get() = Files.isRegularFile(file)

        val isInstalled: Boolean
            get() = FabricLoader.getInstance().isModLoaded(modId)

        val commandName: String
            get() = name.lowercase().replace("_", "")
    }

    private val configDir: Path
        get() = FabricLoader.getInstance().configDir

    /** Has to be checked before the config is loaded, since loading creates the file */
    fun isFirstLaunch(): Boolean = !Files.exists(ConfigFile.path)

    /** Imports from the only other fullbright mod with settings, for players who haven't used BetterGamma before */
    fun importOnFirstLaunch() {
        val sources = Source.entries.filter { it.isAvailable }
        when (sources.size) {
            0 -> return
            1 -> {
                val source = sources.single()
                if (import(source)) {
                    BetterGamma.notifyLater("Settings imported", "Your fullbright settings from ${source.label} were brought over.")
                }
            }

            else -> BetterGamma.notifyLater(
                "Settings found",
                "${sources.joinToString(" and ") { it.label }} both left fullbright settings behind. Which should ${BetterGamma.NAME} import? You can also import later from the ${BetterGamma.NAME} config.",
                actions = sources.map { source -> NotificationAction(source.label) { BetterGamma.importFrom(source) } },
            )
        }
    }

    /** Applies [source]'s settings and saves, returning whether anything could be read */
    fun import(source: Source): Boolean {
        val json = runCatching {
            Gson().fromJson(Files.readAllLines(source.file).joinToString("\n"), JsonObject::class.java)
        }.onFailure { BetterGamma.LOGGER.error("Couldn't read the {} config", source.label, it) }.getOrNull() ?: return false

        val applied = runCatching {
            when (source) {
                Source.POLYFULLBRIGHT -> importPolyFullBright(json)
                Source.GAMMA_UTILS -> importGammaUtils(json)
            }
        }.onFailure { BetterGamma.LOGGER.error("Couldn't import the {} config", source.label, it) }
        if (applied.isFailure) return false

        BetterGammaConfig.save()
        BetterGamma.LOGGER.info("Imported settings from {}", source.label)
        return true
    }

    private fun importPolyFullBright(json: JsonObject) {
        json.bool("enable")?.let { BetterGammaConfig.enabled = it }
        // On 1.21.1 and newer the light level is the gamma it forces, so 15 matches 1500%
        json.number("lightLevel")?.let { BetterGammaConfig.brightness = percent(it.toDouble() * 100) }
    }

    private fun importGammaUtils(json: JsonObject) {
        val gamma = json.obj("gamma") ?: return
        val default = gamma.number("defaultGamma")?.toDouble() ?: 100.0
        val toggled = gamma.number("toggledGamma")?.toDouble()
        toggled?.let { BetterGammaConfig.brightness = percent(it) }

        // Gamma Utils stores the gamma in use, so a value above the default means it was toggled on
        val current = gamma.number("value")?.toDouble()?.times(100)
        val nightVision = json.obj("nightVision")?.bool("enabled") ?: false
        BetterGammaConfig.enabled = (current != null && current > default + 0.5) || nightVision

        gamma.obj("transition")?.let { transition ->
            transition.bool("smoothTransition")?.let { BetterGammaConfig.smoothFade = it }
            // Gamma Utils moves a set amount every 10ms, so the time depends on how far apart the two values are
            val speed = transition.number("transitionSpeed")?.toDouble()
            if (speed != null && speed > 0 && toggled != null) {
                val seconds = abs(toggled - default) / speed
                BetterGammaConfig.fadeDuration = ((seconds * 10).roundToInt() / 10f).coerceIn(0.1f, 3f)
            }
        }

        importGammaUtilsKey()
    }

    private fun importGammaUtilsKey() {
        //? if >=1.9 {
        val options = FabricLoader.getInstance().gameDir.resolve("options.txt")
        if (!Files.isRegularFile(options)) return
        val name = Files.readAllLines(options)
            .firstOrNull { it.startsWith("key_key.gammautils.gammaToggle:") }
            ?.substringAfter(':')
            ?: return

        val key = runCatching { InputConstants.getKey(name) }.getOrNull() ?: return
        if (key == InputConstants.UNKNOWN || key.type == InputConstants.Type.MOUSE) return
        BetterGammaConfig.toggleFullbrightKey.keyCodes = intArrayOf(key.value)
        BetterGammaConfig.toggleFullbrightKey.mouseBtns = null
        //?}
    }

    private fun percent(value: Double): Float = value.coerceIn(0.0, BetterGamma.MAX_BRIGHTNESS.toDouble()).toFloat()

    private fun JsonObject.child(key: String): JsonElement? = get(key)?.takeUnless { it.isJsonNull }

    private fun JsonObject.obj(key: String): JsonObject? = child(key)?.takeIf { it.isJsonObject }?.asJsonObject

    private fun JsonObject.bool(key: String): Boolean? = child(key)?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isBoolean }?.asBoolean

    private fun JsonObject.number(key: String): Number? = child(key)?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isNumber }?.asNumber
}
