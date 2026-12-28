package com.lucasfry.silver.registry;

import com.lucasfry.silver.Silver;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.Material;

public class ModBlocks {
    public static final Block SILVER_BLOCK = registerBlock("silver_block",
            new Block(FabricBlockSettings.of(Material.METAL)
                    .strength(10.0f, 12.0f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    public static final Block RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
            new Block(FabricBlockSettings.of(Material.STONE)
                    .strength(5.0f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final Block SILVER_ORE = registerBlock("silver_ore",
            new Block(FabricBlockSettings.of(Material.STONE)
                    .strength(4.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    private static Block registerBlock(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Silver.id(name),
                new BlockItem(block, new FabricItemSettings()));
        return Registry.register(BuiltInRegistries.BLOCK, Silver.id(name), block);
    }

    public static void registerModBlocks() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            entries.accept(SILVER_BLOCK);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.accept(SILVER_ORE);
            entries.accept(RAW_SILVER_BLOCK);
        });
    }
}
