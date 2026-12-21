//? if >=26.1 && <26.3 {
package com.yori3o.esw_fabric.common.mixin;

import com.yori3o.esw_fabric.common.IslandPreset;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlacedFeature.class)
abstract class IslandFeatures {
    @Inject(method = "placeWithBiomeCheck", at = @At("HEAD"), cancellable = true)
    private void exosphere$filter(WorldGenLevel level, ChunkGenerator generator, RandomSource random,
                                  BlockPos pos, CallbackInfoReturnable<Boolean> result) {
        if (IslandPreset.isIslands(generator)) return;
        var id = level.registryAccess().lookupOrThrow(Registries.PLACED_FEATURE)
            .getKey((PlacedFeature) (Object) this);
        if (id != null && id.getNamespace().equals("exosphere")) result.setReturnValue(false);
    }
}
//? }
