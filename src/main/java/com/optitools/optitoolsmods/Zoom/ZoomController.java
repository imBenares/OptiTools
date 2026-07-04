package com.optitools.optitoolsmods.Zoom;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.util.Mth;

public class ZoomController {
    private static final double DEFAULT_LEVEL = 3.0;
    private static Double currentLevel = DEFAULT_LEVEL;
    private static Double defaultMouseSensitivity = null;

    private static final Minecraft MC = Minecraft.getInstance();

    /**
     * 根据当前缩放状态修改 FOV
     * 由 Mixin 调用
     */
    public static double getZoomedFov(double originalFov) {
        if (!ZoomManager.isZoomKeyDown()) {
            // 按键未按下：恢复默认状态
            currentLevel = DEFAULT_LEVEL;
            restoreSensitivity();
            return originalFov;
        }

        // 按键按下：应用缩放
        applySensitivity();
        return originalFov / currentLevel;
    }

    /**
     * 滚轮调节缩放倍率
     * 由 MouseMixin 调用
     */
    public static void onMouseScroll(double amount) {
        if (!ZoomManager.isZoomKeyDown()) return;

        if (amount > 0) {
            currentLevel *= 1.1;
        } else if (amount < 0) {
            currentLevel *= 0.9;
        }
        currentLevel = Mth.clamp(currentLevel, 1, 50);
    }

    /**
     * 应用鼠标灵敏度调整（缩放时降低灵敏度）
     */
    private static void applySensitivity() {
        OptionInstance<Double> sensitivity = MC.options.sensitivity();
        if (defaultMouseSensitivity == null) {
            defaultMouseSensitivity = sensitivity.get();
        }
        double target = defaultMouseSensitivity / currentLevel;
        sensitivity.set(target);
    }

    /**
     * 恢复鼠标灵敏度
     */
    private static void restoreSensitivity() {
        if (defaultMouseSensitivity != null) {
            MC.options.sensitivity().set(defaultMouseSensitivity);
            defaultMouseSensitivity = null;
        }
    }

    /**
     * 重置状态（用于世界切换等场景）
     */
    public static void reset() {
        currentLevel = DEFAULT_LEVEL;
        restoreSensitivity();
        defaultMouseSensitivity = null;
    }
}