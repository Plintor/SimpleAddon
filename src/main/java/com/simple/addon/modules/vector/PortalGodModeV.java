package com.simple.addon.modules.vector;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;

public class PortalGodModeV extends Module {
    public PortalGodModeV() {
        super(Simple.cat, "portal-god-modeV", "Exploits some bugs to make you invincible after you left a portal.");
    }

    private TeleportConfirmC2SPacket packet = null;

    @Override
    public void onActivate() {
        packet = null;
    }

    @Override
    public void onDeactivate() {
        if (packet == null) return;
        mc.getNetworkHandler().sendPacket(packet);
    }

    @EventHandler
    private void onPacketSend(PacketEvent.Send event) {
        if (event.packet instanceof TeleportConfirmC2SPacket) {
            event.setCancelled(true);
        }
    }
}
