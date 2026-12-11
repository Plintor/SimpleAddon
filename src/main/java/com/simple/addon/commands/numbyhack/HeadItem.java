package com.simple.addon.commands.numbyhack;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.simple.addon.utils.numbyhack.CHMainUtils;
import meteordevelopment.meteorclient.systems.commands.Command;
import net.minecraft.screen.slot.SlotActionType;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public class HeadItem extends Command {
    public HeadItem() {
        super("head-item", "Allows you to put any item in your head slot.", "head");
    }

    public void build(LiteralArgumentBuilder builder) {
        builder.executes((context) -> {
            CHMainUtils.clickSlotPacket(mc.player.getInventory().selectedSlot + 36, 39, SlotActionType.SWAP);
            return 1;
        });
    }
}
