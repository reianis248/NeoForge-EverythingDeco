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
        add(Blocks.DEEPSLATE_BRICKS, "Big Deepslate Bricks");
        add(Blocks.DEEPSLATE_BRICK_STAIRS, "Big Deepslate Brick Stairs");
        add(Blocks.DEEPSLATE_BRICK_SLAB, "Big Deepslate Brick Slab");
        add(Blocks.DEEPSLATE_BRICK_WALL, "Big Deepslate Brick Wall");


        add(EDNaturalBlocks.BLANCHED_NYLIUM.get(), "Blanched Nylium");
        add(EDNaturalBlocks.LIGHT_MUD.get(), "Light Mud");
        add(EDNaturalBlocks.MUD.get(), "Mud");

        add(EDNaturalBlocks.TIN_ORE.get(), "Tin Ore");
        add(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get(), "Deepslate Tin Ore");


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

        add(EDSandBlocks.RED_COLORFUL_SAND.get(), "Red Colorful Sand");
        add(EDSandBlocks.ORANGE_COLORFUL_SAND.get(), "Orange Colorful Sand");
        add(EDSandBlocks.YELLOW_COLORFUL_SAND.get(), "Yellow Colorful Sand");
        add(EDSandBlocks.LIME_COLORFUL_SAND.get(), "Lime Colorful Sand");
        add(EDSandBlocks.GREEN_COLORFUL_SAND.get(), "Green Colorful Sand");
        add(EDSandBlocks.CYAN_COLORFUL_SAND.get(), "Cyan Colorful Sand");
        add(EDSandBlocks.LIGHT_BLUE_COLORFUL_SAND.get(), "Light Blue Colorful Sand");
        add(EDSandBlocks.BLUE_COLORFUL_SAND.get(), "Blue Colorful Sand");
        add(EDSandBlocks.PURPLE_COLORFUL_SAND.get(), "Purple Colorful Sand");
        add(EDSandBlocks.MAGENTA_COLORFUL_SAND.get(), "Magenta Colorful Sand");
        add(EDSandBlocks.PINK_COLORFUL_SAND.get(), "Pink Colorful Sand");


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


        add(EDBuildingBlocks.COBBLESTONE_BRICKS.get(), "Cobblestone Bricks");
        add(EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS.get(), "Cobblestone Brick Stairs");
        add(EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get(), "Cobblestone Brick Slab");
        add(EDWalls.COBBLESTONE_BRICK_WALL.get(), "Cobblestone Brick Wall");

        add(EDBuildingBlocks.DEEPSLATE_BRICKS.get(), "Deepslate Bricks");
        add(EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS.get(), "Deepslate Brick Stairs");
        add(EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get(), "Deepslate Brick Slab");
        add(EDWalls.DEEPSLATE_BRICK_WALL.get(), "Deepslate Brick Wall");

        add(EDBuildingBlocks.BLACKSTONE_BRICKS.get(), "Blackstone Bricks");
        add(EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS.get(), "Blackstone Brick Stairs");
        add(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get(), "Blackstone Brick Slab");
        add(EDWalls.BLACKSTONE_BRICK_WALL.get(), "Blackstone Brick Wall");


        add(EDStoneBlocks.RIVERSTONE.get(), "Riverstone");
        add(EDBuildingBlocks.RIVERSTONE_STAIRS.get(), "Riverstone Stairs");
        add(EDBuildingBlocks.RIVERSTONE_SLAB.get(), "Riverstone Slab");
        add(EDWalls.RIVERSTONE_WALL.get(), "Riverstone Wall");

        add(EDBuildingBlocks.RIVERSTONE_BRICKS.get(), "Riverstone Bricks");
        add(EDBuildingBlocks.RIVERSTONE_BRICK_STAIRS.get(), "Riverstone Brick Stairs");
        add(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB.get(), "Riverstone Brick Slab");
        add(EDWalls.RIVERSTONE_BRICK_WALL.get(), "Riverstone Brick Wall");

        add(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get(), "Big Riverstone Bricks");
        add(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_STAIRS.get(), "Big Riverstone Brick Stairs");
        add(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB.get(), "Big Riverstone Brick Slab");
        add(EDWalls.BIG_RIVERSTONE_BRICK_WALL.get(), "Big Riverstone Brick Wall");


        add(EDStoneBlocks.DARK_RIVERSTONE.get(), "Dark Riverstone");
        add(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS.get(), "Dark Riverstone Stairs");
        add(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get(), "Dark Riverstone Slab");
        add(EDWalls.DARK_RIVERSTONE_WALL.get(), "Dark Riverstone Wall");

        add(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get(), "Dark Riverstone Bricks");
        add(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_STAIRS.get(), "Dark Riverstone Brick Stairs");
        add(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB.get(), "Dark Riverstone Brick Slab");
        add(EDWalls.DARK_RIVERSTONE_BRICK_WALL.get(), "Dark Riverstone Brick Wall");

        add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get(), "Big Dark Riverstone Bricks");
        add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_STAIRS.get(), "Big Dark Riverstone Brick Stairs");
        add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB.get(), "Big Dark Riverstone Brick Slab");
        add(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL.get(), "Big Dark Riverstone Brick Wall");


        add(EDStoneBlocks.WETSTONE.get(), "Wetstone");
        add(EDBuildingBlocks.WETSTONE_STAIRS.get(), "Wetstone Stairs");
        add(EDBuildingBlocks.WETSTONE_SLAB.get(), "Wetstone Slab");
        add(EDWalls.WETSTONE_WALL.get(), "Wetstone Wall");

        add(EDBuildingBlocks.WETSTONE_BRICKS.get(), "Wetstone Bricks");
        add(EDBuildingBlocks.WETSTONE_BRICK_STAIRS.get(), "Wetstone Brick Stairs");
        add(EDBuildingBlocks.WETSTONE_BRICK_SLAB.get(), "Wetstone Brick Slab");
        add(EDWalls.WETSTONE_BRICK_WALL.get(), "Wetstone Brick Wall");

        add(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get(), "Big Wetstone Bricks");
        add(EDBuildingBlocks.BIG_WETSTONE_BRICK_STAIRS.get(), "Big Wetstone Brick Stairs");
        add(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB.get(), "Big Wetstone Brick Slab");
        add(EDWalls.BIG_WETSTONE_BRICK_WALL.get(), "Big Wetstone Brick Wall");


        add(EDBuildingBlocks.WHITE_ROCK_SALT.get(), "White Rock Salt");
        add(EDBuildingBlocks.WHITE_ROCK_SALT_STAIRS.get(), "White Rock Salt Stairs");
        add(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB.get(), "White Rock Salt Slab");
        add(EDWalls.WHITE_ROCK_SALT_WALL.get(), "White Rock Salt Wall");

        add(EDBuildingBlocks.CHISELED_WHITE_ROCK_SALT.get(), "Chiseled White Rock Salt");
        add(EDBuildingBlocks.WHITE_ROCK_SALT_PILLAR.get(), "White Rock Salt Pillar");

        add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get(), "White Rock Salt Bricks");
        add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_STAIRS.get(), "White Rock Salt Brick Stairs");
        add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB.get(), "White Rock Salt Brick Slab");
        add(EDWalls.WHITE_ROCK_SALT_BRICK_WALL.get(), "White Rock Salt Brick Wall");

        add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get(), "Smooth White Rock Salt");
        add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_STAIRS.get(), "Smooth White Rock Salt Stairs");
        add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB.get(), "Smooth White Rock Salt Slab");
        add(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL.get(), "Smooth White Rock Salt Wall");


        add(EDBuildingBlocks.PINK_ROCK_SALT.get(), "Pink Rock Salt");
        add(EDBuildingBlocks.PINK_ROCK_SALT_STAIRS.get(), "Pink Rock Salt Stairs");
        add(EDBuildingBlocks.PINK_ROCK_SALT_SLAB.get(), "Pink Rock Salt Slab");
        add(EDWalls.PINK_ROCK_SALT_WALL.get(), "Pink Rock Salt Wall");

        add(EDBuildingBlocks.CHISELED_PINK_ROCK_SALT.get(), "Chiseled Pink Rock Salt");
        add(EDBuildingBlocks.PINK_ROCK_SALT_PILLAR.get(), "Pink Rock Salt Pillar");

        add(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get(), "Pink Rock Salt Bricks");
        add(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_STAIRS.get(), "Pink Rock Salt Brick Stairs");
        add(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB.get(), "Pink Rock Salt Brick Slab");
        add(EDWalls.PINK_ROCK_SALT_BRICK_WALL.get(), "Pink Rock Salt Brick Wall");

        add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get(), "Smooth Pink Rock Salt Salt");
        add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_STAIRS.get(), "Smooth Pink Rock Salt Stairs");
        add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB.get(), "Smooth Pink Rock Salt Slab");
        add(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL.get(), "Smooth Pink Rock Salt Wall");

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
