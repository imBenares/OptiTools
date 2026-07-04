package com.optitools.optitoolsmods.Zoom;

import com.optitools.optitoolsmods.OptiTools;

import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = OptiTools.MODID,value = Dist.CLIENT)
public class ZoomManager {
    public static KeyMapping getZoomKey() {
        return ZoomKeybind.ZOOM_KEY;
    }

    // 判断按键是否被按下（供外部调用）
    public static boolean isZoomKeyDown() {
        return getZoomKey().isDown();
    }

    // 仅用于注册，实际注册由 ZoomKeybind 完成
    @SubscribeEvent
    public static void registerKeyBindings(RegisterKeyMappingsEvent event) {
        // 按键注册已在 ZoomKeybind 中完成，这里无需重复
        // 但保留方法以防万一
    }
}