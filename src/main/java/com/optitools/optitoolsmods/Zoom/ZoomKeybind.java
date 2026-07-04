package com.optitools.optitoolsmods.Zoom;

import javax.annotation.Nonnull;

import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;
import com.optitools.optitoolsmods.OptiTools;

import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

@EventBusSubscriber(modid = OptiTools.MODID,value = Dist.CLIENT)
// 一个注解，用来向NeoForge声明这个类自己就是一个监听器，启动时被自动扫描
// modid用于明确该类属于哪个模组
// value = Dist.CLIENT是声明该类仅在物理客户端被加载
// bus参数是指定该类要被具体哪个总线监听，该参数已于1.21版本被弃用

public class ZoomKeybind {
    @Nonnull
    public static final KeyMapping ZOOM_KEY = new KeyMapping(
        "key.optitools.zoom", //翻译键，用于指定具体快捷键对应的翻译参数
        KeyConflictContext.IN_GAME, //指定该按键只能在游戏画面里生效，ui界面，聊天界面均无效
        InputConstants.Type.KEYSYM, //明确该按键为键盘按键，不能是鼠标或手柄
        GLFW.GLFW_KEY_Z, //设置指定按键为Z
        "Key.category.optitools"//翻译键，用于指定模组所在类别的翻译参数
    );

    @SubscribeEvent
    //表示该方法为一个事件监听器
    public static void registerKeys(RegisterKeyMappingsEvent event){
        event.register(ZOOM_KEY);
    }
}
