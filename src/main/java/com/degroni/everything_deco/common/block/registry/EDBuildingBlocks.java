package com.degroni.everything_deco.common.block.registry;

import com.boundedteam.cogwork.common.properties.holder.CogworkMapColor;
import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.boundedteam.cogwork.common.properties.CogworkBlockProperties.*;

public class EDBuildingBlocks {
    public static final DeferredRegister.Blocks BUILDINGBLOCK = DeferredRegister.createBlocks(EverythingDeco.MOD_ID);

    /* Vanilla */
    public static final DeferredBlock<Block> COBBLESTONE_BRICKS = registerBuildingBlock(
            "cobblestone_bricks",
            () -> new Block(stoneProperties()));
    public static final DeferredBlock<StairBlock> COBBLESTONE_BRICK_STAIRS = registerBuildingBlock(
            "cobblestone_brick_stairs",
            () -> new StairBlock(EDBuildingBlocks.COBBLESTONE_BRICKS.get().defaultBlockState(), stoneProperties()));
    public static final DeferredBlock<SlabBlock> COBBLESTONE_BRICK_SLAB = registerBuildingBlock(
            "cobblestone_brick_slab",
            () -> new SlabBlock(stoneProperties()));
    public static final DeferredBlock<Block> DEEPSLATE_BRICKS = registerBuildingBlock(
            "deepslate_bricks",
            () -> new Block(deepslateProperties()));
    public static final DeferredBlock<StairBlock> DEEPSLATE_BRICK_STAIRS = registerBuildingBlock(
            "deepslate_brick_stairs",
            () -> new StairBlock(EDBuildingBlocks.DEEPSLATE_BRICKS.get().defaultBlockState(), deepslateProperties()));
    public static final DeferredBlock<SlabBlock> DEEPSLATE_BRICK_SLAB = registerBuildingBlock(
            "deepslate_bricks_slab",
            () -> new SlabBlock(deepslateProperties()));
    public static final DeferredBlock<Block> BLACKSTONE_BRICKS = registerBuildingBlock(
            "blackstone_bricks",
            () -> new Block(blackstoneProperties()));
    public static final DeferredBlock<StairBlock> BLACKSTONE_BRICK_STAIRS = registerBuildingBlock(
            "blackstone_brick_stairs",
            () -> new StairBlock(EDBuildingBlocks.BLACKSTONE_BRICKS.get().defaultBlockState(), blackstoneProperties()));
    public static final DeferredBlock<SlabBlock> BLACKSTONE_BRICK_SLAB = registerBuildingBlock(
            "blackstone_brick_slab",
            () -> new SlabBlock(blackstoneProperties()));


