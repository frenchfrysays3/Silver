package com.lucasfry.silver.registry;

import com.lucasfry.silver.Silver;
import com.lucasfry.silver.item.ModArmorMaterials;
import com.lucasfry.silver.item.ModToolMaterials;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;

public class ModItems {
    public static final Item RAW_SILVER = registerItem("raw_silver",
            new Item(new FabricItemSettings()));

    public static final Item SILVER_INGOT = registerItem("silver_ingot",
            new Item(new FabricItemSettings()));

    public static final Item SILVER_NUGGET = registerItem("silver_nugget",
            new Item(new FabricItemSettings()));

    public static final Item SILVER_SWORD = registerItem("silver_sword",
            new SwordItem(ModToolMaterials.SILVER, 3, -2.4f, new FabricItemSettings()));

    public static final Item SILVER_PICKAXE = registerItem("silver_pickaxe",
            new PickaxeItem(ModToolMaterials.SILVER, 1, -2.8f, new FabricItemSettings()));

    public static final Item SILVER_AXE = registerItem("silver_axe",
            new AxeItem(ModToolMaterials.SILVER, 5.0f, -3.0f, new FabricItemSettings()));

    public static final Item SILVER_SHOVEL = registerItem("silver_shovel",
            new ShovelItem(ModToolMaterials.SILVER, 1.5f, -3.0f, new FabricItemSettings()));

    public static final Item SILVER_HOE = registerItem("silver_hoe",
            new HoeItem(ModToolMaterials.SILVER, -3, 0.0f, new FabricItemSettings()));

    public static final Item SILVER_HELMET = registerItem("silver_helmet",
            new ArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.HELMET, new FabricItemSettings()));

    public static final Item SILVER_CHESTPLATE = registerItem("silver_chestplate",
            new ArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));

    public static final Item SILVER_LEGGINGS = registerItem("silver_leggings",
            new ArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));

    public static final Item SILVER_BOOTS = registerItem("silver_boots",
            new ArmorItem(ModArmorMaterials.SILVER, ArmorItem.Type.BOOTS, new FabricItemSettings()));

    public static final CreativeModeTab SILVER_TAB = FabricItemGroup.builder(Silver.id("silver_tab"))
            .icon(() -> new ItemStack(SILVER_INGOT))
            .title(Component.translatable("itemGroup.silver.silver_tab"))
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.SILVER_ORE);
                output.accept(ModBlocks.RAW_SILVER_BLOCK);
                output.accept(ModBlocks.SILVER_BLOCK);
                output.accept(RAW_SILVER);
                output.accept(SILVER_INGOT);
                output.accept(SILVER_NUGGET);
                output.accept(SILVER_SWORD);
                output.accept(SILVER_PICKAXE);
                output.accept(SILVER_AXE);
                output.accept(SILVER_SHOVEL);
                output.accept(SILVER_HOE);
                output.accept(SILVER_HELMET);
                output.accept(SILVER_CHESTPLATE);
                output.accept(SILVER_LEGGINGS);
                output.accept(SILVER_BOOTS);
            })
            .build();

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Silver.id(name), item);
    }

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(RAW_SILVER);
            entries.accept(SILVER_INGOT);
            entries.accept(SILVER_NUGGET);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(SILVER_SWORD);
            entries.accept(SILVER_AXE);
            entries.accept(SILVER_HELMET);
            entries.accept(SILVER_CHESTPLATE);
            entries.accept(SILVER_LEGGINGS);
            entries.accept(SILVER_BOOTS);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(SILVER_PICKAXE);
            entries.accept(SILVER_AXE);
            entries.accept(SILVER_SHOVEL);
            entries.accept(SILVER_HOE);
        });
    }
}
