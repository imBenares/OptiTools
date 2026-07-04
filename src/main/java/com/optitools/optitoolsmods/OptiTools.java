package com.optitools.optitoolsmods;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// 这里的值应该和 META-INF/neoforge.mods.toml 文件中的条目相匹配
// 这是 NeoForge 的入口标记。游戏启动时，会找到这个注解，知道“OptiTools 这个模组的主类在这里”
@Mod(OptiTools.MODID)
public class OptiTools {
    // 在一个公共位置定义模组 ID，以便所有地方都能引用。
    // 模组的唯一 ID，必须和 neoforge.mods.toml 里的 modId 完全一致。
    public static final String MODID = "optitools";
    // 直接引用一个 SLF4J 日志记录器。
    // 日志记录器。你在代码里写 LOGGER.info("Hello")，消息就会出现在游戏日志里（.minecraft/logs/latest.log）。调试时非常好用。
    public static final Logger LOGGER = LogUtils.getLogger();

    // 这是 NeoForge 推荐的懒加载注册方式。你没有直接调用游戏的注册表，而是先“占了个位置”。等到游戏启动时，register(modEventBus) 被调用，它才会把这些物品和方块真正送进游戏。
    // 创建一个延迟注册器（Deferred Register）来保存方块，这些方块都将注册在“optitools”命名空间下。
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // 创建一个延迟注册器（Deferred Register）来保存物品，这些物品都将注册在“optitools”命名空间下。
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // 创建一个延迟注册器（Deferred Register）来保存创造模式标签页（CreativeModeTabs），这些标签页都将注册在“optitools”命名空间下。
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // 具体的注册示例。
    // 创建一个新的方块，其 ID 为“optitools:example_block”，由命名空间和路径组合而成。
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    // 创建一个新的方块物品（BlockItem），其 ID 为“optitools:example_block”，由命名空间和路径组合而成。
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", EXAMPLE_BLOCK);
    // 创建一个新的食物物品，其 ID 为“optitools:example_id”，营养值为 1，饱和度为 2。
    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", new Item.Properties().food(new FoodProperties.Builder()
            .alwaysEdible().nutrition(1).saturationModifier(2f).build()));

    // 为示例物品创建一个 ID 为“optitools:example_tab”的创造模式标签页，该标签页位于战斗标签页之后。
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.optitools")) //你的创造模式标签页标题所对应的语言键。
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(EXAMPLE_ITEM.get()); // 将示例物品添加到标签页。对于你自己的标签页，推荐使用此方法，而不是通过事件。
            }).build());


    // 模组周期函数
    // 模组类的构造函数是模组加载时最先运行的代码。
    // FML 会识别某些参数类型（如 IEventBus 或 ModContainer），并自动传入它们。
    public OptiTools(IEventBus modEventBus, ModContainer modContainer) {
        // 为模组加载注册 commonSetup 方法。
        modEventBus.addListener(this::commonSetup);

        // 将延迟注册器（Deferred Register）注册到模组事件总线，以便方块得以注册。
        BLOCKS.register(modEventBus);
        // 将延迟注册器（Deferred Register）注册到模组事件总线，以便物品得以注册。
        ITEMS.register(modEventBus);
        // 将延迟注册器（Deferred Register）注册到模组事件总线，以便创造模式标签页得以注册。
        CREATIVE_MODE_TABS.register(modEventBus);

        // 注册自身，以监听我们感兴趣的服务器及其他游戏事件。
        // 请注意，当且仅当我们希望*这个*类（OptiTools）直接响应事件时，才需要这行代码。
        // 如果这个类中没有标注 @SubscribeEvent 的方法（如下面的 onServerStarting()），则不要添加这行代码。
        NeoForge.EVENT_BUS.register(this);

        // 将物品注册到创造模式标签页。
        modEventBus.addListener(this::addCreative);

        // 注册我们模组的 ModConfigSpec，以便 FML 能够为我们创建并加载配置文件。
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // 一些通用设置代码。
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // 将示例方块物品添加到建筑方块标签页。
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(EXAMPLE_BLOCK_ITEM);
        }
    }

    // 你可以使用 @SubscribeEvent 注解，让事件总线自动发现要调用的方法。
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // 当服务器启动时执行某些操作。
        LOGGER.info("HELLO from server starting");
    }
}
