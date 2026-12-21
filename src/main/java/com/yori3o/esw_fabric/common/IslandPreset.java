//? if >=26.1 && <26.3 {
package com.yori3o.esw_fabric.common;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;

public final class IslandPreset {
    private static final ResourceKey<net.minecraft.world.level.levelgen.NoiseGeneratorSettings> SETTINGS =
        ResourceKey.create(Registries.NOISE_SETTINGS, Identifier.parse("exosphere:islands"));

    private IslandPreset() {}

    public static boolean isIslands(ChunkGenerator generator) {
        return generator instanceof NoiseBasedChunkGenerator noise && noise.stable(SETTINGS);
    }
}
//? }
