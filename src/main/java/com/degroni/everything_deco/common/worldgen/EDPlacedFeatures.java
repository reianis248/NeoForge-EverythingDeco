package com.degroni.everything_deco.common.worldgen;

import com.boundedteam.cogwork.common.worldgen.CogworkOrePlacement;
import com.degroni.everything_deco.EverythingDeco;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class EDPlacedFeatures {
    public static final ResourceKey<PlacedFeature> TIN_ORE_PLACED_KEY = registerKey("tin_ore_placed");
    public static final ResourceKey<PlacedFeature> DEEPSLATE_TIN_ORE_PLACED_KEY = registerKey("deepslate_tin_ore_placed");
    public static final ResourceKey<PlacedFeature> RIVER_STONES_PLACED_KEY = registerKey("river_stones_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, TIN_ORE_PLACED_KEY, configuredFeatures.getOrThrow(EDConfiguredFeatures.OVERWORLD_TIN_ORE_KEY),
                CogworkOrePlacement.commonOrePlacement(4, HeightRangePlacement.uniform(VerticalAnchor.absolute(-8), VerticalAnchor.absolute(28))));
        register(context, DEEPSLATE_TIN_ORE_PLACED_KEY, configuredFeatures.getOrThrow(EDConfiguredFeatures.OVERWORLD_DEEPSLATE_TIN_ORE_KEY),
                CogworkOrePlacement.commonOrePlacement(4, HeightRangePlacement.uniform(VerticalAnchor.absolute(-15), VerticalAnchor.absolute(48))));

//      Default
        /**
        register(context, RIVERSTONE_PLACED_KEY, configuredFeatures.getOrThrow(EDConfiguredFeatures.OVERWORLD_RIVERSTONE_KEY),
                List.of(RarityFilter.onAverageOnceEvery(6),
                        InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(60)),
                        BiomeFilter.biome()));
        **/

//      River Placement
        register(context, RIVER_STONES_PLACED_KEY, configuredFeatures.getOrThrow(EDConfiguredFeatures.OVERWORLD_RIVER_STONE_BLOCKS_KEY),
                List.of(CountPlacement.of(2),
                        InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                        BiomeFilter.biome()));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(EverythingDeco.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
