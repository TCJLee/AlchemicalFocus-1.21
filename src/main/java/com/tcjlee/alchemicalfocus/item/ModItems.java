package com.tcjlee.alchemicalfocus.item;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.entity.ModEntities;
import com.tcjlee.alchemicalfocus.item.custom.FuelItem;
import com.tcjlee.alchemicalfocus.item.custom.TeleporterWandItem;
import com.tcjlee.alchemicalfocus.item.custom.UnconsumableItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AlchemicalFocusMod.MODID);

    public static final DeferredItem<Item> ALCHEMICAL_FOCUS_ITEM = ITEMS.register("alchemical_focus",
            () -> new UnconsumableItem(new Item.Properties()
                    .stacksTo(1)));

    public static final DeferredItem<Item> ALCHEMICAL_SEPARATOR = ITEMS.register("alchemical_separator",
            () -> new UnconsumableItem(new Item.Properties()
                    .stacksTo(1)));

    public static final DeferredItem<Item> ALCHEMICAL_VORTEX = ITEMS.register("alchemical_vortex",
            () -> new UnconsumableItem(new Item.Properties()
                    .stacksTo(1)));


    public static final DeferredItem<Item> INFUSED_COAL = ITEMS.register("infused_coal",
            () -> new FuelItem(new Item.Properties(), 20*10*64));


    public static final DeferredItem<Item> ESSENCE_FRAGMENT = ITEMS.register("essence_fragment",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ALCHEMICAL_ESSENCE = ITEMS.register("alchemical_essence",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)));


    public static final DeferredItem<Item> INFUSED_ENDER_PEARL = ITEMS.register("infused_ender_pearl",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNSTABLE_FRAGMENT = ITEMS.register("unstable_fragment",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> UNSTABLE_ESSENCE = ITEMS.register("unstable_essence",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> TELEPORTER_WAND = ITEMS.register("teleporter_wand",
            () -> new TeleporterWandItem(new Item.Properties()
                    .stacksTo(1)));

    public static final DeferredItem<Item> DRAGON_SPAWN_EGG = ITEMS.register("dragon_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.DRAGON, 0xff1010, 0xff0707,
                    new Item.Properties()));


    public static final DeferredItem<Item> DRAGON_SCALE = ITEMS.register("dragon_scale",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> INFUSED_DRAGON_SCALE = ITEMS.register("infused_dragon_scale",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
