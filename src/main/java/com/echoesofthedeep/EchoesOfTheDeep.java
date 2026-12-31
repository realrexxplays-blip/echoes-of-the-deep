package com.echoesofthedeep;

import com.echoesofthedeep.registry.ModBlocks;
import com.echoesofthedeep.registry.ModItems;
import com.echoesofthedeep.world.ModWorldGeneration;
import com.echoesofthedeep.world.ModFeatures;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EchoesOfTheDeep implements ModInitializer {
    public static final String MOD_ID = "echoesofthedeep";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModItems.initialize();
        ModFeatures.initialize();
        ModWorldGeneration.initialize();
        LOGGER.info("Echoes of the Deep has awakened.");
    }
}
