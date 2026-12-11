package com.simple.addon.modules.zewo2;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.entity.EntityAddedEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.GoatHornItem;
import net.minecraft.util.Hand;

public class AutoHornZ2 extends Module {
    public AutoHornZ2() {
        super(Simple.cat, "AutoHornZ2", "Automatically use horn if someone enters render distance");
    }

    @EventHandler
    private void onenter(EntityAddedEvent event){
        if (event.entity instanceof PlayerEntity){
            FindItemResult hashorn = InvUtils.findInHotbar(itemStack -> itemStack.getItem() instanceof GoatHornItem);
            if (!hashorn.found()) return;
            int prevslot = mc.player.getInventory().selectedSlot;
            mc.player.getInventory().selectedSlot = hashorn.slot();
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            mc.player.getInventory().selectedSlot = prevslot;
        }
    }
}
