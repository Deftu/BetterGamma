package dev.deftu.bettergamma.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.deftu.bettergamma.BetterGamma;
import dev.deftu.bettergamma.RealNightVision;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;

//? if >=1.9 {
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
//?} else {
/*import net.minecraft.entity.living.LivingEntity;
import net.minecraft.entity.living.effect.StatusEffect;
import net.minecraft.entity.living.effect.StatusEffectInstance;
*///?}

/**
 * Makes the client's own player report a hidden, never-ending night vision effect without adding one.
 * Anything that asks about night vision sees it, including shader packs, while servers can never clear it.
 * A real night vision effect always wins, since only a missing one is replaced.
 */
@Mixin(LivingEntity.class)
public class NightVisionMixin implements RealNightVision {
    //? if >=1.9 {
    @Shadow
    @Final
    private Map<Holder<MobEffect>, MobEffectInstance> activeEffects;

    @Override
    public boolean bettergamma$hasRealNightVision() {
        return activeEffects.containsKey(MobEffects.NIGHT_VISION);
    }

    @Unique
    private static MobEffectInstance bettergamma$nightVision;

    //? if >=26.1 {
    @ModifyReturnValue(method = "hasEffect", at = @At("RETURN"))
    private boolean bettergamma$hasNightVision(boolean original, @Local(argsOnly = true, name = "effect") Holder<MobEffect> effect) {
    //?} else {
    /*@ModifyReturnValue(method = "hasEffect", at = @At("RETURN"))
    private boolean bettergamma$hasNightVision(boolean original, @Local(argsOnly = true) Holder<MobEffect> effect) {
    *///?}
        return original || effect == MobEffects.NIGHT_VISION && BetterGamma.hasVirtualNightVision(this);
    }

    //? if >=26.1 {
    @ModifyReturnValue(method = "getEffect", at = @At("RETURN"))
    private MobEffectInstance bettergamma$getNightVision(MobEffectInstance original, @Local(argsOnly = true, name = "effect") Holder<MobEffect> effect) {
    //?} else {
    /*@ModifyReturnValue(method = "getEffect", at = @At("RETURN"))
    private MobEffectInstance bettergamma$getNightVision(MobEffectInstance original, @Local(argsOnly = true) Holder<MobEffect> effect) {
    *///?}
        if (original != null || effect != MobEffects.NIGHT_VISION || !BetterGamma.hasVirtualNightVision(this)) return original;
        if (bettergamma$nightVision == null) {
            bettergamma$nightVision = new MobEffectInstance(MobEffects.NIGHT_VISION, MobEffectInstance.INFINITE_DURATION, 0, false, false, false);
        }

        return bettergamma$nightVision;
    }
    //?} else {
    /*@Shadow
    @Final
    private Map<Integer, StatusEffectInstance> statusEffects;

    @Override
    public boolean bettergamma$hasRealNightVision() {
        return statusEffects.containsKey(StatusEffect.NIGHTVISION.id);
    }

    @Unique
    private static StatusEffectInstance bettergamma$nightVision;

    @ModifyReturnValue(method = "hasStatusEffect(I)Z", at = @At("RETURN"))
    private boolean bettergamma$hasNightVisionId(boolean original, @Local(argsOnly = true) int id) {
        return original || id == StatusEffect.NIGHTVISION.id && BetterGamma.hasVirtualNightVision(this);
    }

    @ModifyReturnValue(method = "hasStatusEffect(Lnet/minecraft/entity/living/effect/StatusEffect;)Z", at = @At("RETURN"))
    private boolean bettergamma$hasNightVision(boolean original, @Local(argsOnly = true) StatusEffect effect) {
        return original || effect == StatusEffect.NIGHTVISION && BetterGamma.hasVirtualNightVision(this);
    }

    @ModifyReturnValue(method = "getEffectInstance", at = @At("RETURN"))
    private StatusEffectInstance bettergamma$getNightVision(StatusEffectInstance original, @Local(argsOnly = true) StatusEffect effect) {
        if (original != null || effect != StatusEffect.NIGHTVISION || !BetterGamma.hasVirtualNightVision(this)) return original;
        if (bettergamma$nightVision == null) {
            bettergamma$nightVision = new StatusEffectInstance(StatusEffect.NIGHTVISION.id, Integer.MAX_VALUE, 0, false, false);
        }

        return bettergamma$nightVision;
    }
    *///?}
}
