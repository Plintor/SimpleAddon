package com.simple.addon.utils.gqrl;

import meteordevelopment.meteorclient.utils.world.TickRate;
import net.minecraft.block.Blocks;
import net.minecraft.client.tutorial.TutorialStep;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.apache.commons.lang3.time.DurationFormatUtils;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public class Wrapper {

    public static void disableTutorial() { mc.getTutorialManager().setStep(TutorialStep.NONE);}

    public static boolean isLagging() {
        return TickRate.INSTANCE.getTimeSinceLastTick() >= 0.8;
    }

    public static String onlineTime() {
        return DurationFormatUtils.formatDuration(System.currentTimeMillis() - System.currentTimeMillis(), "HH:mm", true);
    }

    public static float getTotalHealth(PlayerEntity p) {
        return p.getHealth() + p.getAbsorptionAmount();
    }

    public static Item getItemFromSlot(Integer slot) {
        if (slot == -1) return null;
        if (slot == 45) return mc.player.getOffHandStack().getItem();
        return mc.player.getInventory().getStack(slot).getItem();
    }

    public static void updateSlot(int newSlot) {
        //mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(newSlot));
        mc.player.getInventory().selectedSlot = newSlot;
    }


    public static void swingHand(boolean offhand) {
        if (offhand) {
            mc.player.swingHand(Hand.OFF_HAND);
        } else {
            mc.player.swingHand(Hand.MAIN_HAND);
        }
    }

    public static boolean isPlayerMoving(PlayerEntity p) {
        return p.forwardSpeed != 0 || p.sidewaysSpeed != 0;
    }

    public static void setTitle(String titleText) {
        mc.getWindow().setTitle(titleText);
    }

    public static boolean isInHole(PlayerEntity p) {
        BlockPos pos = p.getBlockPos();
        for (Vec3d sb : AutomationUtils.surroundPositions) if (BlockHelper.getBlock(BlockPos.ofFloored(pos.getX() + sb.x, pos.getY() + sb.y, pos.getZ() + sb.z)) == Blocks.AIR) return false;
        //TODO compare blocks to trap blocks in AutomationUtils or something
        //return !mc.world.getBlockState(pos.add(1, 0, 0)).isAir()
        //        && !mc.world.getBlockState(pos.add(-1, 0, 0)).isAir()
        //        && !mc.world.getBlockState(pos.add(0, 0, 1)).isAir()
        //        && !mc.world.getBlockState(pos.add(0, 0, -1)).isAir()
        //        && !mc.world.getBlockState(pos.add(0, -1, 0)).isAir();
        return true;
    }

    public static int randomNum(int min, int max) {
        return min + (int) (Math.random() * ((max - min) + 1));
    }
}
