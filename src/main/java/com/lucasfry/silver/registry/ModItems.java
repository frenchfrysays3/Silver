package com.lucasfry.silver.registry;

import com.lucasfry.silver.Silver;
import com.lucasfry.silver.item.ModToolTiers;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = 
        DeferredRegister.create(ForgeRegistries.ITEMS, Silver.MODID);
    
    public static final RegistryObject<Item> SILVER_INGOT = ITEMS.register("silver_ingot",
        () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SILVER_SWORD = ITEMS.register("silver_sword",
        () -> new SwordItem(ModToolTiers.SILVER, 3, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> SILVER_PICKAXE = ITEMS.register("silver_pickaxe",
        () -> new PickaxeItem(ModToolTiers.SILVER, 1, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> SILVER_AXE = ITEMS.register("silver_axe",
        () -> new AxeItem(ModToolTiers.SILVER, 5.0f, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> SILVER_SHOVEL = ITEMS.register("silver_shovel",
        () -> new ShovelItem(ModToolTiers.SILVER, 1.5f, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> SILVER_HOE = ITEMS.register("silver_hoe",
        () -> new HoeItem(ModToolTiers.SILVER, -3, 0.0f, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
