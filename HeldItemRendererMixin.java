package com.example.visuals.mixin;

import com.example.visuals.config.VisualsConfig;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void visuals$transformFirstPersonItem(
            AbstractClientPlayerEntity player,
            float tickDelta,
            float pitch,
            Hand hand,
            float swingProgress,
            ItemStack item,
            float equipProgress,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            CallbackInfo ci
    ) {
        VisualsConfig cfg = VisualsConfig.INSTANCE;
        if (!cfg.enabled || !cfg.viewModelEnabled) return;

        if (hand == Hand.MAIN_HAND) {
            matrices.translate(cfg.mainX, cfg.mainY, cfg.mainZ);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(cfg.mainRotX));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(cfg.mainRotY));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(cfg.mainRotZ));
            matrices.scale(cfg.mainScale, cfg.mainScale, cfg.mainScale);
        } else {
            float y = cfg.offY + (item.isOf(Items.SHIELD) ? cfg.shieldYOffset : 0f);
            matrices.translate(cfg.offX, y, cfg.offZ);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(cfg.offRotX));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(cfg.offRotY));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(cfg.offRotZ));
            matrices.scale(cfg.offScale, cfg.offScale, cfg.offScale);
        }
    }
}
