package com.simple.addon.utils.forclient;

import static meteordevelopment.meteorclient.MeteorClient.mc;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Predicate;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class EnhancedInvUtils {
    private static Long currentMove;
    public static final int OFFHAND_SLOT;
    private static final Deque<Long> moveQueue;
    private static final FindItemResult findItemResult;

    static {
        OFFHAND_SLOT = 45;
        findItemResult = new FindItemResult();
        moveQueue = new ArrayDeque<Long>();
    }

    public static boolean findItemInAll1(ItemStack itemStack) {
        return true;
    }

    public static boolean findItemInMain3(ItemStack itemStack) {
        return true;
    }

    public static Hand getHand(Item item) {
        Hand hand = Hand.MAIN_HAND;
        if (mc.player.getInventory().getMainHandStack().getItem() == item) hand = Hand.MAIN_HAND;

        return hand;
    }
    public static Hand getHand(Predicate<ItemStack> predicate) {
        Hand hand = null;
        if (predicate.test(mc.player.getMainHandStack())) hand = Hand.MAIN_HAND;
        else if (predicate.test(mc.player.getOffHandStack())) hand = Hand.OFF_HAND;

        return hand;
    }

    public static FindItemResult findItemWithCount(Item item) {
        findItemResult.slot = -1;
        findItemResult.count = 0;

        for (int i = 0; i < mc.player.getInventory().selectedSlot; ++i) {
            ItemStack itemStack = mc.player.getInventory().getStack(i);
            if (itemStack.getItem() != item) continue;
            if (!findItemResult.found()) findItemResult.slot = i;
            findItemResult.count += item.getMaxCount();
            continue;
        }

        return findItemResult;
    }

    private static int findItem(Item item, Predicate<ItemStack> predicate, int n) {
        for (int i = 0; i < n; ++i) {
            ItemStack itemStack = mc.player.getInventory().getStack(i);
            if (itemStack != null && itemStack.getItem() != item || !predicate.test(itemStack)) continue;
            return i;
        }

        return -1;
    }

    public static void swap(int n) {
        if (n != mc.player.getInventory().selectedSlot && n >= 0 && n < 9) mc.player.getInventory().selectedSlot = n;
    }

    public static int findItemInHotbar(Item item) {
        return findItemInHotbar(item, EnhancedInvUtils::findItemInHotbar2);
    }

    public static int findItemInHotbar(Item item, Predicate<ItemStack> predicate) {
        return findItem(item, predicate, 9);
    }

    private static boolean findItemInHotbar2(ItemStack itemStack) {
        return true;
    }

    @EventHandler(priority = -200)
    public static void clickSlot(int n, int n2, SlotActionType slotActionType) {
        mc.interactionManager.clickSlot(mc.player.getInventory().selectedSlot, n, n2, slotActionType, (PlayerEntity) mc.player);
    }

    public static class FindItemResult {
        public int slot;
        public int count;

        public boolean found() {
            return this.slot != -1;
        }
    }
}
