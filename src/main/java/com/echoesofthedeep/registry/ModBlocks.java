package com.echoesofthedeep.registry;

import com.echoesofthedeep.EchoesOfTheDeep;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    public static final Block RESONANT_CRYSTAL = Registry.register(
            Registries.BLOCK,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "resonant_crystal"),
            new Block(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK)
                    .strength(3.0f, 6.0f)
                    .luminance(state -> 9))
    );

    public static void initialize() {
        EchoesOfTheDeep.LOGGER.info("Registered foundational deep-world blocks.");
    }

    private ModBlocks() {}
}
