package com.tcjlee.alchemicalfocus.event;

import com.tcjlee.alchemicalfocus.AlchemicalFocusMod;
import com.tcjlee.alchemicalfocus.entity.ModEntities;
import com.tcjlee.alchemicalfocus.entity.client.DragonModel;
import com.tcjlee.alchemicalfocus.entity.custom.DragonEntity;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = AlchemicalFocusMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DragonModel.LAYER_LOCATION, DragonModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DRAGON.get(), DragonEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(ModEntities.DRAGON.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.WORLD_SURFACE_WG,
                DragonEntity::checkDragonSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
