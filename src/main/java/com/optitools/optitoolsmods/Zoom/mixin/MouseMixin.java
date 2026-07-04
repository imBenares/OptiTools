package com.optitools.optitoolsmods.Zoom.mixin;

import com.optitools.optitoolsmods.Zoom.ZoomController;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseMixin {
    @Inject(at = @At("RETURN"), method = "onScroll(JDD)V")
    private void onOnMouseScroll(long window, double horizontal,
                                 double vertical, CallbackInfo ci) {
        ZoomController.onMouseScroll(vertical);
    }
}
