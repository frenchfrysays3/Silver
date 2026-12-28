package com.lucasfry.silver.registry;

import com.lucasfry.silver.Silver;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final Item SILVER_INGOT = registerItem("silver_ingot",
        new Item(new FabricItemSettings()));

    public static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Silver.id(name), item);
    }

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(SILVER_INGOT);
        });
    }
}
