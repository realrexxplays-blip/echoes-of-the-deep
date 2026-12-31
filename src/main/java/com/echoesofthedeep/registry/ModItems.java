package com.echoesofthedeep.registry;

import com.echoesofthedeep.EchoesOfTheDeep;
import com.echoesofthedeep.item.EchoCompassItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item RESONANT_CRYSTAL = Registry.register(
            Registries.ITEM,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "resonant_crystal"),
            new BlockItem(ModBlocks.RESONANT_CRYSTAL, new Item.Settings())
    );

    public static final Item ECHO_COMPASS = Registry.register(
            Registries.ITEM,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "echo_compass"),
            new EchoCompassItem(new Item.Settings().maxCount(1))
    );

    public static final Item MEMORY_LANTERN = Registry.register(
            Registries.ITEM,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "memory_lantern"),
            new Item(new Item.Settings().maxCount(1))
    );

    public static void initialize() {
        EchoesOfTheDeep.LOGGER.info("Registered Echo Compass, Memory Lantern, and Resonant Crystal.");
    }

    private ModItems() {}
}
