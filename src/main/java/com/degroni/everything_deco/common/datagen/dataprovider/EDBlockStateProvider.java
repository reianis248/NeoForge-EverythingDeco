package com.degroni.everything_deco.common.datagen.dataprovider;

import com.degroni.everything_deco.EverythingDeco;
import com.boundedteam.cogwork.common.properties.holder.CogworkDoorBlock;
import com.boundedteam.cogwork.common.properties.holder.CogworkTrapDoorBlock;
import com.boundedteam.cogwork.common.properties.holder.CogworkWallBlock;
import com.degroni.everything_deco.common.block.registry.*;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.*;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Map;

public class EDBlockStateProvider extends BlockStateProvider {
    public EDBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, EverythingDeco.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(EDNaturalBlocks.LIGHT_MUD);
        blockWithItem(EDNaturalBlocks.MUD);
        blockWithItem(EDNaturalBlocks.TIN_ORE);
        blockWithItem(EDNaturalBlocks.DEEPSLATE_TIN_ORE);



        blockWithItem(EDMetalBlocks.CUT_IRON);
        stairsBlock(EDMetalBlocks.CUT_IRON_STAIRS.get(), blockTexture(EDMetalBlocks.CUT_IRON.get()));
        slabBlock(EDMetalBlocks.CUT_IRON_SLAB.get(), blockTexture(EDMetalBlocks.CUT_IRON.get()), blockTexture(EDMetalBlocks.CUT_IRON.get()));
        blockWithItem(EDMetalBlocks.CHISELED_IRON);
        /* Block Item */
        blockItem(EDMetalBlocks.CUT_IRON_STAIRS);
        blockItem(EDMetalBlocks.CUT_IRON_SLAB);

        blockWithItem(EDMetalBlocks.TIN_BLOCK);
        blockWithItem(EDMetalBlocks.CUT_TIN);
        stairsBlock(EDMetalBlocks.CUT_TIN_STAIRS.get(), blockTexture(EDMetalBlocks.CUT_TIN.get()));
        slabBlock(EDMetalBlocks.CUT_TIN_SLAB.get(), blockTexture(EDMetalBlocks.CUT_TIN.get()), blockTexture(EDMetalBlocks.CUT_TIN.get()));
        blockWithItem(EDMetalBlocks.CHISELED_TIN);
        blockWithItem(EDMetalBlocks.TIN_GRATE);
        newDoorBlockWithRenderType(EDMetalBlocks.TIN_DOOR.get(), modLoc("block/tin_door_bottom"), modLoc("block/tin_door_top"), "cutout");
        newTrapdoorBlock(EDMetalBlocks.TIN_TRAPDOOR.get(), modLoc("block/tin_trapdoor"), true);
        /* Block Item */
        blockItem(EDMetalBlocks.CUT_TIN_STAIRS);
        blockItem(EDMetalBlocks.CUT_TIN_SLAB);
        blockItem(EDMetalBlocks.TIN_TRAPDOOR, "_bottom");

        blockWithItem(EDMetalBlocks.BRONZE_BLOCK);
        blockWithItem(EDMetalBlocks.CUT_BRONZE);
        stairsBlock(EDMetalBlocks.CUT_BRONZE_STAIRS.get(), blockTexture(EDMetalBlocks.CUT_BRONZE.get()));
        slabBlock(EDMetalBlocks.CUT_BRONZE_SLAB.get(), blockTexture(EDMetalBlocks.CUT_BRONZE.get()), blockTexture(EDMetalBlocks.CUT_BRONZE.get()));
        blockWithItem(EDMetalBlocks.CHISELED_BRONZE);
        blockWithItem(EDMetalBlocks.BRONZE_GRATE);
        newDoorBlockWithRenderType(EDMetalBlocks.BRONZE_DOOR.get(), modLoc("block/bronze_door_bottom"), modLoc("block/bronze_door_top"), "cutout");
        newTrapdoorBlock(EDMetalBlocks.BRONZE_TRAPDOOR.get(), modLoc("block/bronze_trapdoor"), true);
        /* Block Item */
        blockItem(EDMetalBlocks.CUT_BRONZE_STAIRS);
        blockItem(EDMetalBlocks.CUT_BRONZE_SLAB);
        blockItem(EDMetalBlocks.BRONZE_TRAPDOOR, "_bottom");



