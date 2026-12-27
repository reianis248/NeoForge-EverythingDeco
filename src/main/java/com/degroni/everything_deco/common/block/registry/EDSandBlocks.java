package com.degroni.everything_deco.common.block.registry;

import com.boundedteam.cogwork.common.properties.holder.CogworkColoredFallingBlock;
import com.boundedteam.cogwork.common.properties.holder.CogworkMapColor;
import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.boundedteam.cogwork.common.properties.CogworkBlockProperties.*;

public class EDSandBlocks {
    public static final DeferredRegister.Blocks SANDBLOCK = DeferredRegister.createBlocks(EverythingDeco.MOD_ID);

    public static final DeferredBlock<CogworkColoredFallingBlock> RED_COLORFUL_SAND = registerSandBlock("red_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.RED_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> ORANGE_COLORFUL_SAND = registerSandBlock("orange_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.ORANGE_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> YELLOW_COLORFUL_SAND = registerSandBlock("yellow_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.YELLOW_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> LIME_COLORFUL_SAND = registerSandBlock("lime_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.LIME_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> GREEN_COLORFUL_SAND = registerSandBlock("green_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.GREEN_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> CYAN_COLORFUL_SAND = registerSandBlock("cyan_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.CYAN_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> LIGHT_BLUE_COLORFUL_SAND = registerSandBlock("light_blue_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.LIGHT_BLUE_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> BLUE_COLORFUL_SAND = registerSandBlock("blue_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.BLUE_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> PURPLE_COLORFUL_SAND = registerSandBlock("purple_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.PURPLE_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> MAGENTA_COLORFUL_SAND = registerSandBlock("magenta_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.MAGENTA_SAND, sandProperties()));
    public static final DeferredBlock<CogworkColoredFallingBlock> PINK_COLORFUL_SAND = registerSandBlock("pink_colorful_sand",
            () -> new CogworkColoredFallingBlock(CogworkMapColor.PINK_SAND, sandProperties()));


    private static <T extends Block> DeferredBlock<T> registerSandBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = SANDBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        EDModItems.ITEM.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        SANDBLOCK.register(eventBus);
    }
}
