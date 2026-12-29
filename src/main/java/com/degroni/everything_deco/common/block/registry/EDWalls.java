package com.degroni.everything_deco.common.block.registry;

import com.boundedteam.cogwork.common.properties.holder.CogworkMapColor;
import com.boundedteam.cogwork.common.properties.holder.CogworkWallBlock;
import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.boundedteam.cogwork.common.properties.CogworkBlockProperties.*;


public class EDWalls {
    public static final DeferredRegister.Blocks WALL = DeferredRegister.createBlocks(EverythingDeco.MOD_ID);

    /* Walls */
    public static final DeferredBlock<CogworkWallBlock> SMALL_OAK_LOG = registerWallBlock("small_oak_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.OAK_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_OAK_LOG = registerWallBlock("stripped_small_oak_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_OAK_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_SPRUCE_LOG = registerWallBlock("small_spruce_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.SPRUCE_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_SPRUCE_LOG = registerWallBlock("stripped_small_spruce_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_SPRUCE_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_BIRCH_LOG = registerWallBlock("small_birch_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.BIRCH_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_BIRCH_LOG = registerWallBlock("stripped_small_birch_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_BIRCH_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_JUNGLE_LOG = registerWallBlock("small_jungle_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.JUNGLE_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_JUNGLE_LOG = registerWallBlock("stripped_small_jungle_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_JUNGLE_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_ACACIA_LOG = registerWallBlock("small_acacia_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.ACACIA_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_ACACIA_LOG = registerWallBlock("stripped_small_acacia_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_ACACIA_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_DARK_OAK_LOG = registerWallBlock("small_dark_oak_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.DARK_OAK_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_DARK_OAK_LOG = registerWallBlock("stripped_small_dark_oak_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_DARK_OAK_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_MANGROVE_LOG = registerWallBlock("small_mangrove_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.MANGROVE_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_MANGROVE_LOG = registerWallBlock("stripped_small_mangrove_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_MANGROVE_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<CogworkWallBlock> SMALL_CHERRY_LOG = registerWallBlock("small_cherry_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.CHERRY_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final DeferredBlock<CogworkWallBlock> STRIPPED_SMALL_CHERRY_LOG = registerWallBlock("stripped_small_cherry_log",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.STRIPPED_CHERRY_LOG.defaultMapColor())
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));

    public static final DeferredBlock<WallBlock> SMALL_CACTUS = registerWallBlock("small_cactus",
            () -> new WallBlock(BlockBehaviour.Properties.of()
                    .mapColor(Blocks.CACTUS.defaultMapColor())
                    .strength(0.4F)
                    .sound(SoundType.WOOL)));


    public static final DeferredBlock<CogworkWallBlock> RIVERSTONE_WALL = registerWallBlock(
            "riverstone_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<CogworkWallBlock> DARK_RIVERSTONE_WALL = registerWallBlock(
            "dark_riverstone_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<CogworkWallBlock> WETSTONE_WALL = registerWallBlock(
            "wetstone_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<CogworkWallBlock> WHITE_ROCK_SALT_WALL = registerWallBlock(
            "white_rock_salt_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<CogworkWallBlock> PINK_ROCK_SALT_WALL = registerWallBlock(
            "pink_rock_salt_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.PINK_SAND)));

    public static final DeferredBlock<CogworkWallBlock> SMOOTH_WHITE_ROCK_SALT_WALL = registerWallBlock(
            "smooth_white_rock_salt_wall",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<CogworkWallBlock> SMOOTH_PINK_ROCK_SALT_WALL = registerWallBlock(
            "smooth_pink_rock_salt_wall",
            () -> new CogworkWallBlock(BlockBehaviour.Properties.of()));

    public static final DeferredBlock<CogworkWallBlock> COBBLESTONE_BRICK_WALL = registerWallBlock(
            "cobblestone_brick_wall",
            () -> new CogworkWallBlock(blackstoneProperties()));
    public static final DeferredBlock<CogworkWallBlock> DEEPSLATE_BRICK_WALL = registerWallBlock(
            "deepslate_bricks_wall",
            () -> new CogworkWallBlock(blackstoneProperties()));
    public static final DeferredBlock<CogworkWallBlock> BLACKSTONE_BRICK_WALL = registerWallBlock(
            "blackstone_brick_wall",
            () -> new CogworkWallBlock(blackstoneProperties()));
    public static final DeferredBlock<CogworkWallBlock> RIVERSTONE_BRICK_WALL = registerWallBlock(
            "riverstone_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<CogworkWallBlock> DARK_RIVERSTONE_BRICK_WALL = registerWallBlock(
            "dark_riverstone_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<CogworkWallBlock> WETSTONE_BRICK_WALL = registerWallBlock(
            "wetstone_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<CogworkWallBlock> WHITE_ROCK_SALT_BRICK_WALL = registerWallBlock(
            "white_rock_salt_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.CALCITE)));
    public static final DeferredBlock<CogworkWallBlock> PINK_ROCK_SALT_BRICK_WALL = registerWallBlock(
            "pink_rock_salt_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.PINK_SAND)));

    public static final DeferredBlock<CogworkWallBlock> BIG_RIVERSTONE_BRICK_WALL = registerWallBlock(
            "big_riverstone_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.RIVERSTONE)));
    public static final DeferredBlock<CogworkWallBlock> BIG_DARK_RIVERSTONE_BRICK_WALL = registerWallBlock(
            "big_dark_riverstone_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));
    public static final DeferredBlock<CogworkWallBlock> BIG_WETSTONE_BRICK_WALL = registerWallBlock(
            "big_wetstone_brick_wall",
            () -> new CogworkWallBlock(calciteStoneProperties(CogworkMapColor.DARKSTONE)));

//    public static final DeferredBlock<WallBlock> RIVERSTONE_WALL = registerWallBlock(
//            "riverstone_wall",
//            () -> new WallBlock(BlockBehaviour.Properties.of()
//                    .mapColor(MapColor.TERRACOTTA_WHITE)
//                    .sound(SoundType.STONE)
//                    .instrument(NoteBlockInstrument.BASEDRUM)
//                    .requiresCorrectToolForDrops()
//                    .strength(1.5F, 6.0F)));


    private static <T extends Block> DeferredBlock<T> registerWallBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = WALL.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        EDModItems.ITEM.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        WALL.register(eventBus);
    }
}