    /* Riverstone */
    public static final DeferredBlock<StairBlock> RIVERSTONE_STAIRS = registerBuildingBlock(
            "riverstone_stairs",
            () -> new StairBlock(EDStoneBlocks.RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<SlabBlock> RIVERSTONE_SLAB = registerBuildingBlock(
            "riverstone_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));

    /* Riverstone Bricks */
    public static final DeferredBlock<Block> RIVERSTONE_BRICKS = registerBuildingBlock(
            "riverstone_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<StairBlock> RIVERSTONE_BRICK_STAIRS = registerBuildingBlock(
            "riverstone_brick_stairs",
            () -> new StairBlock(EDStoneBlocks.RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<SlabBlock> RIVERSTONE_BRICK_SLAB = registerBuildingBlock(
            "riverstone_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));

    /* Big Riverstone Bricks */
    public static final DeferredBlock<Block> BIG_RIVERSTONE_BRICKS = registerBuildingBlock(
            "big_riverstone_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<StairBlock> BIG_RIVERSTONE_BRICK_STAIRS = registerBuildingBlock(
            "big_riverstone_brick_stairs",
            () -> new StairBlock(EDStoneBlocks.RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<SlabBlock> BIG_RIVERSTONE_BRICK_SLAB = registerBuildingBlock(
            "big_riverstone_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));


    /* Dark Riverstone */
    public static final DeferredBlock<StairBlock> DARK_RIVERSTONE_STAIRS = registerBuildingBlock(
            "dark_riverstone_stairs",
            () -> new StairBlock(EDStoneBlocks.DARK_RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> DARK_RIVERSTONE_SLAB = registerBuildingBlock(
            "dark_riverstone_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));

    /* Dark Riverstone Bricks */
    public static final DeferredBlock<Block> DARK_RIVERSTONE_BRICKS = registerBuildingBlock(
            "dark_riverstone_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<StairBlock> DARK_RIVERSTONE_BRICK_STAIRS = registerBuildingBlock(
            "dark_riverstone_brick_stairs",
            () -> new StairBlock(EDStoneBlocks.DARK_RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> DARK_RIVERSTONE_BRICK_SLAB = registerBuildingBlock(
            "dark_riverstone_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));

    /* Big Dark Riverstone Bricks */
    public static final DeferredBlock<Block> BIG_DARK_RIVERSTONE_BRICKS = registerBuildingBlock(
            "big_dark_riverstone_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<StairBlock> BIG_DARK_RIVERSTONE_BRICK_STAIRS = registerBuildingBlock(
            "big_dark_riverstone_brick_stairs",
            () -> new StairBlock(EDStoneBlocks.DARK_RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> BIG_DARK_RIVERSTONE_BRICK_SLAB = registerBuildingBlock(
            "big_dark_riverstone_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));


    /* Wetstone */
    public static final DeferredBlock<StairBlock> WETSTONE_STAIRS = registerBuildingBlock(
            "wetstone_stairs",
            () -> new StairBlock(EDStoneBlocks.WETSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> WETSTONE_SLAB = registerBuildingBlock(
            "wetstone_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));

    /* Wetstone Bricks */
    public static final DeferredBlock<Block> WETSTONE_BRICKS = registerBuildingBlock(
            "wetstone_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<StairBlock> WETSTONE_BRICK_STAIRS = registerBuildingBlock(
            "wetstone_brick_stairs",
            () -> new StairBlock(EDStoneBlocks.WETSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> WETSTONE_BRICK_SLAB = registerBuildingBlock(
            "wetstone_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));

    /* Big Wetstone Bricks */
    public static final DeferredBlock<Block> BIG_WETSTONE_BRICKS = registerBuildingBlock(
            "big_wetstone_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<StairBlock> BIG_WETSTONE_BRICK_STAIRS = registerBuildingBlock(
            "big_wetstone_brick_stairs",
            () -> new StairBlock(EDStoneBlocks.WETSTONE.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> BIG_WETSTONE_BRICK_SLAB = registerBuildingBlock(
            "big_wetstone_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));



    public static final DeferredBlock<Block> WHITE_ROCK_SALT = registerBuildingBlock(
            "white_rock_salt",
            () -> new Block(calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<StairBlock> WHITE_ROCK_SALT_STAIRS = registerBuildingBlock(
            "white_rock_salt_stairs",
            () -> new StairBlock(EDBuildingBlocks.WHITE_ROCK_SALT.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<SlabBlock> WHITE_ROCK_SALT_SLAB = registerBuildingBlock(
            "white_rock_salt_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.CALCITE)));

    public static final DeferredBlock<Block> CHISELED_WHITE_ROCK_SALT = registerBuildingBlock(
            "chiseled_white_rock_salt",
            () -> new Block(calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<RotatedPillarBlock> WHITE_ROCK_SALT_PILLAR = registerBuildingBlock(
            "white_rock_salt_pillar",
            () -> new RotatedPillarBlock(calciteStoneProperties(CogworkMapColor.CALCITE)));

    public static final DeferredBlock<Block> WHITE_ROCK_SALT_BRICKS = registerBuildingBlock(
            "white_rock_salt_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<StairBlock> WHITE_ROCK_SALT_BRICK_STAIRS = registerBuildingBlock(
            "white_rock_salt_brick_stairs",
            () -> new StairBlock(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<SlabBlock> WHITE_ROCK_SALT_BRICK_SLAB = registerBuildingBlock(
            "white_rock_salt_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.CALCITE)));

    public static final DeferredBlock<Block> SMOOTH_WHITE_ROCK_SALT = registerBuildingBlock(
            "smooth_white_rock_salt",
            () -> new Block(calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<StairBlock> SMOOTH_WHITE_ROCK_SALT_STAIRS = registerBuildingBlock(
            "smooth_white_rock_salt_stairs",
            () -> new StairBlock(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<SlabBlock> SMOOTH_WHITE_ROCK_SALT_SLAB = registerBuildingBlock(
            "smooth_white_rock_salt_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.CALCITE)));


    public static final DeferredBlock<Block> PINK_ROCK_SALT = registerBuildingBlock(
            "pink_rock_salt",
            () -> new Block(calciteStoneProperties(CogworkMapColor.PINK_SAND)));
    public static final DeferredBlock<StairBlock> PINK_ROCK_SALT_STAIRS = registerBuildingBlock(
            "pink_rock_salt_stairs",
            () -> new StairBlock(EDBuildingBlocks.PINK_ROCK_SALT.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.PINK_SAND)));
    public static final DeferredBlock<SlabBlock> PINK_ROCK_SALT_SLAB = registerBuildingBlock(
            "pink_rock_salt_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.PINK_SAND)));

    public static final DeferredBlock<Block> CHISELED_PINK_ROCK_SALT = registerBuildingBlock(
            "chiseled_pink_rock_salt",
            () -> new Block(calciteStoneProperties(CogworkMapColor.PINK_SAND)));
    public static final DeferredBlock<RotatedPillarBlock> PINK_ROCK_SALT_PILLAR = registerBuildingBlock(
            "pink_rock_salt_pillar",
            () -> new RotatedPillarBlock(calciteStoneProperties(CogworkMapColor.PINK_SAND)));

    public static final DeferredBlock<Block> PINK_ROCK_SALT_BRICKS = registerBuildingBlock(
            "pink_rock_salt_bricks",
            () -> new Block(calciteStoneProperties(CogworkMapColor.PINK_SAND)));
    public static final DeferredBlock<StairBlock> PINK_ROCK_SALT_BRICK_STAIRS = registerBuildingBlock(
            "pink_rock_salt_brick_stairs",
            () -> new StairBlock(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<SlabBlock> PINK_ROCK_SALT_BRICK_SLAB = registerBuildingBlock(
            "pink_rock_salt_brick_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.PINK_SAND)));

    public static final DeferredBlock<Block> SMOOTH_PINK_ROCK_SALT = registerBuildingBlock(
            "smooth_pink_rock_salt",
            () -> new Block(calciteStoneProperties(CogworkMapColor.PINK_SAND)));
    public static final DeferredBlock<StairBlock> SMOOTH_PINK_ROCK_SALT_STAIRS = registerBuildingBlock(
            "smooth_pink_rock_salt_stairs",
            () -> new StairBlock(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get().defaultBlockState(), calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<SlabBlock> SMOOTH_PINK_ROCK_SALT_SLAB = registerBuildingBlock(
            "smooth_pink_rock_salt_slab",
            () -> new SlabBlock(calciteStoneProperties(CogworkMapColor.PINK_SAND)));




    private static <T extends Block> DeferredBlock<T> registerBuildingBlock(String name, Supplier<T> block) {
            DeferredBlock<T> toReturn = BUILDINGBLOCK.register(name, block);
            registerBlockItem(name, toReturn);
            return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        EDModItems.ITEM.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BUILDINGBLOCK.register(eventBus);
    }
}
