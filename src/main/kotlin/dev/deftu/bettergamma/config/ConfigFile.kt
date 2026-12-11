package dev.deftu.bettergamma.config

import dev.deftu.bettergamma.BetterGamma
import net.fabricmc.loader.api.FabricLoader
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

    val path: Path
        get() = FabricLoader.getInstance().configDir.resolve(NAME)

    /** Starts 1.8.9 from the shared config when it has none of its own, so existing settings carry over once */
    fun seed() {
        if (NAME == SHARED || Files.exists(path)) return
        val shared = FabricLoader.getInstance().configDir.resolve(SHARED)
        if (!Files.isRegularFile(shared)) return

        runCatching { Files.copy(shared, path) }
            .onFailure { BetterGamma.LOGGER.error("Couldn't copy the shared {} config", BetterGamma.NAME, it) }
    }
}
