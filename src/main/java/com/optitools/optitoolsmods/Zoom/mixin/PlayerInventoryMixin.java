package com.optitools.optitoolsmods.Zoom.mixin;

import com.optitools.optitoolsmods.Zoom.ZoomManager;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Inventory.class)
public class PlayerInventoryMixin {
    @Inject(at = @At("HEAD"), method = "swapPaint(D)V", cancellable = true)
    private void onScrollInHotbar(double scrollAmount, CallbackInfo ci) {
        if (ZoomManager.getZoomKey().isDown()) {
            ci.cancel();
        }
    }
}
