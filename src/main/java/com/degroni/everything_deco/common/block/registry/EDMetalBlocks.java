package com.degroni.everything_deco.common.block.registry;

import com.boundedteam.cogwork.common.properties.type.CogworkBlockSetType;
import com.degroni.everything_deco.EverythingDeco;
import com.boundedteam.cogwork.common.properties.holder.CogworkDoorBlock;
import com.boundedteam.cogwork.common.properties.holder.CogworkTrapDoorBlock;
import com.boundedteam.cogwork.common.properties.holder.CogworkMapColor;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.boundedteam.cogwork.common.properties.CogworkBlockProperties.*;

public class EDMetalBlocks {
    public static final DeferredRegister.Blocks METALBLOCK = DeferredRegister.createBlocks(EverythingDeco.MOD_ID);

    public static final DeferredBlock<Block> CUT_IRON = registerMetalBlock(
            "cut_iron",
            () -> new Block(ironProperties()));
    public static final DeferredBlock<StairBlock> CUT_IRON_STAIRS = registerMetalBlock(
            "cut_iron_stairs",
            () -> new StairBlock(EDMetalBlocks.CUT_IRON.get().defaultBlockState(),ironProperties()));
    public static final DeferredBlock<SlabBlock> CUT_IRON_SLAB = registerMetalBlock(
            "cut_iron_slab",
            () -> new SlabBlock(ironProperties()));
    public static final DeferredBlock<Block> CHISELED_IRON = registerMetalBlock(
            "chiseled_iron",
            () -> new Block(ironProperties()));


    public static final DeferredBlock<Block> TIN_BLOCK = registerMetalBlock(
            "tin_block",
            () ->new Block(tinProperties()));
    public static final DeferredBlock<Block> CUT_TIN = registerMetalBlock(
            "cut_tin",
            () -> new Block(tinProperties()));
    public static final DeferredBlock<StairBlock> CUT_TIN_STAIRS = registerMetalBlock(
            "cut_tin_stairs",
            () -> new StairBlock(EDMetalBlocks.CUT_TIN.get().defaultBlockState(), tinProperties()));
    public static final DeferredBlock<SlabBlock> CUT_TIN_SLAB = registerMetalBlock(
            "cut_tin_slab",
            () -> new SlabBlock(tinProperties()));
    public static final DeferredBlock<Block> CHISELED_TIN = registerMetalBlock(
            "chiseled_tin",
            () -> new Block(tinProperties()));
    public static final DeferredBlock<Block> TIN_GRATE = registerMetalBlock(
            "tin_grate",
            () -> new Block(tinProperties()
                    .noOcclusion()));
    public static final DeferredBlock<CogworkDoorBlock> TIN_DOOR = registerMetalBlock(
            "tin_door",
            () -> new CogworkDoorBlock(CogworkBlockSetType.TIN, tinProperties()
                    .noOcclusion()));
    public static final DeferredBlock<CogworkTrapDoorBlock> TIN_TRAPDOOR = registerMetalBlock(
            "tin_trapdoor",
            () -> new CogworkTrapDoorBlock(CogworkBlockSetType.TIN, tinProperties().noOcclusion()));
    public static final DeferredBlock<IronBarsBlock> TIN_BARS = registerMetalBlock(
            "tin_bars",
            () -> new IronBarsBlock(tinProperties()
                    .noOcclusion()));


    public static final DeferredBlock<Block> BRONZE_BLOCK = registerMetalBlock(
            "bronze_block",
            () -> new Block(bronzeProperties()));
    public static final DeferredBlock<Block> CUT_BRONZE = registerMetalBlock(
            "cut_bronze",
            () -> new Block(bronzeProperties()));
    public static final DeferredBlock<StairBlock> CUT_BRONZE_STAIRS = registerMetalBlock(
            "cut_bronze_stairs",
            () -> new StairBlock(EDMetalBlocks.CUT_BRONZE.get().defaultBlockState(), bronzeProperties()));
    public static final DeferredBlock<SlabBlock> CUT_BRONZE_SLAB = registerMetalBlock(
            "cut_bronze_slab",
            () -> new SlabBlock(bronzeProperties()));
    public static final DeferredBlock<Block> CHISELED_BRONZE = registerMetalBlock(
            "chiseled_bronze",
            () -> new Block(bronzeProperties()));
    public static final DeferredBlock<Block> BRONZE_GRATE = registerMetalBlock(
            "bronze_grate",
            () -> new Block(bronzeProperties()
                    .noOcclusion()));
    public static final DeferredBlock<CogworkDoorBlock> BRONZE_DOOR = registerMetalBlock(
            "bronze_door",
            () -> new CogworkDoorBlock(CogworkBlockSetType.BRONZE, bronzeProperties()
                    .noOcclusion()));
    public static final DeferredBlock<CogworkTrapDoorBlock> BRONZE_TRAPDOOR = registerMetalBlock(
            "bronze_trapdoor",
            () -> new CogworkTrapDoorBlock(CogworkBlockSetType.BRONZE, bronzeProperties()
                    .noOcclusion()));
    public static final DeferredBlock<IronBarsBlock> BRONZE_BARS = registerMetalBlock(
            "bronze_bars",
            () -> new IronBarsBlock(bronzeProperties()
                    .noOcclusion()));




    private static <T extends Block> DeferredBlock<T> registerMetalBlock(String name, Supplier<T> block) {
            DeferredBlock<T> toReturn = METALBLOCK.register(name, block);
            registerBlockItem(name, toReturn);
            return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        EDModItems.ITEM.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        METALBLOCK.register(eventBus);
    }
}
