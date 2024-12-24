package com.tcjlee.alchemicalfocus.entity;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.entity.custom.DragonEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, AlchemicalFocusMod.MODID);

    public static final Supplier<EntityType<DragonEntity>> DRAGON =
            ENTITY_TYPES.register("dragon", () -> EntityType.Builder.of(DragonEntity::new, MobCategory.MONSTER)
                    .sized(1.5f, 1.7f).build("dragon"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
