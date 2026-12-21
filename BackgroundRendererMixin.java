package com.example.visuals.mixin;

import net.minecraft.client.render.BackgroundRenderer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {
    // Fog color & density hook for 1.21.11 compatibility with Sodium/Iris
}
