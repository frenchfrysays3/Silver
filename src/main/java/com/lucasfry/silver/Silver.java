package com.lucasfry.silver;

import com.lucasfry.silver.registry.ModBlocks;
import com.lucasfry.silver.registry.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Silver.MODID)
public class Silver {
    public static final String MODID = "silver";
    private static final Logger LOGGER = LogUtils.getLogger();
    public static CreativeModeTab SILVER_TAB;

    public Silver(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerCreativeTabs);
        modEventBus.addListener(this::addCreative);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Silver mod loaded!");
    }

    private void registerCreativeTabs(CreativeModeTabEvent.Register event) {
        SILVER_TAB = event.registerCreativeModeTab(new ResourceLocation(MODID, "silver_tab"), builder -> builder
                .icon(() -> new ItemStack(ModItems.SILVER_INGOT.get()))
                .title(Component.translatable("itemGroup.silver.silver_tab"))
                .displayItems((parameters, output) -> {
                    output.accept(ModBlocks.SILVER_ORE.get());
                    output.accept(ModBlocks.RAW_SILVER_BLOCK.get());
                    output.accept(ModBlocks.SILVER_BLOCK.get());
                    output.accept(ModItems.RAW_SILVER.get());
                    output.accept(ModItems.SILVER_INGOT.get());
                    output.accept(ModItems.SILVER_NUGGET.get());
                    output.accept(ModItems.SILVER_SWORD.get());
                    output.accept(ModItems.SILVER_PICKAXE.get());
                    output.accept(ModItems.SILVER_AXE.get());
                    output.accept(ModItems.SILVER_SHOVEL.get());
                    output.accept(ModItems.SILVER_HOE.get());
                    output.accept(ModItems.SILVER_HELMET.get());
                    output.accept(ModItems.SILVER_CHESTPLATE.get());
                    output.accept(ModItems.SILVER_LEGGINGS.get());
                    output.accept(ModItems.SILVER_BOOTS.get());
                })
        );
    }

    private void addCreative(CreativeModeTabEvent.BuildContents event) {
        if (event.getTab() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.RAW_SILVER);
            event.accept(ModItems.SILVER_INGOT);
            event.accept(ModItems.SILVER_NUGGET);
        }
        if (event.getTab() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.SILVER_BLOCK);
        }
        if (event.getTab() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.SILVER_ORE);
            event.accept(ModBlocks.RAW_SILVER_BLOCK);
        }
        if (event.getTab() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.SILVER_SWORD);
            event.accept(ModItems.SILVER_AXE);
            event.accept(ModItems.SILVER_HELMET);
            event.accept(ModItems.SILVER_CHESTPLATE);
            event.accept(ModItems.SILVER_LEGGINGS);
            event.accept(ModItems.SILVER_BOOTS);
        }
        if (event.getTab() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.SILVER_PICKAXE);
            event.accept(ModItems.SILVER_AXE);
            event.accept(ModItems.SILVER_SHOVEL);
            event.accept(ModItems.SILVER_HOE);
        }
    }
}
