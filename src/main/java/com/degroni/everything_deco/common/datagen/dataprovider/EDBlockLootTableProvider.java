package com.degroni.everything_deco.common.datagen.dataprovider;

import com.degroni.everything_deco.common.block.registry.*;
import com.degroni.everything_deco.common.item.EDModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;
import java.util.stream.Stream;

public class EDBlockLootTableProvider extends BlockLootSubProvider {
    public EDBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {

// Drops The Block Itself.
//        dropSelf(CaveMineralBlocks.EXAMPLE_BLOCK.get());


// Drops a Minimum to Maximum Amount of Item(s).
//        add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(),
//                block -> createMultipleOreDrops(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(), CaveMineralItems.TIDE_CRYSTAL.get(), 1, 3));

// Drops ONE item from the specified Loot Table.
//        this.add(CampedBaitCrate.BASIC_BAIT_CRATE.get(),
//                block -> LootTable.lootTable().withPool(
//                        LootPool.lootPool()
//                                .setRolls(ConstantValue.exactly(1.0F))
//                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT))));

// Drops a Random Amount of an item from the specified Loot Table.
//        this.add(CampedBaitCrate.BASIC_BAIT_CRATE.get(),
//                block -> LootTable.lootTable().withPool(
//                        LootPool.lootPool()
//                                .setRolls(UniformGenerator.between(1.0F, 5.0f))
//                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT))));

        add(EDNaturalBlocks.TIN_ORE.get(),
                block -> createMultipleOreDrops(EDNaturalBlocks.TIN_ORE.get(), EDModItems.RAW_TIN.get(), 2, 3));
        add(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get(),
                block -> createMultipleOreDrops(EDNaturalBlocks.DEEPSLATE_TIN_ORE.get(), EDModItems.RAW_TIN.get(), 2, 4));


        dropSelf(EDNaturalBlocks.LIGHT_MUD.get());
        dropSelf(EDNaturalBlocks.MUD.get());
        dropSelf(EDNaturalBlocks.BLANCHED_NYLIUM.get());

        dropSelf(EDSandBlocks.RED_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.ORANGE_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.YELLOW_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.LIME_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.GREEN_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.CYAN_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.LIGHT_BLUE_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.BLUE_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.PURPLE_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.MAGENTA_COLORFUL_SAND.get());
        dropSelf(EDSandBlocks.PINK_COLORFUL_SAND.get());

        dropSelf(EDWalls.SMALL_OAK_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_OAK_LOG.get());
        dropSelf(EDWalls.SMALL_SPRUCE_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_SPRUCE_LOG.get());
        dropSelf(EDWalls.SMALL_BIRCH_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_BIRCH_LOG.get());
        dropSelf(EDWalls.SMALL_JUNGLE_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_JUNGLE_LOG.get());
        dropSelf(EDWalls.SMALL_ACACIA_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_ACACIA_LOG.get());
        dropSelf(EDWalls.SMALL_DARK_OAK_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_DARK_OAK_LOG.get());
        dropSelf(EDWalls.SMALL_MANGROVE_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_MANGROVE_LOG.get());
        dropSelf(EDWalls.SMALL_CHERRY_LOG.get());
        dropSelf(EDWalls.STRIPPED_SMALL_CHERRY_LOG.get());
        dropSelf(EDWalls.SMALL_CACTUS.get());



        dropSelf(EDMetalBlocks.CUT_IRON.get());
        dropSelf(EDMetalBlocks.CUT_IRON_STAIRS.get());
        add(EDMetalBlocks.CUT_IRON_SLAB.get(),
                block -> createSlabItemTable(EDMetalBlocks.CUT_IRON_SLAB.get()));
        dropSelf(EDMetalBlocks.CHISELED_IRON.get());

        dropSelf(EDMetalBlocks.TIN_BLOCK.get());
        dropSelf(EDMetalBlocks.CUT_TIN.get());
        dropSelf(EDMetalBlocks.CUT_TIN_STAIRS.get());
        add(EDMetalBlocks.CUT_TIN_SLAB.get(),
                block -> createSlabItemTable(EDMetalBlocks.CUT_TIN_SLAB.get()));
        dropSelf(EDMetalBlocks.CHISELED_TIN.get());
        dropSelf(EDMetalBlocks.TIN_GRATE.get());
        add(EDMetalBlocks.TIN_DOOR.get(),
                block -> createDoorTable(EDMetalBlocks.TIN_DOOR.get()));
        dropSelf(EDMetalBlocks.TIN_TRAPDOOR.get());
        dropSelf(EDMetalBlocks.TIN_BARS.get());

        dropSelf(EDMetalBlocks.BRONZE_BLOCK.get());
        dropSelf(EDMetalBlocks.CUT_BRONZE.get());
        dropSelf(EDMetalBlocks.CUT_BRONZE_STAIRS.get());
        add(EDMetalBlocks.CUT_BRONZE_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get()));
        dropSelf(EDMetalBlocks.CHISELED_BRONZE.get());
        dropSelf(EDMetalBlocks.BRONZE_GRATE.get());
        add(EDMetalBlocks.BRONZE_DOOR.get(),
                block -> createDoorTable(EDMetalBlocks.BRONZE_DOOR.get()));
        dropSelf(EDMetalBlocks.BRONZE_TRAPDOOR.get());
        dropSelf(EDMetalBlocks.BRONZE_BARS.get());



