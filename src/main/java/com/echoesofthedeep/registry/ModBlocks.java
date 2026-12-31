package com.echoesofthedeep.registry;

import com.echoesofthedeep.EchoesOfTheDeep;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    public static final Block RESONANT_CRYSTAL = register("resonant_crystal",
            new Block(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK).strength(3.0f, 6.0f).luminance(state -> 9)));
    public static final Block ANCIENT_STONE_BRICKS = register("ancient_stone_bricks",
            new Block(AbstractBlock.Settings.copy(Blocks.STONE_BRICKS).strength(3.5f, 6.0f)));
    public static final Block CARVED_ANCIENT_STONE = register("carved_ancient_stone",
            new Block(AbstractBlock.Settings.copy(Blocks.CHISELED_STONE_BRICKS).strength(4.0f, 8.0f)));
    public static final Block RESONANT_LAMP = register("resonant_lamp",
            new Block(AbstractBlock.Settings.copy(Blocks.SEA_LANTERN).strength(2.0f, 6.0f).luminance(state -> 15)));
    public static final Block MEMORY_GLASS = register("memory_glass",
            new Block(AbstractBlock.Settings.copy(Blocks.TINTED_GLASS).strength(1.0f, 1.0f).nonOpaque()));
    public static final Block ANCIENT_METAL_BLOCK = register("ancient_metal_block",
            new Block(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(5.0f, 9.0f)));

    private static Block register(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(EchoesOfTheDeep.MOD_ID, name), block);
    }

    public static void initialize() {
        EchoesOfTheDeep.LOGGER.info("Registered ancient civilization building blocks.");
    }

    private ModBlocks() {}
}
