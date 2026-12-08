package com.degroni.everything_deco.common.block.registry;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.helper.EDColoredFallingBlock;
import com.degroni.everything_deco.common.block.properties.EDMapColor;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.degroni.everything_deco.common.block.properties.EDBlockProperties.sandProperties;

public class EDSandBlocks {
    public static final DeferredRegister.Blocks SANDBLOCK = DeferredRegister.createBlocks(EverythingDeco.MOD_ID);

    public static final DeferredBlock<EDColoredFallingBlock> RED_COLORFUL_SAND = registerSandBlock("red_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.RED_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> ORANGE_COLORFUL_SAND = registerSandBlock("orange_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.ORANGE_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> YELLOW_COLORFUL_SAND = registerSandBlock("yellow_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.YELLOW_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> LIME_COLORFUL_SAND = registerSandBlock("lime_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.LIME_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> GREEN_COLORFUL_SAND = registerSandBlock("green_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.GREEN_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> CYAN_COLORFUL_SAND = registerSandBlock("cyan_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.CYAN_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> LIGHT_BLUE_COLORFUL_SAND = registerSandBlock("light_blue_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.LIGHT_BLUE_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> BLUE_COLORFUL_SAND = registerSandBlock("blue_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.BLUE_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> PURPLE_COLORFUL_SAND = registerSandBlock("purple_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.PURPLE_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> MAGENTA_COLORFUL_SAND = registerSandBlock("magenta_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.MAGENTA_SAND, sandProperties()));
    public static final DeferredBlock<EDColoredFallingBlock> PINK_COLORFUL_SAND = registerSandBlock("pink_colorful_sand",
            () -> new EDColoredFallingBlock(EDMapColor.PINK_SAND, sandProperties()));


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
