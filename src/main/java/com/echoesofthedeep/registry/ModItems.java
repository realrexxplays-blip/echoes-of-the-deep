package com.echoesofthedeep.registry;

import com.echoesofthedeep.EchoesOfTheDeep;
import com.echoesofthedeep.item.EchoCompassItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item RESONANT_CRYSTAL = blockItem("resonant_crystal", ModBlocks.RESONANT_CRYSTAL);
    public static final Item ANCIENT_STONE_BRICKS = blockItem("ancient_stone_bricks", ModBlocks.ANCIENT_STONE_BRICKS);
    public static final Item CARVED_ANCIENT_STONE = blockItem("carved_ancient_stone", ModBlocks.CARVED_ANCIENT_STONE);
    public static final Item RESONANT_LAMP = blockItem("resonant_lamp", ModBlocks.RESONANT_LAMP);
    public static final Item MEMORY_GLASS = blockItem("memory_glass", ModBlocks.MEMORY_GLASS);
    public static final Item ANCIENT_METAL_BLOCK = blockItem("ancient_metal_block", ModBlocks.ANCIENT_METAL_BLOCK);

    public static final Item ECHO_COMPASS = Registry.register(Registries.ITEM,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "echo_compass"),
            new EchoCompassItem(new Item.Settings().maxCount(1)));
    public static final Item MEMORY_LANTERN = Registry.register(Registries.ITEM,
            Identifier.of(EchoesOfTheDeep.MOD_ID, "memory_lantern"),
            new Item(new Item.Settings().maxCount(1)));

    private static Item blockItem(String name, net.minecraft.block.Block block) {
        return Registry.register(Registries.ITEM, Identifier.of(EchoesOfTheDeep.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> entries.add(RESONANT_CRYSTAL));
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ANCIENT_STONE_BRICKS);
            entries.add(CARVED_ANCIENT_STONE);
            entries.add(ANCIENT_METAL_BLOCK);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(RESONANT_LAMP);
            entries.add(MEMORY_GLASS);
            entries.add(MEMORY_LANTERN);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> entries.add(ECHO_COMPASS));
        EchoesOfTheDeep.LOGGER.info("Registered Echoes of the Deep blocks and relics.");
    }

    private ModItems() {}
}
