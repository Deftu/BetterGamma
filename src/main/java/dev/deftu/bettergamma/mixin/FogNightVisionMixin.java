//? if >=1.9 {
package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.deftu.bettergamma.BetterGamma;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

//? if >=1.21.11 {
import net.minecraft.client.renderer.fog.FogRenderer;
//?} else {
/*import net.minecraft.client.renderer.FogRenderer;
*///?}

/**
 * Keeps fullbright's night vision out of the fog colour, so the sky and fog look the way they do without it.
 */
@Mixin(FogRenderer.class)
public class FogNightVisionMixin {
    //? if >=1.21.11 {
    @Unique
    private static final String METHOD = "computeFogColor";
    //?} else {
    /*@Unique
    private static final String METHOD = "setupColor";
    *///?}
    @Unique
    private static final String HAS_EFFECT = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z";

    @WrapOperation(method = METHOD, at = @At(value = "INVOKE", target = HAS_EFFECT))
    //? if >=1.21.11 {
    private boolean bettergamma$onlyRealNightVision(LivingEntity entity, Holder<MobEffect> effect, Operation<Boolean> original) {
    //?} else
    /*private static boolean bettergamma$onlyRealNightVision(LivingEntity entity, Holder<MobEffect> effect, Operation<Boolean> original) {*/
        return BetterGamma.vanillaHasEffect(entity, effect, original.call(entity, effect));
    }
}
//?}
