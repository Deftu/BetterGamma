//? if <1.9 {
/*package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.deftu.bettergamma.legacy.LegacyLight;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/^*
 * Only added on 1.8.9, where the client recalculates light on the render thread every time a block changes.
 ^/
@Mixin(value = Level.class, priority = 1100)
public class LegacyLightMixin {
    @Inject(method = "updateLight(Lnet/minecraft/world/level/LightLayer;Lnet/minecraft/core/BlockPos;)Z", at = @At("HEAD"), cancellable = true)
    private void bettergamma$skipLightUpdate(LightLayer type, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        Level world = (Level) (Object) this;
        if (!LegacyLight.shouldSkip(world)) return;

        LegacyLight.skip(world, type, pos);
        cir.setReturnValue(true);
    }

    // The slow sweep of chunk borders would queue thousands of replays a tick, and it resumes where it stopped once fullbright turns off
    @WrapWithCondition(method = "tickAmbienceAndLight", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/chunk/LevelChunk;checkBorderLight()V"))
    private boolean bettergamma$skipBorderLight(LevelChunk chunk) {
        return !LegacyLight.shouldSkip((Level) (Object) this);
    }

    // A random recheck near the player, which doesn't need replaying
    @WrapOperation(method = "purgeTickingChunks", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;checkLight(Lnet/minecraft/core/BlockPos;)Z"))
    private boolean bettergamma$skipRandomLightCheck(Level world, BlockPos pos, Operation<Boolean> original) {
        return !LegacyLight.shouldSkip(world) && original.call(world, pos);
    }

    // Stored light goes stale while updates are skipped, and these lookups don't pass through the lightmap
    @ModifyReturnValue(method = "getRawBrightness(Lnet/minecraft/core/BlockPos;)I", at = @At("RETURN"))
    private int bettergamma$fullBrightness(int original) {
        return LegacyLight.shouldSkip((Level) (Object) this) ? 15 : original;
    }
}
*///?}
