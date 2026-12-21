//? if neoforge {
/*package com.yori3o.esw_fabric.common;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = ESWR.MOD_ID)
public record IslandModifier(HolderGetter<PlacedFeature> features) implements BiomeModifier {
    private record Entry(Predicate<Holder<Biome>> matches, GenerationStep.Decoration step,
                         ResourceKey<PlacedFeature> feature) {}

    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final MapCodec<IslandModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
        instance.group(RegistryOps.<PlacedFeature, IslandModifier>retrieveGetter(Registries.PLACED_FEATURE))
            .apply(instance, IslandModifier::new));

    static void add(Predicate<Holder<Biome>> matches, GenerationStep.Decoration step,
                    ResourceKey<PlacedFeature> key) {
        ENTRIES.add(new Entry(matches, step, key));
    }

    // Every biome must agree on the order of shared placed features.
    static void sort() {
        ENTRIES.sort(java.util.Comparator.comparing(entry -> entry.feature.identifier()));
    }

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS,
            Identifier.fromNamespaceAndPath(ESWR.MOD_ID, "islands"), () -> CODEC);
    }

    @Override public MapCodec<? extends BiomeModifier> codec() { return CODEC; }

    @Override
    public void modify(
        //? if >=26.3 {
        net.minecraft.core.RegistryAccess registries,
        //? }
        Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder
    ) {
        if (phase != Phase.ADD) return;
        var added = new HashSet<ResourceKey<PlacedFeature>>();
        for (var entry : ENTRIES) {
            if (entry.matches.test(biome) && added.add(entry.feature)) {
                features.get(entry.feature).ifPresent(holder ->
                    builder.getGenerationSettings().addFeature(entry.step, holder));
            }
        }
    }
}
*///? }
