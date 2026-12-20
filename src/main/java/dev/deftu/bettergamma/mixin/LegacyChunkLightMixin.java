//? if <1.9 {
/*package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.deftu.bettergamma.legacy.LegacyLight;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/^*
 * Holds back sky light fixes after the heightmap changes. The pass clears its pending flags even when the light update
 * is skipped, so it has to wait as a whole until fullbright turns off.
 ^/
@Mixin(LevelChunk.class)
public class LegacyChunkLightMixin {
    @Shadow
    @Final
    private Level world;

    @WrapWithCondition(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/LevelChunk;lightGaps(Z)V"))
    private boolean bettergamma$deferSkyGaps(LevelChunk chunk, boolean onlyOne) {
        return !LegacyLight.shouldSkip(this.world);
    }
}
*///?}
