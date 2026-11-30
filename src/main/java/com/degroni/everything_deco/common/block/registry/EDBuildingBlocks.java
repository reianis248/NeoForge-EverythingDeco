package com.degroni.everything_deco.common.block.registry;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.properties.EDMapColor;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.degroni.everything_deco.common.block.properties.EDBlockProperties.blackstoneProperties;
import static com.degroni.everything_deco.common.block.properties.EDBlockProperties.calciteStoneProperties;

public class EDBuildingBlocks {
    public static final DeferredRegister.Blocks BUILDINGBLOCK = DeferredRegister.createBlocks(EverythingDeco.MOD_ID);

    public static final DeferredBlock<Block> BLACKSTONE_BRICKS = registerBuildingBlock(
            "blackstone_bricks",
            () -> new Block(blackstoneProperties()));
    public static final DeferredBlock<StairBlock> BLACKSTONE_BRICKS_STAIRS = registerBuildingBlock(
            "blackstone_bricks_stairs",
            () -> new StairBlock(EDBuildingBlocks.BLACKSTONE_BRICKS.get().defaultBlockState(), blackstoneProperties()));
    public static final DeferredBlock<SlabBlock> BLACKSTONE_BRICKS_SLAB = registerBuildingBlock(
            "blackstone_bricks_slab",
            () -> new SlabBlock(blackstoneProperties()));



    public static final DeferredBlock<StairBlock> RIVERSTONE_STAIRS = registerBuildingBlock(
            "riverstone_stairs",
            () -> new StairBlock(EDStoneBlocks.RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(EDMapColor.RIVERSTONE)));
    public static final DeferredBlock<SlabBlock> RIVERSTONE_SLAB = registerBuildingBlock(
            "riverstone_slab",
            () -> new SlabBlock(calciteStoneProperties(EDMapColor.RIVERSTONE)));

    public static final DeferredBlock<Block> RIVERSTONE_BRICKS = registerBuildingBlock(
            "riverstone_bricks",
            () -> new Block(calciteStoneProperties(EDMapColor.RIVERSTONE)));
    public static final DeferredBlock<StairBlock> RIVERSTONE_BRICKS_STAIRS = registerBuildingBlock(
            "riverstone_bricks_stairs",
            () -> new StairBlock(EDStoneBlocks.RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(EDMapColor.RIVERSTONE)));
    public static final DeferredBlock<SlabBlock> RIVERSTONE_BRICKS_SLAB = registerBuildingBlock(
            "riverstone_bricks_slab",
            () -> new SlabBlock(calciteStoneProperties(EDMapColor.RIVERSTONE)));

    public static final DeferredBlock<Block> BIG_RIVERSTONE_BRICKS = registerBuildingBlock(
            "big_riverstone_bricks",
            () -> new Block(calciteStoneProperties(EDMapColor.RIVERSTONE)));
    public static final DeferredBlock<StairBlock> BIG_RIVERSTONE_BRICKS_STAIRS = registerBuildingBlock(
            "big_riverstone_bricks_stairs",
            () -> new StairBlock(EDStoneBlocks.RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(EDMapColor.RIVERSTONE)));
    public static final DeferredBlock<SlabBlock> BIG_RIVERSTONE_BRICKS_SLAB = registerBuildingBlock(
            "big_riverstone_bricks_slab",
            () -> new SlabBlock(calciteStoneProperties(EDMapColor.RIVERSTONE)));



    public static final DeferredBlock<StairBlock> DARK_RIVERSTONE_STAIRS = registerBuildingBlock(
            "dark_riverstone_stairs",
            () -> new StairBlock(EDStoneBlocks.DARK_RIVERSTONE.get().defaultBlockState(), calciteStoneProperties(EDMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> DARK_RIVERSTONE_SLAB = registerBuildingBlock(
            "dark_riverstone_slab",
            () -> new SlabBlock(calciteStoneProperties(EDMapColor.DARKSTONE)));



    public static final DeferredBlock<StairBlock> WETSTONE_STAIRS = registerBuildingBlock(
            "wetstone_stairs",
            () -> new StairBlock(EDStoneBlocks.WETSTONE.get().defaultBlockState(), calciteStoneProperties(EDMapColor.DARKSTONE)));
    public static final DeferredBlock<SlabBlock> WETSTONE_SLAB = registerBuildingBlock(
            "wetstone_slab",
            () -> new SlabBlock(calciteStoneProperties(EDMapColor.DARKSTONE)));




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
