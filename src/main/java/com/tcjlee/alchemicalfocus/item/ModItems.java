package com.tcjlee.alchemicalfocus.item;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.item.custom.UnconsumableItem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AlchemicalFocusMod.MODID);

    public static final DeferredItem<Item> ALCHEMICAL_FOCUS_ITEM = ITEMS.register("alchemical_focus",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)));


    public static final DeferredItem<Item> ALCHEMICAL_SEPARATOR = ITEMS.register("alchemical_separator",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
