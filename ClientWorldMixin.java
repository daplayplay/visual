package com.example.visuals.mixin;

import com.example.visuals.config.VisualsConfig;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.Properties.class)
public class ClientWorldMixin {
    @Inject(method = "getTimeOfDay", at = @At("HEAD"), cancellable = true)
    private void visuals$overrideVisualTime(CallbackInfoReturnable<Long> cir) {
        VisualsConfig cfg = VisualsConfig.INSTANCE;
        if (cfg.enabled && cfg.worldEnabled && cfg.customTimeEnabled) {
            cir.setReturnValue(cfg.customTime);
        }
    }
}