        dropSelf(EDBuildingBlocks.COBBLESTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.COBBLESTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.COBBLESTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.COBBLESTONE_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.DEEPSLATE_BRICKS.get());
        dropSelf(EDBuildingBlocks.DEEPSLATE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.DEEPSLATE_BRICK_SLAB.get()));
        dropSelf(EDWalls.DEEPSLATE_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.BLACKSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.BLACKSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.BLACKSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.BLACKSTONE_BRICK_WALL.get());

        dropSelf(EDStoneBlocks.RIVERSTONE.get());
        dropSelf(EDBuildingBlocks.RIVERSTONE_STAIRS.get());
        add(EDBuildingBlocks.RIVERSTONE_SLAB.get(),
        block -> createSlabItemTable(EDBuildingBlocks.RIVERSTONE_SLAB.get()));
        dropSelf(EDWalls.RIVERSTONE_WALL.get());

        dropSelf(EDBuildingBlocks.RIVERSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.RIVERSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.RIVERSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.RIVERSTONE_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.BIG_RIVERSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.BIG_RIVERSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.BIG_RIVERSTONE_BRICK_WALL.get());

        dropSelf(EDStoneBlocks.DARK_RIVERSTONE.get());
        dropSelf(EDBuildingBlocks.DARK_RIVERSTONE_STAIRS.get());
        add(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.DARK_RIVERSTONE_SLAB.get()));
        dropSelf(EDWalls.DARK_RIVERSTONE_WALL.get());

        dropSelf(EDBuildingBlocks.DARK_RIVERSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.DARK_RIVERSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.DARK_RIVERSTONE_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.BIG_DARK_RIVERSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.BIG_DARK_RIVERSTONE_BRICK_WALL.get());

        dropSelf(EDStoneBlocks.WETSTONE.get());
        dropSelf(EDBuildingBlocks.WETSTONE_STAIRS.get());
        add(EDBuildingBlocks.WETSTONE_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.WETSTONE_SLAB.get()));
        dropSelf(EDWalls.WETSTONE_WALL.get());

        dropSelf(EDBuildingBlocks.WETSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.WETSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.WETSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.WETSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.WETSTONE_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.BIG_WETSTONE_BRICKS.get());
        dropSelf(EDBuildingBlocks.BIG_WETSTONE_BRICK_STAIRS.get());
        add(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.BIG_WETSTONE_BRICK_SLAB.get()));
        dropSelf(EDWalls.BIG_WETSTONE_BRICK_WALL.get());



        dropSelf(EDBuildingBlocks.WHITE_ROCK_SALT.get());
        dropSelf(EDBuildingBlocks.WHITE_ROCK_SALT_STAIRS.get());
        add(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.WHITE_ROCK_SALT_SLAB.get()));
        dropSelf(EDWalls.WHITE_ROCK_SALT_WALL.get());

        dropSelf(EDBuildingBlocks.CHISELED_WHITE_ROCK_SALT.get());
        dropSelf(EDBuildingBlocks.WHITE_ROCK_SALT_PILLAR.get());

        dropSelf(EDBuildingBlocks.WHITE_ROCK_SALT_BRICKS.get());
        dropSelf(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_STAIRS.get());
        add(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.WHITE_ROCK_SALT_BRICK_SLAB.get()));
        dropSelf(EDWalls.WHITE_ROCK_SALT_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT.get());
        dropSelf(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_STAIRS.get());
        add(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.SMOOTH_WHITE_ROCK_SALT_SLAB.get()));
        dropSelf(EDWalls.SMOOTH_WHITE_ROCK_SALT_WALL.get());


        dropSelf(EDBuildingBlocks.PINK_ROCK_SALT.get());
        dropSelf(EDBuildingBlocks.PINK_ROCK_SALT_STAIRS.get());
        add(EDBuildingBlocks.PINK_ROCK_SALT_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.PINK_ROCK_SALT_SLAB.get()));
        dropSelf(EDWalls.PINK_ROCK_SALT_WALL.get());

        dropSelf(EDBuildingBlocks.CHISELED_PINK_ROCK_SALT.get());
        dropSelf(EDBuildingBlocks.PINK_ROCK_SALT_PILLAR.get());

        dropSelf(EDBuildingBlocks.PINK_ROCK_SALT_BRICKS.get());
        dropSelf(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_STAIRS.get());
        add(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.PINK_ROCK_SALT_BRICK_SLAB.get()));
        dropSelf(EDWalls.PINK_ROCK_SALT_BRICK_WALL.get());

        dropSelf(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT.get());
        dropSelf(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_STAIRS.get());
        add(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB.get(),
                block -> createSlabItemTable(EDBuildingBlocks.SMOOTH_PINK_ROCK_SALT_SLAB.get()));
        dropSelf(EDWalls.SMOOTH_PINK_ROCK_SALT_WALL.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return Stream.of(
                EDNaturalBlocks.NATURALBLOCK,
                EDWalls.WALL,
                EDStoneBlocks.STONE,
                EDBuildingBlocks.BUILDINGBLOCK,
                EDMetalBlocks.METALBLOCK,
                EDSandBlocks.SANDBLOCK
                ).flatMap(deferredRegister -> deferredRegister.getEntries().stream())
                .map(Holder::value)
                .toList();
    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
    }
}
