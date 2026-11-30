package com.degroni.everything_deco.common.datagen.dataprovider.lang;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class EDLanguageProviderEnglish extends LanguageProvider {
    public EDLanguageProviderEnglish(PackOutput output, String locale) {
        super(output, EverythingDeco.MOD_ID, "en_us");
    }

    @Override protected void addTranslations() {
        add("itemGroup.everything_deco", "Everything Deco");
        add("section.everything_deco.natural_blocks", "Natural Blocks");
        add("section.everything_deco.ores_and_materials", "Ores and Materials");
        add("section.everything_deco.building_blocks", "Building Blocks");
        add("section.everything_deco.wall_blocks", "Wall Blocks");
        add("section.everything_deco.misc", "Misc");
        add(Blocks.MUD, "Dark Mud");
        add(Blocks.MUDDY_MANGROVE_ROOTS, "Dark Muddy Mangrove Roots");

        add(EDNaturalBlocks.BLANCHED_NYLIUM.get(), "Blanched Nylium");
        add(EDNaturalBlocks.LIGHT_MUD.get(), "Light Mud");
        add(EDNaturalBlocks.MUD.get(), "Mud");

        add(EDNaturalBlocks.TIN_ORE.get(), "Tin Ore");
        add(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get(), "Deepslate Tin Ore");

        /* Walls */
        add(EDWalls.SMALL_OAK_LOG.get(), "Small Oak Log");
        add(EDWalls.STRIPPED_SMALL_OAK_LOG.get(), "Stripped Small Oak Log");
        add(EDWalls.SMALL_SPRUCE_LOG.get(), "Small Spruce Log");
        add(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get(), "Stripped Small Spruce Log");
        add(EDWalls.SMALL_BIRCH_LOG.get(), "Small Birch Log");
        add(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get(), "Stripped Small Birch Log");
        add(EDWalls.SMALL_JUNGLE_LOG.get(), "Small Jungle Log");
        add(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get(), "Stripped Small Jungle Log");
        add(EDWalls.SMALL_ACACIA_LOG.get(), "Small Acacia Log");
        add(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get(), "Stripped Small Acacia Log");
        add(EDWalls.SMALL_DARK_OAK_LOG.get(), "Small Dark Oak Log");
        add(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get(), "Stripped Small Dark Oak Log");
        add(EDWalls.SMALL_MANGROVE_LOG.get(), "Small Mangrove Log");
        add(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get(), "Stripped Small Mangrove Log");
        add(EDWalls.SMALL_CHERRY_LOG.get(), "Small Cherry Log");
        add(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get(), "Stripped Small Cherry Log");
        add(EDWalls.SMALL_CACTUS.get(), "Small Cactus");

        add(EDMetalBlocks.CUT_IRON.get(), "Cut Iron");
        add(EDMetalBlocks.CUT_IRON_STAIRS.get(), "Cut Iron Stairs");
        add(EDMetalBlocks.CUT_IRON_SLAB.get(), "Cut Iron Slab");
        add(EDMetalBlocks.CHISELED_IRON.get(), "Chiseled Iron");
        add(EDMetalBlocks.TIN_BLOCK.get(), "Block of Tin");
        add(EDMetalBlocks.CUT_TIN.get(), "Cut Tin");
        add(EDMetalBlocks.CUT_TIN_STAIRS.get(), "Cut Tin Stairs");
        add(EDMetalBlocks.CUT_TIN_SLAB.get(), "Cut Tin Slab");
        add(EDMetalBlocks.CHISELED_TIN.get(), "Chiseled Tin");
        add(EDMetalBlocks.TIN_GRATE.get(), "Tin Grate");
        add(EDMetalBlocks.TIN_DOOR.get(), "Tin Door");
        add(EDMetalBlocks.TIN_TRAPDOOR.get(), "Tin Trapdoor");
        add(EDMetalBlocks.TIN_BARS.get(), "Tin Bars");
        add(EDMetalBlocks.BRONZE_BLOCK.get(), "Block of Bronze");
        add(EDMetalBlocks.CUT_BRONZE.get(), "Cut Bronze");
        add(EDMetalBlocks.CUT_BRONZE_STAIRS.get(), "Cut Bronze Stairs");
        add(EDMetalBlocks.CUT_BRONZE_SLAB.get(), "Cut Bronze Slab");
        add(EDMetalBlocks.CHISELED_BRONZE.get(), "Chiseled Bronze");
        add(EDMetalBlocks.BRONZE_GRATE.get(), "Bronze Grate");
        add(EDMetalBlocks.BRONZE_DOOR.get(), "Bronze Door");
        add(EDMetalBlocks.BRONZE_TRAPDOOR.get(), "Bronze Trapdoor");
        add(EDMetalBlocks.BRONZE_BARS.get(), "Bronze Bars");

        add(EDStoneBlocks.RIVERSTONE.get(), "Riverstone");
        add(EDBuildingBlocks.RIVERSTONE_STAIRS.get(), "Riverstone Stairs");
        add(EDBuildingBlocks.RIVERSTONE_SLAB.get(), "Riverstone Slab");
        add(EDWalls.RIVERSTONE_WALL.get(), "Riverstone Wall");

        add(EDStoneBlocks.DARK_RIVERSTONE.get(), "Dark Riverstone");
        add(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS.get(), "Dark Riverstone Stairs");
        add(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get(), "Dark Riverstone Slab");
        add(EDWalls.DARK_RIVERSTONE_WALL.get(), "Dark Riverstone Wall");

        add(EDStoneBlocks.WETSTONE.get(), "Wetstone");
        add(EDBuildingBlocks.WETSTONE_STAIRS.get(), "Wetstone Stairs");
        add(EDBuildingBlocks.WETSTONE_SLAB.get(), "Wetstone Slab");
        add(EDWalls.WETSTONE_WALL.get(), "Wetstone Wall");

        /* Items */
        add(EDModItems.WHITE_SALT.get(), "White Salt");
        add(EDModItems.PINK_SALT.get(), "Pink Salt");
        add(EDModItems.RAW_TIN.get(), "Raw Tin");
        add(EDModItems.TIN_INGOT.get(), "Tin Ingot");
        add(EDModItems.CAST_IRON_INGOT.get(), "Cast Iron Ingot");
        add(EDModItems.STEEL_INGOT.get(), "Steel Ingot");
        add(EDModItems.BRONZE_INGOT.get(), "Bronze Ingot");
        add(EDModItems.SINISTEEL_INGOT.get(), "Sinisteel Ingot");
        add(EDModItems.COPPER_SHEET.get(), "Copper Sheet");
        add(EDModItems.GOLD_SHEET.get(), "Gold Sheet");
        add(EDModItems.IRON_SHEET.get(), "Iron Sheet");
    }
}
