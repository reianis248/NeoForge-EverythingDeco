package com.degroni.everything_deco.client;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.item.EDModItems;
import com.degroni.everything_deco.common.util.EverythingDecoCreativeTabs;
import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.section.item.SectionedItems;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import static com.degroni.everything_deco.common.block.registry.EDBuildingBlocks.*;
import static com.degroni.everything_deco.common.block.registry.EDWalls.*;

@EventBusSubscriber(modid = EverythingDeco.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Enable sections on your creative mode tab
            ModernTabs.TabDesign tabDesign = new ModernTabs.TabDesign()
                    .sectionsEnabled(true);

            ModernTabs.configureTab(EverythingDecoCreativeTabs.EVERYTHING_DECO.get(), tabDesign);

            ResourceLocation oresAndMaterialsSection = ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, "ores_and_materials");
            ResourceLocation naturalBlocksSection = ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, "natural_blocks");
            ResourceLocation buildingBlocksSection = ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, "building_blocks");
            ResourceLocation wallBlocksSection = ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, "wall_blocks");

            /* Natural Blocks */
            SectionedItems.addItem(naturalBlocksSection, EDNaturalBlocks.BLANCHED_NYLIUM.get());
            SectionedItems.addItem(naturalBlocksSection, EDNaturalBlocks.LIGHT_MUD.get());
            SectionedItems.addItem(naturalBlocksSection, EDNaturalBlocks.MUD.get());

            SectionedItems.addItem(naturalBlocksSection, EDStoneBlocks.RIVERSTONE.get());
            SectionedItems.addItem(naturalBlocksSection, EDStoneBlocks.DARK_RIVERSTONE.get());
            SectionedItems.addItem(naturalBlocksSection, EDStoneBlocks.WETSTONE.get());

            SectionedItems.addItem(oresAndMaterialsSection, EDNaturalBlocks.TIN_ORE);
            SectionedItems.addItem(oresAndMaterialsSection, EDNaturalBlocks.DEEPSLATE_TIN_ORE);

            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_OAK_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_OAK_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_SPRUCE_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_SPRUCE_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_BIRCH_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_BIRCH_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_JUNGLE_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_JUNGLE_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_ACACIA_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_ACACIA_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_DARK_OAK_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_DARK_OAK_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_MANGROVE_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_MANGROVE_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_CHERRY_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.STRIPPED_SMALL_CHERRY_LOG);
            SectionedItems.addItem(naturalBlocksSection, EDWalls.SMALL_CACTUS);

            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.RED_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.ORANGE_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.YELLOW_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.LIME_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.GREEN_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.CYAN_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.LIGHT_BLUE_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.BLUE_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.PURPLE_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.MAGENTA_COLORFUL_SAND);
            SectionedItems.addItem(naturalBlocksSection, EDSandBlocks.PINK_COLORFUL_SAND);


            /* Ores and Materials */
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.RAW_TIN);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.WHITE_SALT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.PINK_SALT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.TIN_INGOT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.BRONZE_INGOT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.STEEL_INGOT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.CAST_IRON_INGOT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.SINISTEEL_INGOT);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.COPPER_SHEET);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.GOLD_SHEET);
            SectionedItems.addItem(oresAndMaterialsSection, EDModItems.IRON_SHEET);


            /* Building Blocks */
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CHISELED_IRON);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_IRON);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_IRON_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_IRON_SLAB);

            SectionedItems.addItem(oresAndMaterialsSection, EDMetalBlocks.TIN_BLOCK);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CHISELED_TIN);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.TIN_GRATE);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_TIN);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_TIN_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_TIN_SLAB);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.TIN_DOOR);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.TIN_TRAPDOOR);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.TIN_BARS);

            SectionedItems.addItem(oresAndMaterialsSection, EDMetalBlocks.BRONZE_BLOCK);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CHISELED_BRONZE);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.BRONZE_GRATE);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_BRONZE);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_BRONZE_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.CUT_BRONZE_SLAB);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.BRONZE_DOOR);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.BRONZE_TRAPDOOR);
            SectionedItems.addItem(buildingBlocksSection, EDMetalBlocks.BRONZE_BARS);



            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_SLAB);
            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_WALL);

            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, RIVERSTONE_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, BIG_RIVERSTONE_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, BIG_RIVERSTONE_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, BIG_RIVERSTONE_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, BIG_RIVERSTONE_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_SLAB);
            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_WALL);

            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, DARK_RIVERSTONE_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, BIG_DARK_RIVERSTONE_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, BIG_DARK_RIVERSTONE_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, BIG_DARK_RIVERSTONE_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, BIG_DARK_RIVERSTONE_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, WETSTONE_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, WETSTONE_SLAB);
            SectionedItems.addItem(buildingBlocksSection, WETSTONE_WALL);

            SectionedItems.addItem(buildingBlocksSection, WETSTONE_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, WETSTONE_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, WETSTONE_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, WETSTONE_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, BIG_WETSTONE_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, BIG_WETSTONE_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, BIG_WETSTONE_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, BIG_WETSTONE_BRICK_WALL);


            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_SLAB);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_WALL);

            SectionedItems.addItem(buildingBlocksSection, CHISELED_WHITE_ROCK_SALT);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_PILLAR);

            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, WHITE_ROCK_SALT_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, SMOOTH_WHITE_ROCK_SALT);
            SectionedItems.addItem(buildingBlocksSection, SMOOTH_WHITE_ROCK_SALT_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, SMOOTH_WHITE_ROCK_SALT_SLAB);
            SectionedItems.addItem(buildingBlocksSection, SMOOTH_WHITE_ROCK_SALT_WALL);


            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_SLAB);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_WALL);

            SectionedItems.addItem(buildingBlocksSection, CHISELED_PINK_ROCK_SALT);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_PILLAR);

            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_BRICKS);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_BRICK_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_BRICK_SLAB);
            SectionedItems.addItem(buildingBlocksSection, PINK_ROCK_SALT_BRICK_WALL);

            SectionedItems.addItem(buildingBlocksSection, SMOOTH_PINK_ROCK_SALT);
            SectionedItems.addItem(buildingBlocksSection, SMOOTH_PINK_ROCK_SALT_STAIRS);
            SectionedItems.addItem(buildingBlocksSection, SMOOTH_PINK_ROCK_SALT_SLAB);
            SectionedItems.addItem(buildingBlocksSection, SMOOTH_PINK_ROCK_SALT_WALL);
        });
    }
}
