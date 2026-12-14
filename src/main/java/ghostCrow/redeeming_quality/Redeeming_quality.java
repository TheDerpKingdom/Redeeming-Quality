package ghostCrow.redeeming_quality;

import com.mojang.logging.LogUtils;
import ghostCrow.redeeming_quality.block.RQBlockEntity;
import ghostCrow.redeeming_quality.block.RQBlocks;
import ghostCrow.redeeming_quality.block.entity.renderer.ExaminerTableRenderer;
import ghostCrow.redeeming_quality.component.ForgottenItemComponents;
import ghostCrow.redeeming_quality.component.ModifierComponents;
import ghostCrow.redeeming_quality.item.RQItems;
import ghostCrow.redeeming_quality.loot.RQLootModifier;
import ghostCrow.redeeming_quality.screen.RQMenuTypes;
import ghostCrow.redeeming_quality.screen.custom.TinkersTableScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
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
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Redeeming_quality.MODID)
public class Redeeming_quality {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "redeeming_quality";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "redeeming_quality" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public Redeeming_quality(IEventBus modEventBus, ModContainer modContainer) {

        modEventBus.addListener(this::commonSetup);


        RQItems.register(modEventBus);
        RQBlocks.register(modEventBus);
        RQBlockEntity.register(modEventBus);

        CREATIVE_MODE_TABS.register(modEventBus);
        ForgottenItemComponents.register(modEventBus);
        ModifierComponents.register(modEventBus);
        RQMenuTypes.register(modEventBus);
        RQLootModifier.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);


        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS)
        {
            event.accept(RQItems.DIRT_COVERED_ITEM);
            event.accept(RQItems.CRACKED_GEODE);
            event.accept(RQItems.FROZEN_ITEM);
            event.accept(RQItems.FOSSILIZED_ITEM);
            event.accept(RQItems.OCEAN_CRATE);


        }
        if(event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS){
            event.accept(RQBlocks.EXAMINER_TABLE);
            event.accept(RQBlocks.TINKERS_TABLE);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
        @SubscribeEvent
        public static void onModifyDefaultComponents(ModifyDefaultComponentsEvent event)
        {

        }

        @SubscribeEvent
        public static void registerBER(EntityRenderersEvent.RegisterRenderers event)
        {
            event.registerBlockEntityRenderer(RQBlockEntity.EXAMINERS_TABLE_BE.get(), ExaminerTableRenderer::new);
        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event)
        {
            event.register(RQMenuTypes.TINKERS_TABLE_MENU.get(), TinkersTableScreen::new);
        }
    }

}
