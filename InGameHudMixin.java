package com.example.visuals.mixin;

import com.example.visuals.config.VisualsConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void visuals$renderCustomCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        VisualsConfig cfg = VisualsConfig.INSTANCE;
        if (!cfg.enabled || !cfg.hudEnabled || !cfg.customCrosshair) return;

        ci.cancel();
        MinecraftClient client = MinecraftClient.getInstance();
        int cx = client.getWindow().getScaledWidth() / 2;
        int cy = client.getWindow().getScaledHeight() / 2;
        int size = (int) cfg.crosshairSize;
        int thick = Math.max(1, (int) cfg.crosshairThickness);
        int color = cfg.crosshairColor.resolve(0);

        switch (cfg.crosshairShape) {
            case DOT -> context.fill(cx - thick, cy - thick, cx + thick, cy + thick, color);
            case CROSS -> {
                context.fill(cx - size, cy - thick / 2, cx + size, cy + (thick + 1) / 2, color);
                context.fill(cx - thick / 2, cy - size, cx + (thick + 1) / 2, cy + size, color);
            }
            case CIRCLE, DIAMOND -> {
                context.fill(cx - size, cy - 1, cx - size + 2, cy + 1, color);
                context.fill(cx + size - 2, cy - 1, cx + size, cy + 1, color);
                context.fill(cx - 1, cy - size, cx + 1, cy - size + 2, color);
                context.fill(cx - 1, cy + size - 2, cx + 1, cy + size, color);
            }
        }
    }
}
