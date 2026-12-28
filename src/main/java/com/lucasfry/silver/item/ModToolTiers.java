package com.lucasfry.silver.item;

import com.lucasfry.silver.Silver;
import com.lucasfry.silver.registry.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    public static final Tier SILVER = TierSortingRegistry.registerTier(
        new ForgeTier(3, 1796, 8.5f, 3.5f, 18,
            BlockTags.NEEDS_DIAMOND_TOOL, () -> Ingredient.of(ModItems.SILVER_INGOT.get())),
        new ResourceLocation(Silver.MODID, "silver"),
        List.of(Tiers.DIAMOND),
        List.of(Tiers.NETHERITE)
    );
}