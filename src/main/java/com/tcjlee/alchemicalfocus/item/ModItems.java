package com.tcjlee.alchemicalfocus.item;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.item.custom.UnconsumavleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AlchemicalFocusMod.MODID);

    public static final DeferredItem<Item> ALCHEMICAL_FOCUS_ITEM = ITEMS.register("alchemical_focus",
            () -> new UnconsumavleItem(new Item.Properties()
                    .stacksTo(1)));


    public static final DeferredItem<Item> ALCHEMICAL_SEPARATOR = ITEMS.register("alchemical_separator",
            () -> new UnconsumavleItem(new Item.Properties()
                    .stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
