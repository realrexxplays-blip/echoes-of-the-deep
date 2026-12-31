package com.echoesofthedeep.world;

import com.echoesofthedeep.EchoesOfTheDeep;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;

public final class ModFeatures {
    public static final Feature<DefaultFeatureConfig> ANCIENT_RUIN = Registry.register(
            Registries.FEATURE,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "ancient_ruin"),
            new AncientRuinFeature()
    );

    private ModFeatures() {}

    public static void initialize() {
        EchoesOfTheDeep.LOGGER.info("Registered procedural ancient civilization ruins.");
    }
}
