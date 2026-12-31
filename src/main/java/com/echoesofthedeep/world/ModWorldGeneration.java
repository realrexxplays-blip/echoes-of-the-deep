package com.echoesofthedeep.world;

import com.echoesofthedeep.EchoesOfTheDeep;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;

/**
 * Hooks the data-driven Resonant Crystal ore feature into Overworld generation.
 */
public final class ModWorldGeneration {
    private static final RegistryKey<net.minecraft.world.gen.feature.PlacedFeature> ANCIENT_RUIN =
            RegistryKey.of(RegistryKeys.PLACED_FEATURE,
                    Identifier.of(EchoesOfTheDeep.MOD_ID, "ancient_ruin"));

    private static final RegistryKey<net.minecraft.world.gen.feature.PlacedFeature> RESONANT_CRYSTAL_ORE =
            RegistryKey.of(RegistryKeys.PLACED_FEATURE,
                    Identifier.of(EchoesOfTheDeep.MOD_ID, "resonant_crystal_ore"));

    private ModWorldGeneration() {}

    public static void initialize() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                RESONANT_CRYSTAL_ORE
        );
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_STRUCTURES,
                ANCIENT_RUIN
        );
        EchoesOfTheDeep.LOGGER.info("Added Resonant Crystal ore and ancient ruin generation to Overworld biomes.");
    }
}
