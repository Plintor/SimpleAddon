package com.simple.addon.utils.ion;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public class PlayerUtil {

    public static PlayerEntity getPlayerByName(String name) {
        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof PlayerEntity player) if (player.getEntityName().equalsIgnoreCase(name)) return player;
        }
        return null;
    }


    public static boolean isHoldingGap() {
        //TODO make offhand boolean
        return mc.player.getMainHandStack().getItem() == Items.ENCHANTED_GOLDEN_APPLE;//|| mc.player.getOffHandStack().getItem() == Items.ENCHANTED_GOLDEN_APPLE;
    }

    public static boolean isDead(PlayerEntity player) {
        return !player.isAlive() || player.isDead() || player.getHealth() <= 0;
    }

}
