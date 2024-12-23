package com.tcjlee.alchemicalfocus.item;

import net.minecraft.world.item.Item;

public class ModItemProperties {
    public static final Item.Properties ALCHEMICAL_FOCUS_ITEM = new Item.Properties()
            .stacksTo(1)
            .craftRemainder(ModItems.ALCHEMICAL_FOCUS_ITEM.asItem());
}
