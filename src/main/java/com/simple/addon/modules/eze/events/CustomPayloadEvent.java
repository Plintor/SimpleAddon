package com.simple.addon.modules.eze.events;

import meteordevelopment.meteorclient.events.Cancellable;
import net.minecraft.network.packet.s2c.play.CustomPayloadS2CPacket;

public class CustomPayloadEvent extends Cancellable {
    public CustomPayloadS2CPacket packet;

    private static final CustomPayloadEvent INSTANCE = new CustomPayloadEvent();

    public static CustomPayloadEvent get(CustomPayloadS2CPacket packet) {
        INSTANCE.setCancelled(false);
        INSTANCE.packet = packet;
        return INSTANCE;
    }
}
