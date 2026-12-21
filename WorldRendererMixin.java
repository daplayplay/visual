package com.example.visuals.mixin;

import com.example.visuals.config.VisualsConfig;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void visuals$onWorldRendererTick(CallbackInfo ci) {
        // Placeholder hook point for sky/particle shader state updates synced with config
        VisualsConfig cfg = VisualsConfig.INSTANCE;
        if (!cfg.enabled) return;
    }
}
