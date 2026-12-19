package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.deftu.bettergamma.BetterGamma;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

//? if >=1.9 {
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
//?}
//? if >=26.1 {
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import org.spongepowered.asm.mixin.injection.Slice;
//?} else if >=1.9 {
/*import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.injection.Slice;
*///?} else {
/*import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.entity.living.effect.StatusEffect;
*///?}

/**
 * Overrides the gamma the lightmap reads, so the player's own video settings are never written.
 */
//? if >=26.1 {
@Mixin(LightmapRenderStateExtractor.class)
//?} else if >=1.9 {
/*@Mixin(LightTexture.class)
*///?} else {
/*@Mixin(GameRenderer.class)
*///?}
public class LightmapMixin {
    //? if >=1.9 {
    //? if >=26.1 {
    @Unique
    private static final String UPDATE = "extract";
    @Unique
    private static final String DIRTY = "Lnet/minecraft/client/renderer/LightmapRenderStateExtractor;needsUpdate:Z";
    //?} else {
    /*@Unique
    private static final String UPDATE = "updateLightTexture";
    @Unique
    private static final String DIRTY = "Lnet/minecraft/client/renderer/LightTexture;updateLightTexture:Z";
    *///?}

    // The lightmap normally only rebuilds once per tick, which would make a fade visibly step
    @ModifyExpressionValue(method = UPDATE, at = @At(value = "FIELD", target = DIRTY, opcode = Opcodes.GETFIELD))
    private boolean bettergamma$refreshWhileFading(boolean original) {
        return original || BetterGamma.isFading();
    }

    @ModifyExpressionValue(
            method = UPDATE,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;", ordinal = 0),
            slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;gamma()Lnet/minecraft/client/OptionInstance;"))
    )
    private Object bettergamma$overrideGamma(Object original) {
        return BetterGamma.gamma((Double) original);
    }

    // Night vision would light the whole lightmap evenly and hide the brightness setting, so only a real effect counts here
    @WrapOperation(method = UPDATE, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean bettergamma$onlyRealNightVision(LocalPlayer player, Holder<MobEffect> effect, Operation<Boolean> original) {
        return BetterGamma.vanillaHasEffect(player, effect, original.call(player, effect));
    }
    //?} else {
    /*@ModifyExpressionValue(method = "updateLightMap", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/GameRenderer;lightMapDirty:Z", opcode = Opcodes.GETFIELD))
    private boolean bettergamma$refreshWhileFading(boolean original) {
        return original || BetterGamma.isFading();
    }

    @ModifyExpressionValue(method = "updateLightMap", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Options;gamma:F"))
    private float bettergamma$overrideGamma(float original) {
        return (float) BetterGamma.gamma(original);
    }

    // Night vision would light the whole lightmap evenly and hide the brightness setting, so only a real effect counts here
    @WrapOperation(method = "updateLightMap", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;hasStatusEffect(Lnet/minecraft/entity/living/effect/StatusEffect;)Z"))
    private boolean bettergamma$onlyRealNightVision(LocalPlayer player, StatusEffect effect, Operation<Boolean> original) {
        return BetterGamma.vanillaHasEffect(player, effect, original.call(player, effect));
    }

    // Keeps it out of the fog and sky colour too, so they look the way they do without it
    @WrapOperation(method = "setupClearColor", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/entity/living/effect/StatusEffect;)Z"))
    private boolean bettergamma$onlyRealNightVisionInFog(LivingEntity entity, StatusEffect effect, Operation<Boolean> original) {
        return BetterGamma.vanillaHasEffect(entity, effect, original.call(entity, effect));
    }
    *///?}
}
