package com.tcjlee.alchemicalfocus.datagen;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, AlchemicalFocusMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.ALCHEMICAL_FOCUS_ITEM.get());
        basicItem(ModItems.ALCHEMICAL_SEPARATOR.get());
        basicItem(ModItems.ALCHEMICAL_VORTEX.get());

        basicItem(ModItems.INFUSED_COAL.get());

        basicItem(ModItems.ESSENCE_FRAGMENT.get());
        basicItem(ModItems.ALCHEMICAL_ESSENCE.get());

        basicItem(ModItems.INFUSED_ENDER_PEARL.get());
        basicItem(ModItems.UNSTABLE_FRAGMENT.get());
        basicItem(ModItems.UNSTABLE_ESSENCE.get());

        basicItem(ModItems.TELEPORTER_WAND.get());

        basicItem(ModItems.DRAGON_SCALE.get());
        basicItem(ModItems.INFUSED_DRAGON_SCALE.get());

        withExistingParent(ModItems.DRAGON_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }
}
