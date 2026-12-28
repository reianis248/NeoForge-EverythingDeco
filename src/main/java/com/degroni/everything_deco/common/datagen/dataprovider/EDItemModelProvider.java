package com.degroni.everything_deco.common.datagen.dataprovider;

import com.degroni.everything_deco.EverythingDeco;
import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Objects;

public class EDItemModelProvider extends ItemModelProvider {
    public EDItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, EverythingDeco.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        vanillaTextureWallItem(EDWalls.SMALL_OAK_LOG, Blocks.OAK_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_SPRUCE_LOG, Blocks.SPRUCE_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_BIRCH_LOG, Blocks.BIRCH_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_JUNGLE_LOG, Blocks.JUNGLE_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_ACACIA_LOG, Blocks.ACACIA_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_DARK_OAK_LOG, Blocks.DARK_OAK_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_MANGROVE_LOG, Blocks.MANGROVE_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_CHERRY_LOG, Blocks.CHERRY_LOG);
        vanillaTextureWallItem(EDWalls.SMALL_CACTUS, Blocks.CACTUS);

        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_OAK_LOG, Blocks.STRIPPED_OAK_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_SPRUCE_LOG, Blocks.STRIPPED_SPRUCE_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_BIRCH_LOG, Blocks.STRIPPED_BIRCH_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_JUNGLE_LOG, Blocks.STRIPPED_JUNGLE_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_ACACIA_LOG, Blocks.STRIPPED_ACACIA_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG, Blocks.STRIPPED_DARK_OAK_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_MANGROVE_LOG, Blocks.STRIPPED_MANGROVE_LOG);
        vanillaTextureWallItem(EDWalls.STRIPPED_SMALL_CHERRY_LOG, Blocks.STRIPPED_CHERRY_LOG);


        wallItem(EDWalls.RIVERSTONE_WALL, EDStoneBlocks.RIVERSTONE);
        wallItem(EDWalls.DARK_RIVERSTONE_WALL, EDStoneBlocks.DARK_RIVERSTONE);
        wallItem(EDWalls.WETSTONE_WALL, EDStoneBlocks.WETSTONE);
        wallItem(EDWalls.WHITE_ROCK_SALT_WALL, EDBuildingBlocks.WHITE_ROCK_SALT);
        wallItem(EDWalls.PINK_ROCK_SALT_WALL, EDBuildingBlocks.PINK_ROCK_SALT);

        wallItem(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL, EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT);
        wallItem(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL, EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT);

        wallItem(EDWalls.COBBLESTONE_BRICK_WALL, EDBuildingBlocks.COBBLESTONE_BRICKS);
        wallItem(EDWalls.DEEPSLATE_BRICK_WALL, EDBuildingBlocks.DEEPSLATE_BRICKS);
        wallItem(EDWalls.BLACKSTONE_BRICK_WALL, EDBuildingBlocks.BLACKSTONE_BRICKS);
        wallItem(EDWalls.RIVERSTONE_BRICK_WALL, EDBuildingBlocks.RIVERSTONE_BRICKS);
        wallItem(EDWalls.DARK_RIVERSTONE_BRICK_WALL, EDBuildingBlocks.DARK_RIVERSTONE_BRICKS);
        wallItem(EDWalls.WETSTONE_BRICK_WALL, EDBuildingBlocks.WETSTONE_BRICKS);
        wallItem(EDWalls.WHITE_ROCK_SALT_BRICK_WALL, EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS);
        wallItem(EDWalls.PINK_ROCK_SALT_BRICK_WALL, EDBuildingBlocks.PINK_ROCK_SALT_BRICKS);

        wallItem(EDWalls.BIG_RIVERSTONE_BRICK_WALL, EDBuildingBlocks.BIG_RIVERSTONE_BRICKS);
        wallItem(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL, EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS);
        wallItem(EDWalls.BIG_WETSTONE_BRICK_WALL, EDBuildingBlocks.BIG_WETSTONE_BRICKS);

        basicItem(EDMetalBlocks.BRONZE_DOOR.asItem());
        basicBlockItem(EDMetalBlocks.BRONZE_BARS.asItem());
        basicItem(EDMetalBlocks.TIN_DOOR.asItem());
        basicBlockItem(EDMetalBlocks.TIN_BARS.asItem());

        basicItem(EDModItems.WHITE_SALT.get());
        basicItem(EDModItems.PINK_SALT.get());
        basicItem(EDModItems.RAW_TIN.get());
        basicItem(EDModItems.TIN_INGOT.get());
        basicItem(EDModItems.CAST_IRON_INGOT.get());
        basicItem(EDModItems.STEEL_INGOT.get());
        basicItem(EDModItems.BRONZE_INGOT.get());
        basicItem(EDModItems.SINISTEEL_INGOT.get());
        basicItem(EDModItems.COPPER_SHEET.get());
        basicItem(EDModItems.GOLD_SHEET.get());
        basicItem(EDModItems.IRON_SHEET.get());

        simpleBlockItem(EDNaturalBlocks.BLANCHED_NYLIUM.get());
    }

    public ItemModelBuilder basicBlockItem(Item item) {
        return basicBlockItem(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)));
    }

    public ItemModelBuilder basicBlockItem(ResourceLocation item) {
        return getBuilder(item.toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(item.getNamespace(), "block/" + item.getPath()));
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void customSimpleBlockItem(DeferredBlock<?> block) {
        this.withExistingParent(block.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, "block/" + block.getId().getPath()));
    }

    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void newWallItem(DeferredBlock<?> block, Block baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath("everything_deco",
                        "block/" + BuiltInRegistries.BLOCK.getKey(baseBlock).getPath()));
    }

    public void vanillaTextureWallItem(DeferredBlock<?> block, Block baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath("minecraft",
                        "block/" + BuiltInRegistries.BLOCK.getKey(baseBlock).getPath()));
    }
}
