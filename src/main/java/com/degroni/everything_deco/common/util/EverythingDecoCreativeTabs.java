package com.degroni.everything_deco.common.util;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class EverythingDecoCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EverythingDeco.MOD_ID);

    public static final Supplier<CreativeModeTab> EVERYTHING_DECO = CREATIVE_MODE_TABS.register("everything_deco",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.everything_deco"))
                    .icon(() -> new ItemStack(EDNaturalBlocks.LIGHT_MUD.get()))
                    .displayItems(((parameters, output) -> {
                        output.accept(EDNaturalBlocks.BLANCHED_NYLIUM.get());
                        output.accept(EDNaturalBlocks.LIGHT_MUD.get());
                        output.accept(EDNaturalBlocks.MUD.get());

                        output.accept(EDStoneBlocks.RIVERSTONE.get());
                        output.accept(EDStoneBlocks.DARK_RIVERSTONE.get());
                        output.accept(EDStoneBlocks.WETSTONE.get());

                        output.accept(EDNaturalBlocks.TIN_ORE.get());
                        output.accept(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get());

                        output.accept(EDWalls.SMALL_OAK_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_OAK_LOG.get());
                        output.accept(EDWalls.SMALL_SPRUCE_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get());
                        output.accept(EDWalls.SMALL_BIRCH_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get());
                        output.accept(EDWalls.SMALL_JUNGLE_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get());
                        output.accept(EDWalls.SMALL_ACACIA_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get());
                        output.accept(EDWalls.SMALL_DARK_OAK_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get());
                        output.accept(EDWalls.SMALL_MANGROVE_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get());
                        output.accept(EDWalls.SMALL_CHERRY_LOG.get());
                        output.accept(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get());
                        output.accept(EDWalls.SMALL_CACTUS.get());

                        output.accept(EDSandBlocks.RED_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.ORANGE_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.YELLOW_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.LIME_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.GREEN_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.CYAN_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.LIGHT_BLUE_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.BLUE_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.PURPLE_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.MAGENTA_COLORFUL_SAND.get());
                        output.accept(EDSandBlocks.PINK_COLORFUL_SAND.get());

                        /* BLOCKS */
                        // IRON
                        output.accept(EDMetalBlocks.CHISELED_IRON.get());
                        output.accept(EDMetalBlocks.CUT_IRON.get());
                        output.accept(EDMetalBlocks.CUT_IRON_STAIRS.get());
                        output.accept(EDMetalBlocks.CUT_IRON_SLAB.get());
                        // TIN
                        output.accept(EDMetalBlocks.TIN_BLOCK.get());
                        output.accept(EDMetalBlocks.CHISELED_TIN.get());
                        output.accept(EDMetalBlocks.TIN_GRATE.get());
                        output.accept(EDMetalBlocks.CUT_TIN.get());
                        output.accept(EDMetalBlocks.CUT_TIN_STAIRS.get());
                        output.accept(EDMetalBlocks.CUT_TIN_SLAB.get());
                        output.accept(EDMetalBlocks.TIN_DOOR.get());
                        output.accept(EDMetalBlocks.TIN_TRAPDOOR.get());
                        output.accept(EDMetalBlocks.TIN_BARS.get());
                        // BRONZE
                        output.accept(EDMetalBlocks.BRONZE_BLOCK.get());
                        output.accept(EDMetalBlocks.CHISELED_BRONZE.get());
                        output.accept(EDMetalBlocks.BRONZE_GRATE.get());
                        output.accept(EDMetalBlocks.CUT_BRONZE.get());
                        output.accept(EDMetalBlocks.CUT_BRONZE_STAIRS.get());
                        output.accept(EDMetalBlocks.CUT_BRONZE_SLAB.get());
                        output.accept(EDMetalBlocks.BRONZE_DOOR.get());
                        output.accept(EDMetalBlocks.BRONZE_TRAPDOOR.get());
                        output.accept(EDMetalBlocks.BRONZE_BARS.get());

                        output.accept(EDBuildingBlocks.RIVERSTONE_STAIRS.get());
                        output.accept(EDBuildingBlocks.RIVERSTONE_SLAB.get());
                        output.accept(EDWalls.RIVERSTONE_WALL.get());

                        output.accept(EDBuildingBlocks.RIVERSTONE_BRICKS.get());
                        output.accept(EDBuildingBlocks.RIVERSTONE_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB.get());
                        output.accept(EDWalls.RIVERSTONE_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get());
                        output.accept(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB.get());
                        output.accept(EDWalls.BIG_RIVERSTONE_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS.get());
                        output.accept(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get());
                        output.accept(EDWalls.DARK_RIVERSTONE_WALL.get());

                        output.accept(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get());
                        output.accept(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB.get());
                        output.accept(EDWalls.DARK_RIVERSTONE_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get());
                        output.accept(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB.get());
                        output.accept(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.WETSTONE_STAIRS.get());
                        output.accept(EDBuildingBlocks.WETSTONE_SLAB.get());
                        output.accept(EDWalls.WETSTONE_WALL.get());

                        output.accept(EDBuildingBlocks.WETSTONE_BRICKS.get());
                        output.accept(EDBuildingBlocks.WETSTONE_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.WETSTONE_BRICK_SLAB.get());
                        output.accept(EDWalls.WETSTONE_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get());
                        output.accept(EDBuildingBlocks.BIG_WETSTONE_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB.get());
                        output.accept(EDWalls.BIG_WETSTONE_BRICK_WALL.get());


                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT.get());
                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT_STAIRS.get());
                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB.get());
                        output.accept(EDWalls.WHITE_ROCK_SALT_WALL.get());

                        output.accept(EDBuildingBlocks.CHISELED_WHITE_ROCK_SALT.get());
                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT_PILLAR.get());

                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get());
                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB.get());
                        output.accept(EDWalls.WHITE_ROCK_SALT_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get());
                        output.accept(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_STAIRS.get());
                        output.accept(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB.get());
                        output.accept(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL.get());


                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT.get());
                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT_STAIRS.get());
                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT_SLAB.get());
                        output.accept(EDWalls.PINK_ROCK_SALT_WALL.get());

                        output.accept(EDBuildingBlocks.CHISELED_PINK_ROCK_SALT.get());
                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT_PILLAR.get());

                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get());
                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_STAIRS.get());
                        output.accept(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB.get());
                        output.accept(EDWalls.PINK_ROCK_SALT_BRICK_WALL.get());

                        output.accept(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get());
                        output.accept(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_STAIRS.get());
                        output.accept(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB.get());
                        output.accept(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL.get());

                        /* ITEMS */
                        output.accept(EDModItems.WHITE_SALT.get());
                        output.accept(EDModItems.PINK_SALT.get());
                        output.accept(EDModItems.RAW_TIN.get());
                        output.accept(EDModItems.TIN_INGOT.get());
                        output.accept(EDModItems.BRONZE_INGOT.get());
                        output.accept(EDModItems.CAST_IRON_INGOT.get());
                        output.accept(EDModItems.STEEL_INGOT.get());
                        output.accept(EDModItems.SINISTEEL_INGOT.get());
                        output.accept(EDModItems.COPPER_SHEET.get());
                        output.accept(EDModItems.GOLD_SHEET.get());
                        output.accept(EDModItems.IRON_SHEET.get());
                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
