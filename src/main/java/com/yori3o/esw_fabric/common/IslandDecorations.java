//? if fabric && >=26.1 && <26.3 {
package com.yori3o.esw_fabric.common;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

final class IslandDecorations {
    private record Entry(GenerationStep.Decoration step, ResourceKey<PlacedFeature> key) {}

    // Biomes may share tags. Register each feature once, in the same order everywhere.
    private static final Map<Entry, Predicate<BiomeSelectionContext>> ENTRIES = new TreeMap<>(
        Comparator.comparing(Entry::step).thenComparing(entry -> entry.key.identifier()));

    static void add(Predicate<BiomeSelectionContext> biomes, GenerationStep.Decoration step,
                    ResourceKey<PlacedFeature> feature) {
        ENTRIES.merge(new Entry(step, feature), biomes, Predicate::or);
    }

    static void register() {
        ENTRIES.forEach((entry, biomes) ->
            BiomeModifications.addFeature(biomes, entry.step, entry.key));
        ENTRIES.clear();
    }
}
//? }
