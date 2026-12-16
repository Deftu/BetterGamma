//? if <1.9 {
/*package dev.deftu.bettergamma.mixin;

import dev.deftu.bettergamma.BetterGamma;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/^*
 * Overrides the gamma Cera reads for custom lightmaps, which replace the game's own lightmap.
 ^/
@Pseudo
@Mixin(targets = "dev.rdh.cera.modules.colors.LightMaps", remap = false)
public class CeraLightmapMixin {
    @ModifyVariable(method = "apply", at = @At("HEAD"), argsOnly = true, ordinal = 2, require = 0)
    private float bettergamma$overrideGamma(float gamma) {
        return (float) BetterGamma.gamma(gamma);
    }
}
*///?}
