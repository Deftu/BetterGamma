package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.deftu.bettergamma.BetterGamma;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.LivingEntity;

/**
 * Lets fullbright's night vision fade in and out. Shader packs read the same method, so they fade with it.
 */
@Mixin(GameRenderer.class)
public class NightVisionScaleMixin {
    //? if >=26.2 {
    @ModifyReturnValue(method = "nightVisionScale", at = @At("RETURN"))
    private static float bettergamma$fadeNightVision(float original, LivingEntity entity) {
    //?} else if >=1.9 {
    /*@ModifyReturnValue(method = "getNightVisionScale", at = @At("RETURN"))
    private static float bettergamma$fadeNightVision(float original, LivingEntity entity) {
    *///?} else {
    /*@ModifyReturnValue(method = "getNightVisionScale", at = @At("RETURN"))
    private float bettergamma$fadeNightVision(float original, LivingEntity entity) {
    *///?}
        Float scale = BetterGamma.nightVisionScale(entity);
        return scale != null ? scale : original;
    }
}