        blockWithItem(EDBuildingBlocks.COBBLESTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.COBBLESTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.COBBLESTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.COBBLESTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.COBBLESTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.COBBLESTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.COBBLESTONE_BRICK_SLAB);


        blockWithItem(EDBuildingBlocks.DEEPSLATE_BRICKS);
        stairsBlock(EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.DEEPSLATE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.DEEPSLATE_BRICKS.get()), blockTexture(EDBuildingBlocks.DEEPSLATE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.DEEPSLATE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.DEEPSLATE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.DEEPSLATE_BRICK_SLAB);


        blockWithItem(EDBuildingBlocks.BLACKSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.BLACKSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.BLACKSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.BLACKSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.BLACKSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.BLACKSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB);


        blockWithItem(EDStoneBlocks.RIVERSTONE);
        stairsBlock(EDBuildingBlocks.RIVERSTONE_STAIRS.get(), blockTexture(EDStoneBlocks.RIVERSTONE.get()));
        slabBlock(EDBuildingBlocks.RIVERSTONE_SLAB.get(), blockTexture(EDStoneBlocks.RIVERSTONE.get()), blockTexture(EDStoneBlocks.RIVERSTONE.get()));
        setTwoCustomWallBlock(EDWalls.RIVERSTONE_WALL.get(), blockTexture(EDStoneBlocks.RIVERSTONE.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.RIVERSTONE_STAIRS);
        blockItem(EDBuildingBlocks.RIVERSTONE_SLAB);

        blockWithItem(EDBuildingBlocks.RIVERSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.RIVERSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.RIVERSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.RIVERSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.RIVERSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.RIVERSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.RIVERSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.RIVERSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB);

        blockWithItem(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.BIG_RIVERSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB);


        blockWithItem(EDStoneBlocks.DARK_RIVERSTONE);
        stairsBlock(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS.get(), blockTexture(EDStoneBlocks.DARK_RIVERSTONE.get()));
        slabBlock(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get(), blockTexture(EDStoneBlocks.DARK_RIVERSTONE.get()), blockTexture(EDStoneBlocks.DARK_RIVERSTONE.get()));
        setTwoCustomWallBlock(EDWalls.DARK_RIVERSTONE_WALL.get(), blockTexture(EDStoneBlocks.DARK_RIVERSTONE.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS);
        blockItem(EDBuildingBlocks.DARK_RIVERSTONE_SLAB);

        blockWithItem(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.DARK_RIVERSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB);

        blockWithItem(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB);


        blockWithItem(EDStoneBlocks.WETSTONE);
        stairsBlock(EDBuildingBlocks.WETSTONE_STAIRS.get(), blockTexture(EDStoneBlocks.WETSTONE.get()));
        slabBlock(EDBuildingBlocks.WETSTONE_SLAB.get(), blockTexture(EDStoneBlocks.WETSTONE.get()), blockTexture(EDStoneBlocks.WETSTONE.get()));
        setTwoCustomWallBlock(EDWalls.WETSTONE_WALL.get(), blockTexture(EDStoneBlocks.WETSTONE.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.WETSTONE_STAIRS);
        blockItem(EDBuildingBlocks.WETSTONE_SLAB);

        blockWithItem(EDBuildingBlocks.WETSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.WETSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.WETSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.WETSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.WETSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.WETSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.WETSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.WETSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.WETSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.WETSTONE_BRICK_SLAB);

        blockWithItem(EDBuildingBlocks.BIG_WETSTONE_BRICKS);
        stairsBlock(EDBuildingBlocks.BIG_WETSTONE_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get()));
        slabBlock(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get()), blockTexture(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.BIG_WETSTONE_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.BIG_WETSTONE_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB);


        blockWithItem(EDBuildingBlocks.WHITE_ROCK_SALT);
        stairsBlock(EDBuildingBlocks.WHITE_ROCK_SALT_STAIRS.get(), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT.get()));
        slabBlock(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB.get(), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT.get()), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT.get()));
        setTwoCustomWallBlock(EDWalls.WHITE_ROCK_SALT_WALL.get(), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.WHITE_ROCK_SALT_STAIRS);
        blockItem(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB);

        blockWithItem(EDBuildingBlocks.CHISELED_WHITE_ROCK_SALT);
        logBlock(((RotatedPillarBlock) EDBuildingBlocks.WHITE_ROCK_SALT_PILLAR.get()));
        blockItem(EDBuildingBlocks.WHITE_ROCK_SALT_PILLAR);

        blockWithItem(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS);
        stairsBlock(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get()));
        slabBlock(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get()), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.WHITE_ROCK_SALT_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB);

        blockWithItem(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT);
        stairsBlock(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_STAIRS.get(), blockTexture(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get()));
        slabBlock(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB.get(), blockTexture(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get()), blockTexture(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get()));
        setTwoCustomWallBlock(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL.get(), blockTexture(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_STAIRS);
        blockItem(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB);


        blockWithItem(EDBuildingBlocks.PINK_ROCK_SALT);
        stairsBlock(EDBuildingBlocks.PINK_ROCK_SALT_STAIRS.get(), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT.get()));
        slabBlock(EDBuildingBlocks.PINK_ROCK_SALT_SLAB.get(), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT.get()), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT.get()));
        setTwoCustomWallBlock(EDWalls.PINK_ROCK_SALT_WALL.get(), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.PINK_ROCK_SALT_STAIRS);
        blockItem(EDBuildingBlocks.PINK_ROCK_SALT_SLAB);

        blockWithItem(EDBuildingBlocks.CHISELED_PINK_ROCK_SALT);
        logBlock(((RotatedPillarBlock) EDBuildingBlocks.PINK_ROCK_SALT_PILLAR.get()));
        blockItem(EDBuildingBlocks.PINK_ROCK_SALT_PILLAR);

        blockWithItem(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS);
        stairsBlock(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_STAIRS.get(), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get()));
        slabBlock(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB.get(), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get()), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get()));
        setTwoCustomWallBlock(EDWalls.PINK_ROCK_SALT_BRICK_WALL.get(), blockTexture(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_STAIRS);
        blockItem(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB);

        blockWithItem(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT);
        stairsBlock(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_STAIRS.get(), blockTexture(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get()));
        slabBlock(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB.get(), blockTexture(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get()), blockTexture(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get()));
        setTwoCustomWallBlock(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL.get(), blockTexture(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get()));
        /* Block Item */
        blockItem(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_STAIRS);
        blockItem(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB);



        newWallBlock(EDWalls.SMALL_OAK_LOG.get(), blockTexture(Blocks.OAK_LOG));
        newWallBlock(EDWalls.SMALL_SPRUCE_LOG.get(), blockTexture(Blocks.SPRUCE_LOG));
        newWallBlock(EDWalls.SMALL_BIRCH_LOG.get(), blockTexture(Blocks.BIRCH_LOG));
        newWallBlock(EDWalls.SMALL_JUNGLE_LOG.get(), blockTexture(Blocks.JUNGLE_LOG));
        newWallBlock(EDWalls.SMALL_ACACIA_LOG.get(), blockTexture(Blocks.ACACIA_LOG));
        newWallBlock(EDWalls.SMALL_DARK_OAK_LOG.get(), blockTexture(Blocks.DARK_OAK_LOG));
        newWallBlock(EDWalls.SMALL_MANGROVE_LOG.get(), blockTexture(Blocks.MANGROVE_LOG));
        newWallBlock(EDWalls.SMALL_CHERRY_LOG.get(), blockTexture(Blocks.CHERRY_LOG));
        setTwoCustomWallBlock(EDWalls.SMALL_CACTUS.get(), blockTexture(Blocks.CACTUS));

        newWallBlock(EDWalls.STRIPPED_SMALL_OAK_LOG.get(), blockTexture(Blocks.STRIPPED_OAK_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get(), blockTexture(Blocks.STRIPPED_SPRUCE_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get(), blockTexture(Blocks.STRIPPED_BIRCH_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get(), blockTexture(Blocks.STRIPPED_JUNGLE_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get(), blockTexture(Blocks.STRIPPED_ACACIA_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get(), blockTexture(Blocks.STRIPPED_DARK_OAK_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get(), blockTexture(Blocks.STRIPPED_MANGROVE_LOG));
        newWallBlock(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get(), blockTexture(Blocks.STRIPPED_CHERRY_LOG));

        blockWithItem(EDSandBlocks.RED_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.ORANGE_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.YELLOW_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.LIME_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.GREEN_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.CYAN_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.LIGHT_BLUE_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.BLUE_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.PURPLE_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.MAGENTA_COLORFUL_SAND);
        blockWithItem(EDSandBlocks.PINK_COLORFUL_SAND);
    }

    private void saplingBlock(DeferredBlock<Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void leavesBlock(DeferredBlock<LeavesBlock> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                        "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath() + appendix));
    }

    public void customWallBlock(CogworkWallBlock block, ResourceLocation texture) {
        String name = BuiltInRegistries.BLOCK.getKey(block).getPath();

        ModelFile post = models().wallPost(name + "_post", texture);
        ModelFile side = models().wallSide(name + "_side", texture);
        ModelFile sideTall = models().wallSideTall(name + "_side_tall", texture);
        ModelFile inventory = models().wallInventory(name + "_inventory", texture);

        getMultipartBuilder(block)
                .part().modelFile(post).addModel().condition(BlockStateProperties.UP, true).end()
                .part().modelFile(side).addModel().condition(BlockStateProperties.NORTH_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).addModel().condition(BlockStateProperties.NORTH_WALL, WallSide.TALL).end()
                .part().modelFile(side).rotationY(90).addModel().condition(BlockStateProperties.EAST_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).rotationY(90).addModel().condition(BlockStateProperties.EAST_WALL, WallSide.TALL).end()
                .part().modelFile(side).rotationY(180).addModel().condition(BlockStateProperties.SOUTH_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).rotationY(180).addModel().condition(BlockStateProperties.SOUTH_WALL, WallSide.TALL).end()
                .part().modelFile(side).rotationY(270).addModel().condition(BlockStateProperties.WEST_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).rotationY(270).addModel().condition(BlockStateProperties.WEST_WALL, WallSide.TALL).end();
    }
    public void setTwoCustomWallBlock(WallBlock block, ResourceLocation texture) {
        String name = BuiltInRegistries.BLOCK.getKey(block).getPath();

        ModelFile post = models().wallPost(name + "_post", texture);
        ModelFile side = models().wallSide(name + "_side", texture);
        ModelFile sideTall = models().wallSideTall(name + "_side_tall", texture);
        ModelFile inventory = models().wallInventory(name + "_inventory", texture);

        getMultipartBuilder(block)
                .part().modelFile(post).addModel().condition(BlockStateProperties.UP, true).end()
                .part().modelFile(side).addModel().condition(BlockStateProperties.NORTH_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).addModel().condition(BlockStateProperties.NORTH_WALL, WallSide.TALL).end()
                .part().modelFile(side).rotationY(90).addModel().condition(BlockStateProperties.EAST_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).rotationY(90).addModel().condition(BlockStateProperties.EAST_WALL, WallSide.TALL).end()
                .part().modelFile(side).rotationY(180).addModel().condition(BlockStateProperties.SOUTH_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).rotationY(180).addModel().condition(BlockStateProperties.SOUTH_WALL, WallSide.TALL).end()
                .part().modelFile(side).rotationY(270).addModel().condition(BlockStateProperties.WEST_WALL, WallSide.LOW).end()
                .part().modelFile(sideTall).rotationY(270).addModel().condition(BlockStateProperties.WEST_WALL, WallSide.TALL).end();
    }

    private ResourceLocation key(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }


    /* New Wall Block */
    public void newWallBlock(CogworkWallBlock block, ResourceLocation texture) {
        this.newWallBlockInternal(block, this.key(block).toString(), texture);
    }

    public void newWallBlock(CogworkWallBlock block, String name, ResourceLocation texture) {
        this.newWallBlockInternal(block, name + "_wall", texture);
    }

    public void newWallBlockWithRenderType(CogworkWallBlock block, ResourceLocation texture, String renderType) {
        this.newWallBlockInternalWithRenderType(block, this.key(block).toString(), texture, ResourceLocation.tryParse(renderType));
    }

    public void newWallBlockWithRenderType(CogworkWallBlock block, String name, ResourceLocation texture, String renderType) {
        this.newWallBlockInternalWithRenderType(block, name + "_wall", texture, ResourceLocation.tryParse(renderType));
    }

    public void newWallBlockWithRenderType(CogworkWallBlock block, ResourceLocation texture, ResourceLocation renderType) {
        this.newWallBlockInternalWithRenderType(block, this.key(block).toString(), texture, renderType);
    }

    public void newWallBlockWithRenderType(CogworkWallBlock block, String name, ResourceLocation texture, ResourceLocation renderType) {
        this.newWallBlockInternalWithRenderType(block, name + "_wall", texture, renderType);
    }

    private void newWallBlockInternal(CogworkWallBlock block, String baseName, ResourceLocation texture) {
        this.newWallBlock(block, this.models().wallPost(baseName + "_post", texture), this.models().wallSide(baseName + "_side", texture), this.models().wallSideTall(baseName + "_side_tall", texture));
    }

    private void newWallBlockInternalWithRenderType(CogworkWallBlock block, String baseName, ResourceLocation texture, ResourceLocation renderType) {
        this.newWallBlock(block, ((BlockModelBuilder)this.models().wallPost(baseName + "_post", texture)).renderType(renderType), ((BlockModelBuilder)this.models().wallSide(baseName + "_side", texture)).renderType(renderType), ((BlockModelBuilder)this.models().wallSideTall(baseName + "_side_tall", texture)).renderType(renderType));
    }

    public void newWallBlock(CogworkWallBlock block, ModelFile post, ModelFile side, ModelFile sideTall) {
        MultiPartBlockStateBuilder builder = ((MultiPartBlockStateBuilder.PartBuilder)this.getMultipartBuilder(block).part().modelFile(post).addModel()).condition(CogworkWallBlock.UP, new Boolean[]{true}).end();
        WALL_PROPS.entrySet().stream().filter((e) -> ((Direction)e.getKey()).getAxis().isHorizontal()).forEach((e) -> {
            this.newWallSidePart(builder, side, e, WallSide.LOW);
            this.newWallSidePart(builder, sideTall, e, WallSide.TALL);
        });
    }

    private void newWallSidePart(MultiPartBlockStateBuilder builder, ModelFile model, Map.Entry<Direction, Property<WallSide>> entry, WallSide height) {
        ((MultiPartBlockStateBuilder.PartBuilder)builder.part().modelFile(model).rotationY(((int)((Direction)entry.getKey()).toYRot() + 180) % 360).uvLock(true).addModel()).condition((Property)entry.getValue(), new WallSide[]{height});
    }

    /* New Door Block */
    public void newDoorBlock(CogworkDoorBlock block, ResourceLocation bottom, ResourceLocation top) {
        this.newDoorBlockInternal(block, this.key(block).toString(), bottom, top);
    }

    public void newDoorBlock(CogworkDoorBlock block, String name, ResourceLocation bottom, ResourceLocation top) {
        this.newDoorBlockInternal(block, name + "_door", bottom, top);
    }

    public void newDoorBlockWithRenderType(CogworkDoorBlock block, ResourceLocation bottom, ResourceLocation top, String renderType) {
        this.newDoorBlockInternalWithRenderType(block, this.key(block).toString(), bottom, top, ResourceLocation.tryParse(renderType));
    }

    public void newDoorBlockWithRenderType(CogworkDoorBlock block, String name, ResourceLocation bottom, ResourceLocation top, String renderType) {
        this.newDoorBlockInternalWithRenderType(block, name + "_door", bottom, top, ResourceLocation.tryParse(renderType));
    }

    public void newDoorBlockWithRenderType(CogworkDoorBlock block, ResourceLocation bottom, ResourceLocation top, ResourceLocation renderType) {
        this.newDoorBlockInternalWithRenderType(block, this.key(block).toString(), bottom, top, renderType);
    }

    public void newDoorBlockWithRenderType(CogworkDoorBlock block, String name, ResourceLocation bottom, ResourceLocation top, ResourceLocation renderType) {
        this.newDoorBlockInternalWithRenderType(block, name + "_door", bottom, top, renderType);
    }

    private void newDoorBlockInternal(CogworkDoorBlock block, String baseName, ResourceLocation bottom, ResourceLocation top) {
        ModelFile bottomLeft = this.models().doorBottomLeft(baseName + "_bottom_left", bottom, top);
        ModelFile bottomLeftOpen = this.models().doorBottomLeftOpen(baseName + "_bottom_left_open", bottom, top);
        ModelFile bottomRight = this.models().doorBottomRight(baseName + "_bottom_right", bottom, top);
        ModelFile bottomRightOpen = this.models().doorBottomRightOpen(baseName + "_bottom_right_open", bottom, top);
        ModelFile topLeft = this.models().doorTopLeft(baseName + "_top_left", bottom, top);
        ModelFile topLeftOpen = this.models().doorTopLeftOpen(baseName + "_top_left_open", bottom, top);
        ModelFile topRight = this.models().doorTopRight(baseName + "_top_right", bottom, top);
        ModelFile topRightOpen = this.models().doorTopRightOpen(baseName + "_top_right_open", bottom, top);
        this.newDoorBlock(block, bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen);
    }

    private void newDoorBlockInternalWithRenderType(CogworkDoorBlock block, String baseName, ResourceLocation bottom, ResourceLocation top, ResourceLocation renderType) {
        ModelFile bottomLeft = ((BlockModelBuilder)this.models().doorBottomLeft(baseName + "_bottom_left", bottom, top)).renderType(renderType);
        ModelFile bottomLeftOpen = ((BlockModelBuilder)this.models().doorBottomLeftOpen(baseName + "_bottom_left_open", bottom, top)).renderType(renderType);
        ModelFile bottomRight = ((BlockModelBuilder)this.models().doorBottomRight(baseName + "_bottom_right", bottom, top)).renderType(renderType);
        ModelFile bottomRightOpen = ((BlockModelBuilder)this.models().doorBottomRightOpen(baseName + "_bottom_right_open", bottom, top)).renderType(renderType);
        ModelFile topLeft = ((BlockModelBuilder)this.models().doorTopLeft(baseName + "_top_left", bottom, top)).renderType(renderType);
        ModelFile topLeftOpen = ((BlockModelBuilder)this.models().doorTopLeftOpen(baseName + "_top_left_open", bottom, top)).renderType(renderType);
        ModelFile topRight = ((BlockModelBuilder)this.models().doorTopRight(baseName + "_top_right", bottom, top)).renderType(renderType);
        ModelFile topRightOpen = ((BlockModelBuilder)this.models().doorTopRightOpen(baseName + "_top_right_open", bottom, top)).renderType(renderType);
        this.newDoorBlock(block, bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen);
    }

    public void newDoorBlock(CogworkDoorBlock block, ModelFile bottomLeft, ModelFile bottomLeftOpen, ModelFile bottomRight, ModelFile bottomRightOpen, ModelFile topLeft, ModelFile topLeftOpen, ModelFile topRight, ModelFile topRightOpen) {
        this.getVariantBuilder(block).forAllStatesExcept((state) -> {
            int yRot = (int)((Direction)state.getValue(CogworkDoorBlock.FACING)).toYRot() + 90;
            boolean right = state.getValue(CogworkDoorBlock.HINGE) == DoorHingeSide.RIGHT;
            boolean open = (Boolean)state.getValue(CogworkDoorBlock.OPEN);
            boolean lower = state.getValue(CogworkDoorBlock.HALF) == DoubleBlockHalf.LOWER;
            if (open) {
                yRot += 90;
            }

            if (right && open) {
                yRot += 180;
            }

            yRot %= 360;
            ModelFile model = null;
            if (lower && right && open) {
                model = bottomRightOpen;
            } else if (lower && !right && open) {
                model = bottomLeftOpen;
            }

            if (lower && right && !open) {
                model = bottomRight;
            } else if (lower && !right && !open) {
                model = bottomLeft;
            }

            if (!lower && right && open) {
                model = topRightOpen;
            } else if (!lower && !right && open) {
                model = topLeftOpen;
            }

            if (!lower && right && !open) {
                model = topRight;
            } else if (!lower && !right && !open) {
                model = topLeft;
            }

            return ConfiguredModel.builder().modelFile(model).rotationY(yRot).build();
        }, new Property[]{DoorBlock.POWERED});
    }

    /* New Trap Door Block */
    public void newTrapdoorBlock(CogworkTrapDoorBlock block, ResourceLocation texture, boolean orientable) {
        newTrapdoorBlockInternal(block, key(block).toString(), texture, orientable);
    }

    public void newTrapdoorBlock(CogworkTrapDoorBlock block, String name, ResourceLocation texture, boolean orientable) {
        newTrapdoorBlockInternal(block, name + "_trapdoor", texture, orientable);
    }

    public void newTrapdoorBlockWithRenderType(CogworkTrapDoorBlock block, ResourceLocation texture, boolean orientable, String renderType) {
        newTrapdoorBlockInternalWithRenderType(block, key(block).toString(), texture, orientable, ResourceLocation.tryParse(renderType));
    }

    public void newTrapdoorBlockWithRenderType(CogworkTrapDoorBlock block, String name, ResourceLocation texture, boolean orientable, String renderType) {
        newTrapdoorBlockInternalWithRenderType(block, name + "_trapdoor", texture, orientable, ResourceLocation.tryParse(renderType));
    }

    public void newTrapdoorBlockWithRenderType(CogworkTrapDoorBlock block, ResourceLocation texture, boolean orientable, ResourceLocation renderType) {
        newTrapdoorBlockInternalWithRenderType(block, key(block).toString(), texture, orientable, renderType);
    }

    public void newTrapdoorBlockWithRenderType(CogworkTrapDoorBlock block, String name, ResourceLocation texture, boolean orientable, ResourceLocation renderType) {
        newTrapdoorBlockInternalWithRenderType(block, name + "_trapdoor", texture, orientable, renderType);
    }

    private void newTrapdoorBlockInternal(CogworkTrapDoorBlock block, String baseName, ResourceLocation texture, boolean orientable) {
        ModelFile bottom = orientable ? models().trapdoorOrientableBottom(baseName + "_bottom", texture) : models().trapdoorBottom(baseName + "_bottom", texture);
        ModelFile top = orientable ? models().trapdoorOrientableTop(baseName + "_top", texture) : models().trapdoorTop(baseName + "_top", texture);
        ModelFile open = orientable ? models().trapdoorOrientableOpen(baseName + "_open", texture) : models().trapdoorOpen(baseName + "_open", texture);
        newTrapdoorBlock(block, bottom, top, open, orientable);
    }

    private void newTrapdoorBlockInternalWithRenderType(CogworkTrapDoorBlock block, String baseName, ResourceLocation texture, boolean orientable, ResourceLocation renderType) {
        ModelFile bottom = orientable ? models().trapdoorOrientableBottom(baseName + "_bottom", texture).renderType(renderType) : models().trapdoorBottom(baseName + "_bottom", texture).renderType(renderType);
        ModelFile top = orientable ? models().trapdoorOrientableTop(baseName + "_top", texture).renderType(renderType) : models().trapdoorTop(baseName + "_top", texture).renderType(renderType);
        ModelFile open = orientable ? models().trapdoorOrientableOpen(baseName + "_open", texture).renderType(renderType) : models().trapdoorOpen(baseName + "_open", texture).renderType(renderType);
        newTrapdoorBlock(block, bottom, top, open, orientable);
    }

    public void newTrapdoorBlock(CogworkTrapDoorBlock block, ModelFile bottom, ModelFile top, ModelFile open, boolean orientable) {
        getVariantBuilder(block).forAllStatesExcept(state -> {
            int xRot = 0;
            int yRot = ((int) state.getValue(CogworkTrapDoorBlock.FACING).toYRot()) + 180;
            boolean isOpen = state.getValue(CogworkTrapDoorBlock.OPEN);
            if (orientable && isOpen && state.getValue(CogworkTrapDoorBlock.HALF) == Half.TOP) {
                xRot += 180;
                yRot += 180;
            }
            if (!orientable && !isOpen) {
                yRot = 0;
            }
            yRot %= 360;

            // Determine the correct model file cleanly without nested ternaries
            ModelFile model;
            if (isOpen) {
                model = open;
            } else if (state.getValue(CogworkTrapDoorBlock.HALF) == Half.TOP) {
                model = top;
            } else {
                model = bottom;
            }

            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationX(xRot)
                    .rotationY(yRot)
                    .build();
        }, CogworkTrapDoorBlock.POWERED, CogworkTrapDoorBlock.WATERLOGGED);
    }
}
