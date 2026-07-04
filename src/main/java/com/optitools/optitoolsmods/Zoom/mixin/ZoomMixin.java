package com.optitools.optitoolsmods.Zoom.mixin;

import com.optitools.optitoolsmods.Zoom.ZoomController;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class ZoomMixin {
    @Inject(at = @At(value = "RETURN", ordinal = 1),
        method = "getFov(Lnet/minecraft/client/Camera;FZ)D",
        cancellable = true)
    private void onGetFov(Camera camera, float tickDelta, boolean changingFov,
                        CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue(ZoomController.getZoomedFov(cir.getReturnValueD()));
    }
}