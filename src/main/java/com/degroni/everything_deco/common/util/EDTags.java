package com.degroni.everything_deco.common.util;

import com.degroni.everything_deco.EverythingDeco;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class EDTags {
    public static class Blocks {
        private static TagKey<Block> createBlockTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, name));
        }


        public static TagKey<Block> RIVER_REPLACEABLES = createBlockTag("river_replaceables");
    }
    public static class Items {
        private static TagKey<Item> createItemTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, name));
        }


//        public static TagKey<Item> EXAMPLE = createItemTag("example");
    }
    public static class Biomes {
        private static TagKey<Biome> createBiomeTag(String name) {
            return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, name));
        }


//        public static TagKey<Biome> IS_WATER = createBiomeTag("is_water");
    }
}
