package com.degroni.everything_deco.client;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.registry.EDMetalBlocks;
import com.degroni.everything_deco.common.util.EverythingDecoCreativeTabs;
import de.Roboter007.moderntabs.ModernTabs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = EverythingDeco.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = EverythingDeco.MOD_ID, value = Dist.CLIENT)
public class EverythingDecoClient {
    public EverythingDecoClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        EverythingDeco.LOGGER.info("HELLO FROM CLIENT SETUP");
        EverythingDeco.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        event.enqueueWork(() -> {
            ModernTabs.TabDesign tabDesign = new ModernTabs.TabDesign()
                    .sectionsEnabled(true);

            ModernTabs.configureTab(EverythingDecoCreativeTabs.EVERYTHING_DECO.get(), tabDesign);

            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.BRONZE_GRATE.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.BRONZE_DOOR.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.BRONZE_TRAPDOOR.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.BRONZE_BARS.get(), RenderType.cutoutMipped());

            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.TIN_GRATE.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.TIN_DOOR.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.TIN_TRAPDOOR.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(EDMetalBlocks.TIN_BARS.get(), RenderType.cutoutMipped());
        });
    }
}