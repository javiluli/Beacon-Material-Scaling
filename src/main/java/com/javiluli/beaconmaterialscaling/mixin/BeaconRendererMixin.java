package com.javiluli.beaconmaterialscaling.mixin;

import com.javiluli.beaconmaterialscaling.client.RangeRenderer;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import com.mojang.blaze3d.vertex.PoseStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BeaconRenderer.class)
public class BeaconRendererMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void onRender(BeaconBlockEntity beacon, float f, PoseStack ps, MultiBufferSource mb, int i, int j, CallbackInfo ci) {
        RangeRenderer.register(beacon);
    }
}