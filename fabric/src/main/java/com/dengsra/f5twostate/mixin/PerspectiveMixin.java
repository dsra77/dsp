package com.dengsra.f5twostate.mixin;

import com.dengsra.f5twostate.F5Config;
import net.minecraft.client.CameraType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla F5 cycles CameraType: FIRST_PERSON -> THIRD_PERSON_BACK -> THIRD_PERSON_FRONT -> FIRST_PERSON.
 * When the mod is on, skip the front-facing view so F5 only switches between
 * first person and third person (back).
 */
@Mixin(CameraType.class)
public abstract class PerspectiveMixin {
    @Inject(method = "cycle", at = @At("RETURN"), cancellable = true)
    private void f5twostate$skipFrontView(CallbackInfoReturnable<CameraType> cir) {
        if (!F5Config.isEnabled()) {
            return;
        }
        if (cir.getReturnValue() == CameraType.THIRD_PERSON_FRONT) {
            cir.setReturnValue(CameraType.FIRST_PERSON);
        }
    }
}
