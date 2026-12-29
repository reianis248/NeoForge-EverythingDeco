package com.degroni.everything_deco.common.datagen.dataprovider;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.util.EDTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class EDBlockTagProvider extends BlockTagsProvider {
    public EDBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, EverythingDeco.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.NYLIUM)
                .add(EDNaturalBlocks.BLANCHED_NYLIUM.get());


        tag(BlockTags.LOGS_THAT_BURN)
                .add(EDWalls.SMALL_OAK_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_OAK_LOG.get())
                .add(EDWalls.SMALL_SPRUCE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get())
                .add(EDWalls.SMALL_BIRCH_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get())
                .add(EDWalls.SMALL_JUNGLE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get())
                .add(EDWalls.SMALL_ACACIA_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get())
                .add(EDWalls.SMALL_DARK_OAK_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get())
                .add(EDWalls.SMALL_MANGROVE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get())
                .add(EDWalls.SMALL_CHERRY_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get())
                .add(EDWalls.SMALL_CACTUS.get());


        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(EDWalls.SMALL_OAK_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_OAK_LOG.get())
                .add(EDWalls.SMALL_SPRUCE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get())
                .add(EDWalls.SMALL_BIRCH_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get())
                .add(EDWalls.SMALL_JUNGLE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get())
                .add(EDWalls.SMALL_ACACIA_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get())
                .add(EDWalls.SMALL_DARK_OAK_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get())
                .add(EDWalls.SMALL_MANGROVE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get())
                .add(EDWalls.SMALL_CHERRY_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get())
                .add(EDWalls.SMALL_CACTUS.get());


        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(EDSandBlocks.RED_COLORFUL_SAND.get())
                .add(EDSandBlocks.ORANGE_COLORFUL_SAND.get())
                .add(EDSandBlocks.YELLOW_COLORFUL_SAND.get())
                .add(EDSandBlocks.LIME_COLORFUL_SAND.get())
                .add(EDSandBlocks.GREEN_COLORFUL_SAND.get())
                .add(EDSandBlocks.CYAN_COLORFUL_SAND.get())
                .add(EDSandBlocks.LIGHT_BLUE_COLORFUL_SAND.get())
                .add(EDSandBlocks.BLUE_COLORFUL_SAND.get())
                .add(EDSandBlocks.PURPLE_COLORFUL_SAND.get())
                .add(EDSandBlocks.MAGENTA_COLORFUL_SAND.get())
                .add(EDSandBlocks.PINK_COLORFUL_SAND.get());


        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(EDMetalBlocks.CUT_IRON.get())
                .add(EDMetalBlocks.CUT_IRON_STAIRS.get())
                .add(EDMetalBlocks.CUT_IRON_SLAB.get())
                .add(EDMetalBlocks.CHISELED_IRON.get())

                .add(EDMetalBlocks.TIN_BLOCK.get())
                .add(EDMetalBlocks.CUT_TIN.get())
                .add(EDMetalBlocks.CUT_TIN_STAIRS.get())
                .add(EDMetalBlocks.CUT_TIN_SLAB.get())
                .add(EDMetalBlocks.CHISELED_TIN.get())
                .add(EDMetalBlocks.TIN_GRATE.get())
                .add(EDMetalBlocks.TIN_DOOR.get())
                .add(EDMetalBlocks.TIN_TRAPDOOR.get())
                .add(EDMetalBlocks.TIN_BARS.get())

                .add(EDMetalBlocks.BRONZE_BLOCK.get())
                .add(EDMetalBlocks.CUT_BRONZE.get())
                .add(EDMetalBlocks.CUT_BRONZE_STAIRS.get())
                .add(EDMetalBlocks.CUT_BRONZE_SLAB.get())
                .add(EDMetalBlocks.CHISELED_BRONZE.get())
                .add(EDMetalBlocks.BRONZE_GRATE.get())
                .add(EDMetalBlocks.BRONZE_DOOR.get())
                .add(EDMetalBlocks.BRONZE_TRAPDOOR.get())
                .add(EDMetalBlocks.BRONZE_BARS.get())

                .add(EDBuildingBlocks.COBBLESTONE_BRICKS.get())
                .add(EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get())
                .add(EDWalls.COBBLESTONE_BRICK_WALL.get())

                .add(EDBuildingBlocks.DEEPSLATE_BRICKS.get())
                .add(EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get())
                .add(EDWalls.DEEPSLATE_BRICK_WALL.get())

                .add(EDBuildingBlocks.BLACKSTONE_BRICKS.get())
                .add(EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get())
                .add(EDWalls.BLACKSTONE_BRICK_WALL.get())

                .add(EDStoneBlocks.RIVERSTONE.get())
                .add(EDBuildingBlocks.RIVERSTONE_STAIRS.get())
                .add(EDBuildingBlocks.RIVERSTONE_SLAB.get())
                .add(EDWalls.RIVERSTONE_WALL.get())

                .add(EDBuildingBlocks.RIVERSTONE_BRICKS.get())
                .add(EDBuildingBlocks.RIVERSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB.get())
                .add(EDWalls.RIVERSTONE_BRICK_WALL.get())

                .add(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get())
                .add(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB.get())
                .add(EDWalls.BIG_RIVERSTONE_BRICK_WALL.get())

                .add(EDStoneBlocks.DARK_RIVERSTONE.get())
                .add(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS.get())
                .add(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get())
                .add(EDWalls.DARK_RIVERSTONE_WALL.get())

                .add(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get())
                .add(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB.get())
                .add(EDWalls.DARK_RIVERSTONE_BRICK_WALL.get())

                .add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get())
                .add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB.get())
                .add(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL.get())

                .add(EDStoneBlocks.WETSTONE.get())
                .add(EDBuildingBlocks.WETSTONE_STAIRS.get())
                .add(EDBuildingBlocks.WETSTONE_SLAB.get())
                .add(EDWalls.WETSTONE_WALL.get())

                .add(EDBuildingBlocks.WETSTONE_BRICKS.get())
                .add(EDBuildingBlocks.WETSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.WETSTONE_BRICK_SLAB.get())
                .add(EDWalls.WETSTONE_BRICK_WALL.get())

                .add(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get())
                .add(EDBuildingBlocks.BIG_WETSTONE_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB.get())
                .add(EDWalls.BIG_WETSTONE_BRICK_WALL.get())


                .add(EDBuildingBlocks.WHITE_ROCK_SALT.get())
                .add(EDBuildingBlocks.WHITE_ROCK_SALT_STAIRS.get())
                .add(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB.get())
                .add(EDWalls.WHITE_ROCK_SALT_WALL.get())

                .add(EDBuildingBlocks.CHISELED_WHITE_ROCK_SALT.get())
                .add(EDBuildingBlocks.WHITE_ROCK_SALT_PILLAR.get())

                .add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get())
                .add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB.get())
                .add(EDWalls.WHITE_ROCK_SALT_BRICK_WALL.get())

                .add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get())
                .add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_STAIRS.get())
                .add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB.get())
                .add(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL.get())


                .add(EDBuildingBlocks.PINK_ROCK_SALT.get())
                .add(EDBuildingBlocks.PINK_ROCK_SALT_STAIRS.get())
                .add(EDBuildingBlocks.PINK_ROCK_SALT_SLAB.get())
                .add(EDWalls.PINK_ROCK_SALT_WALL.get())

                .add(EDBuildingBlocks.CHISELED_PINK_ROCK_SALT.get())
                .add(EDBuildingBlocks.PINK_ROCK_SALT_PILLAR.get())

                .add(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get())
                .add(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_STAIRS.get())
                .add(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB.get())
                .add(EDWalls.PINK_ROCK_SALT_BRICK_WALL.get())

                .add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get())
                .add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_STAIRS.get())
                .add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB.get())
                .add(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL.get())


                .add(EDNaturalBlocks.TIN_ORE.get())
                .add(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get());


        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(EDNaturalBlocks.TIN_ORE.get())
                .add(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get())

                .add(EDMetalBlocks.TIN_BLOCK.get())
                .add(EDMetalBlocks.CUT_TIN.get())
                .add(EDMetalBlocks.CUT_TIN_STAIRS.get())
                .add(EDMetalBlocks.CUT_TIN_SLAB.get())
                .add(EDMetalBlocks.CHISELED_TIN.get())
                .add(EDMetalBlocks.TIN_GRATE.get())
                .add(EDMetalBlocks.TIN_DOOR.get())
                .add(EDMetalBlocks.TIN_TRAPDOOR.get())
                .add(EDMetalBlocks.TIN_BARS.get())

                .add(EDMetalBlocks.BRONZE_BLOCK.get())
                .add(EDMetalBlocks.CUT_BRONZE.get())
                .add(EDMetalBlocks.CUT_BRONZE_STAIRS.get())
                .add(EDMetalBlocks.CUT_BRONZE_SLAB.get())
                .add(EDMetalBlocks.CHISELED_BRONZE.get())
                .add(EDMetalBlocks.BRONZE_GRATE.get())
                .add(EDMetalBlocks.BRONZE_DOOR.get())
                .add(EDMetalBlocks.BRONZE_TRAPDOOR.get())
                .add(EDMetalBlocks.BRONZE_BARS.get());


        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(EDMetalBlocks.CUT_IRON.get())
                .add(EDMetalBlocks.CUT_IRON_STAIRS.get())
                .add(EDMetalBlocks.CUT_IRON_SLAB.get())
                .add(EDMetalBlocks.CHISELED_IRON.get())


                .add(EDMetalBlocks.TIN_BLOCK.get())
                .add(EDMetalBlocks.CUT_TIN.get())
                .add(EDMetalBlocks.CUT_TIN_STAIRS.get())
                .add(EDMetalBlocks.CUT_TIN_SLAB.get())
                .add(EDMetalBlocks.CHISELED_TIN.get())
                .add(EDMetalBlocks.TIN_GRATE.get())
                .add(EDMetalBlocks.TIN_DOOR.get())
                .add(EDMetalBlocks.TIN_TRAPDOOR.get())
                .add(EDMetalBlocks.TIN_BARS.get());


        tag(BlockTags.WALLS)
                .add(EDWalls.SMALL_OAK_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_OAK_LOG.get())
                .add(EDWalls.SMALL_SPRUCE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get())
                .add(EDWalls.SMALL_BIRCH_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get())
                .add(EDWalls.SMALL_JUNGLE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get())
                .add(EDWalls.SMALL_ACACIA_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get())
                .add(EDWalls.SMALL_DARK_OAK_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get())
                .add(EDWalls.SMALL_MANGROVE_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get())
                .add(EDWalls.SMALL_CHERRY_LOG.get())
                .add(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get())
                .add(EDWalls.SMALL_CACTUS.get())


                .add(EDWalls.COBBLESTONE_BRICK_WALL.get())
                .add(EDWalls.DEEPSLATE_BRICK_WALL.get())
                .add(EDWalls.BLACKSTONE_BRICK_WALL.get())

                .add(EDWalls.RIVERSTONE_WALL.get())
                .add(EDWalls.RIVERSTONE_BRICK_WALL.get())
                .add(EDWalls.BIG_RIVERSTONE_BRICK_WALL.get())

                .add(EDWalls.DARK_RIVERSTONE_WALL.get())
                .add(EDWalls.DARK_RIVERSTONE_BRICK_WALL.get())
                .add(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL.get())

                .add(EDWalls.WETSTONE_WALL.get())
                .add(EDWalls.WETSTONE_BRICK_WALL.get())
                .add(EDWalls.BIG_WETSTONE_BRICK_WALL.get())

                .add(EDWalls.WHITE_ROCK_SALT_WALL.get())
                .add(EDWalls.WHITE_ROCK_SALT_BRICK_WALL.get())
                .add(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL.get())
                .add(EDWalls.PINK_ROCK_SALT_WALL.get())
                .add(EDWalls.PINK_ROCK_SALT_BRICK_WALL.get())
                .add(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL.get());

        tag(EDTags.Blocks.RIVER_REPLACEABLES)
                .addTag(BlockTags.BASE_STONE_OVERWORLD)
                .addTag(BlockTags.DIRT)
                .addTag(BlockTags.SAND)
                .add(Blocks.GRAVEL)
                .add(Blocks.CLAY);
    }
}
