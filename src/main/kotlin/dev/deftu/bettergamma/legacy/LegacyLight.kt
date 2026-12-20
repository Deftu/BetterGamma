//? if <1.9 {
/*package dev.deftu.bettergamma.legacy

import dev.deftu.bettergamma.BetterGamma
import dev.deftu.bettergamma.FullbrightFade
import dev.deftu.bettergamma.config.BetterGammaConfig
import net.minecraft.client.Minecraft
import net.minecraft.core.BlockPos
import net.minecraft.world.level.LightLayer
import net.minecraft.world.level.Level

/**
 * Skips the client's light recalculation while fullbright is fully on, since the lightmap hides the result anyway.
 * Skipped positions are kept and replayed a few at a time once fullbright starts turning off, so no stale light is left behind.
 */
object LegacyLight {
    private const val MAX_PENDING = 65_536
    private const val REPLAYS_PER_TICK = 512

    private val pendingSky = HashSet<Long>()
    private val pendingBlock = HashSet<Long>()
    private var pendingWorld: Level? = null
    private var overflowed = false

    @JvmStatic
    fun shouldSkip(world: Level): Boolean = world.isClient && BetterGammaConfig.fasterBlockUpdates && FullbrightFade.isFullyOn

    @JvmStatic
    fun skip(world: Level, type: LightLayer, pos: BlockPos) {
        if (pendingWorld !== world) {
            clear()
            pendingWorld = world
        }

        if (pendingSky.size + pendingBlock.size >= MAX_PENDING) {
            if (!overflowed) BetterGamma.LOGGER.warn("Too many skipped light updates to replay them all, some light may look wrong until the chunk reloads")
            overflowed = true
            return
        }

        (if (type == LightLayer.SKY) pendingSky else pendingBlock).add(pos.toLong())
    }

    fun tick() {
        val world = Minecraft.getInstance().level
        if (world == null || world !== pendingWorld) {
            clear()
            return
        }

        if (shouldSkip(world)) return
        var budget = REPLAYS_PER_TICK
        budget = replay(world, LightLayer.SKY, pendingSky, budget)
        replay(world, LightLayer.BLOCK, pendingBlock, budget)
        if (pendingSky.isEmpty() && pendingBlock.isEmpty()) clear()
    }

    private fun replay(world: Level, type: LightLayer, pending: MutableSet<Long>, budget: Int): Int {
        var left = budget
        val iterator = pending.iterator()
        while (left > 0 && iterator.hasNext()) {
            val pos = iterator.next()
            iterator.remove()
            world.updateLight(type, BlockPos.fromLong(pos))
            left--
        }

        return left
    }

    private fun clear() {
        pendingSky.clear()
        pendingBlock.clear()
        pendingWorld = null
        overflowed = false
    }
}
*///?}
