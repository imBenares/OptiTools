package com.optitools.optitoolsmods;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// 这也是一个模组入口，但是因为加了服务端验证，以保证在服务端运行时，不会加载此类
// 此类不会在专用服务器上加载，因此从这里访问客户端代码是安全的。
@Mod(value = OptiTools.MODID, dist = Dist.CLIENT)

// 这个注解让 NeoForge 自动把你类里所有 @SubscribeEvent 方法注册到事件总线。你不需要在构造函数里手动写 NeoForge.EVENT_BUS.register(this)，系统会自动帮你做
// 你可以使用 EventBusSubscriber 来自动注册类中所有标注了 @SubscribeEvent 的静态方法。
@EventBusSubscriber(modid = OptiTools.MODID, value = Dist.CLIENT)
public class OptiToolsClient {
    public OptiToolsClient(ModContainer container) {
    // 允许 NeoForge 为此模组的配置项创建配置界面。
    // 配置界面可通过以下方式访问：模组列表界面 > 点击你的模组 > 点击配置。
    // 不要忘记在 en_us.json 文件中为你的配置选项添加翻译。
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // 一些客户端设置代码。
        OptiTools.LOGGER.info("HELLO FROM CLIENT SETUP");
        OptiTools.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
