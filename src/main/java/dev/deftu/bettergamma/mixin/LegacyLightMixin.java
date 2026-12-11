//? if <1.9 {
/*package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.deftu.bettergamma.legacy.LegacyLight;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/^*
 * Only added on 1.8.9, where the client recalculates light on the render thread every time a block changes.
 ^/
@Mixin(World.class)
public class LegacyLightMixin {
    @WrapMethod(method = "updateLight(Lnet/minecraft/world/LightType;Lnet/minecraft/util/math/BlockPos;)Z")
    private boolean bettergamma$skipLightUpdate(LightType type, BlockPos pos, Operation<Boolean> original) {
        World world = (World) (Object) this;
        if (!LegacyLight.shouldSkip(world)) return original.call(type, pos);

        LegacyLight.skip(world, type, pos);
        return true;
    }

    // The slow sweep of chunk borders would queue thousands of replays a tick, and it resumes where it stopped once fullbright turns off
    @WrapWithCondition(method = "tickAmbienceAndLight", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/WorldChunk;checkBorderLight()V"))
    private boolean bettergamma$skipBorderLight(WorldChunk chunk) {
        return !LegacyLight.shouldSkip((World) (Object) this);
    }

    // A random recheck near the player, which doesn't need replaying
    @WrapOperation(method = "purgeTickingChunks", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;checkLight(Lnet/minecraft/util/math/BlockPos;)Z"))
    private boolean bettergamma$skipRandomLightCheck(World world, BlockPos pos, Operation<Boolean> original) {
        return !LegacyLight.shouldSkip(world) && original.call(world, pos);
    }

    // Stored light goes stale while updates are skipped, and these lookups don't pass through the lightmap
    @ModifyReturnValue(method = "getRawBrightness(Lnet/minecraft/util/math/BlockPos;)I", at = @At("RETURN"))
    private int bettergamma$fullBrightness(int original) {
        return LegacyLight.shouldSkip((World) (Object) this) ? 15 : original;
    }
}
*///?}
