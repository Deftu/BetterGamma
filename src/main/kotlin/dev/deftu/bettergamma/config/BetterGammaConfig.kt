package dev.deftu.bettergamma.config

import dev.deftu.bettergamma.BetterGamma
import org.polyfrost.oneconfig.api.config.v1.KtConfig
import org.polyfrost.oneconfig.api.config.v1.Property
import org.polyfrost.oneconfig.api.platform.v1.DesktopHelper
import org.polyfrost.oneconfig.api.ui.v1.keybind.KeybindHelper
import java.net.URI
//? if <1.9 {
/*import org.polyfrost.oneconfig.internal.legacy.InputConstants
*///?} else {
import com.mojang.blaze3d.platform.InputConstants
//?}

//? if <1.9 {
/*private const val ENABLED_DEFAULT = true
*///?} else {
private const val ENABLED_DEFAULT = false
//?}

object BetterGammaConfig : KtConfig(ConfigFile.NAME, BetterGamma.NAME, Category.VISUALS, BetterGamma.ICON) {
    private const val GENERAL = "General"
    private const val SUPPORT = "Support"

    var enabled by masterToggle(ENABLED_DEFAULT)

    var brightness by slider(
        name = "Brightness",
        def = BetterGamma.MAX_BRIGHTNESS.toFloat(),
        description = "How bright fullbright makes the world. 100% matches the game's Bright setting.",
        category = GENERAL,
        subcategory = "Brightness",
        unit = "%",
        min = 0f,
        max = BetterGamma.MAX_BRIGHTNESS.toFloat(),
        step = 5f,
    )

    var smoothFade by switch(
        name = "Smooth fade",
        def = true,
        description = "Fades fullbright in and out instead of switching instantly.",
        category = GENERAL,
        subcategory = "Fade",
    )

    var fadeDuration by slider(
        name = "Duration",
        def = 0.6f,
        description = "How long fullbright takes to fade in or out.",
        category = GENERAL,
        subcategory = "Fade",
        unit = "s",
        min = 0.1f,
        max = 3f,
        step = 0.1f,
    )

    var fadeEasing by dropdown(
        name = "Easing",
        defaultOption = FadeEasing.SMOOTH,
        options = FadeEasing.entries.toTypedArray(),
        description = "How the fade speeds up and slows down.",
        category = GENERAL,
        subcategory = "Fade",
        stringTransformer = FadeEasing::label,
    )

    var toggleFullbrightKey by keybind(
        name = "Toggle fullbright",
        def = KeybindHelper.builder().key(InputConstants.KEY_G).action { pressed: Boolean ->
            if (pressed) BetterGamma.toggleFullbright()
            true
        }.build(),
        description = "Turns fullbright on or off.",
        category = GENERAL,
        subcategory = "Keybinds",
    )

    var notifyToggles by switch(
        name = "Show toggle notifications",
        def = true,
        description = "Shows a notification when a keybind or command turns fullbright on or off.",
        category = GENERAL,
        subcategory = "Keybinds",
    )

    //? if <1.9 {
    /*var fasterBlockUpdates by switch(
        name = "Faster block updates",
        def = true,
        description = "While fullbright is fully on, skips the light recalculation the game does when a block changes, which removes most of the stutter from placing and breaking blocks. The light is fixed up when fullbright turns off.",
        category = GENERAL,
        subcategory = "Performance",
    )
    *///?}

    val importPolyFullBright by button(
        name = "PolyFullBright",
        text = "Import",
        description = "Replaces these settings with your PolyFullBright ones.",
        category = GENERAL,
        subcategory = "Import settings",
    ) { BetterGamma.importFrom(ConfigImport.Source.POLYFULLBRIGHT) }

    val importGammaUtils by button(
        name = "Gamma Utils",
        text = "Import",
        description = "Replaces these settings with your Gamma Utils ones, including the toggle key.",
        category = GENERAL,
        subcategory = "Import settings",
    ) { BetterGamma.importFrom(ConfigImport.Source.GAMMA_UTILS) }

    val openDiscord by button(
        name = "Discord",
        text = "Join",
        description = "Get help or suggest features.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://discord.gg/ubpYRpUknB")) }

    val reportBug by button(
        name = "Report a bug",
        text = "Open",
        description = "Open an issue on GitHub.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://github.com/Deftu/BetterGamma/issues")) }

    val copyDebugInfo by button(
        name = "Debug info",
        text = "Copy",
        description = "Copies your versions and mod list, so you can paste them into a bug report.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DebugInfo.copy() }

    val openKofi by button(
        name = "Ko-fi",
        text = "Open",
        description = "Leave a tip if you enjoy the mod.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://go.deftu.dev/kofi")) }

    val moreMods by button(
        name = "More of my mods",
        text = "Open",
        description = "See my other mods on Modrinth.",
        category = SUPPORT,
        subcategory = SUPPORT,
    ) { DesktopHelper.browse(URI("https://go.deftu.dev/modrinth")) }

    init {
        hideIf(::fadeDuration) { !smoothFade }
        hideIf(::fadeEasing) { !smoothFade }
        hideIf(::importPolyFullBright) { !ConfigImport.Source.POLYFULLBRIGHT.isAvailable }
        hideIf(::importGammaUtils) { !ConfigImport.Source.GAMMA_UTILS.isAvailable }
        addCallback(::smoothFade) {
            refreshHidden()
            false
        }
    }

    fun refreshHidden() {
        tree?.map?.values?.forEach { (it as? Property<*>)?.revaluateDisplay() }
    }
}
