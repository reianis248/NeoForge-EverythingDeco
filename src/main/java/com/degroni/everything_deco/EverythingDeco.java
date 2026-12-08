package com.degroni.everything_deco;

import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.item.EDModItems;
import com.degroni.everything_deco.common.util.EverythingDecoCreativeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(EverythingDeco.MOD_ID)
public class EverythingDeco {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "everything_deco";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public EverythingDeco(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);


        EverythingDecoCreativeTabs.register(modEventBus);
        EDModItems.register(modEventBus);
        EDNaturalBlocks.register(modEventBus);
        EDWalls.register(modEventBus);
        EDStoneBlocks.register(modEventBus);
        EDBuildingBlocks.register(modEventBus);
        EDMetalBlocks.register(modEventBus);
        EDSandBlocks.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.insertAfter(
                    Items.COBBLESTONE_WALL.getDefaultInstance(),
                    EDBuildingBlocks.COBBLESTONE_BRICKS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.COBBLESTONE_BRICKS.get().asItem().getDefaultInstance(),
                    EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS.get().asItem().getDefaultInstance(),
                    EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get().asItem().getDefaultInstance(),
                    EDWalls.COBBLESTONE_BRICK_WALL.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );


            event.insertAfter(
                    Items.POLISHED_DEEPSLATE_WALL.getDefaultInstance(),
                    EDBuildingBlocks.DEEPSLATE_BRICKS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.DEEPSLATE_BRICKS.get().asItem().getDefaultInstance(),
                    EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS.get().asItem().getDefaultInstance(),
                    EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get().asItem().getDefaultInstance(),
                    EDWalls.DEEPSLATE_BRICK_WALL.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );


            event.insertAfter(
                    Items.POLISHED_BLACKSTONE_WALL.getDefaultInstance(),
                    EDBuildingBlocks.BLACKSTONE_BRICKS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.BLACKSTONE_BRICKS.get().asItem().getDefaultInstance(),
                    EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS.get().asItem().getDefaultInstance(),
                    EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get().asItem().getDefaultInstance(),
                    EDWalls.BLACKSTONE_BRICK_WALL.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );


            event.insertAfter(
                    Items.IRON_BLOCK.getDefaultInstance(),
                    EDMetalBlocks.CHISELED_IRON.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDMetalBlocks.CHISELED_IRON.get().asItem().getDefaultInstance(),
                    EDMetalBlocks.CUT_IRON_STAIRS.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
            event.insertAfter(
                    EDMetalBlocks.CUT_IRON_STAIRS.get().asItem().getDefaultInstance(),
                    EDMetalBlocks.CUT_IRON_SLAB.get().asItem().getDefaultInstance(),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
