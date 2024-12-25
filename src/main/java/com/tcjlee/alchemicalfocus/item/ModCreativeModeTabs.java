package com.tcjlee.alchemicalfocus.item;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AlchemicalFocusMod.MODID);

    public static final Supplier<CreativeModeTab> ALCHEMICAL_FOCUS_TAB = CREATIVE_MODE_TAB.register("alchemical_focus_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.ALCHEMICAL_FOCUS_ITEM.get()))
                    .title(Component.translatable("creativetab.alchemicalfocusmod.alchemical_focus_tab"))
                    .displayItems((itemsDisplayParameters, output) -> {
                      output.accept(ModItems.ALCHEMICAL_FOCUS_ITEM);
                        output.accept(ModItems.ALCHEMICAL_SEPARATOR);
                        output.accept(ModItems.ALCHEMICAL_VORTEX);

                        output.accept(ModItems.INFUSED_COAL);

                        output.accept(ModItems.ESSENCE_FRAGMENT);
                        output.accept(ModItems.ALCHEMICAL_ESSENCE);

                        output.accept(ModItems.INFUSED_ENDER_PEARL);
                        output.accept(ModItems.UNSTABLE_FRAGMENT);
                        output.accept(ModItems.UNSTABLE_ESSENCE);


                        output.accept(ModItems.TELEPORTER_WAND);

                        output.accept(ModItems.DRAGON_SCALE);
                        output.accept(ModItems.INFUSED_DRAGON_SCALE);


                        output.accept(ModItems.DRAGON_SPAWN_EGG);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
