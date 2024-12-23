package com.tcjlee.alchemicalfocus.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

public class TeleporterWandItem extends Item {
    public TeleporterWandItem(Properties properties) {
        super(properties);
    }

    private static final double TELEPORT_DIST = 16.0;

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        player.getCooldowns().addCooldown(this, 20);

        if (level instanceof ServerLevel serverlevel) {
            Vec3 newPos = new Vec3(0, 0, TELEPORT_DIST);
            if (player.getXRot() <= 89 && player.getXRot() >= -89) {
                float yRotRad = (float) (player.getYRot() * Mth.PI / 180.0);
                newPos = newPos.yRot(yRotRad);
                newPos = newPos.multiply(-1, 1, 1);

                float xRotRad = (float) (player.getXRot() * Mth.PI / 180.0);
                double newPosY = (Mth.sin(xRotRad) / Mth.sin(Mth.HALF_PI - xRotRad)) * TELEPORT_DIST;
                newPos = newPos.add(0, newPosY, 0);
                newPos = newPos.normalize();
                newPos = newPos.scale(TELEPORT_DIST);
            } else if (player.getXRot() > 89) {
                newPos = new Vec3(0, TELEPORT_DIST, 0);
            } else {
                newPos = new Vec3(0, -TELEPORT_DIST, 0);
            }
            newPos = newPos.multiply(1, -1, 1);


            player.changeDimension(
                    new DimensionTransition(
                            serverlevel, player.position().add(newPos), player.getDeltaMovement(), player.getYRot(), player.getXRot(), DimensionTransition.DO_NOTHING
                    )
            );
            player.resetFallDistance();
            this.playSound(serverlevel, player.position());
        }

        return super.use(level, player, usedHand);
    }


    private void playSound(Level level, Vec3 pos) {
        level.playSound(null, pos.x, pos.y, pos.z, SoundEvents.PLAYER_TELEPORT, SoundSource.PLAYERS);
    }
}
