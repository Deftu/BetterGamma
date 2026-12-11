package dev.deftu.bettergamma

import dev.deftu.bettergamma.config.BetterGammaConfig
import kotlin.math.max
import kotlin.math.min

/** How far fullbright has faded in, stepped once per frame so the hot paths that read it only touch a field */
object FullbrightFade {
    private var progress = 0f
    private var lastUpdate = 0L

    /** From 0 (off) to 1 (fully on), with the chosen easing applied */
    @JvmStatic
    var value = 0f
        private set

    // Read from the raw progress, since some easings touch 0 or 1 partway through a fade
    @JvmStatic
    val isFading: Boolean
        get() = progress > 0f && progress < 1f

    @JvmStatic
    val isFullyOn: Boolean
        get() = progress >= 1f

    fun update() {
        val target = if (BetterGammaConfig.enabled && BetterGammaConfig.fullbright) 1f else 0f
        val now = System.nanoTime()
        // Fullbright saved as on should already be on at launch, not fade in
        progress = if (!BetterGammaConfig.smoothFade || lastUpdate == 0L) {
            target
        } else {
            val step = (now - lastUpdate) / (BetterGammaConfig.fadeDuration * 1_000_000_000f)
            if (progress < target) min(target, progress + step) else max(target, progress - step)
        }

        lastUpdate = now
        value = BetterGammaConfig.fadeEasing.easing.transform(progress)
    }
}
