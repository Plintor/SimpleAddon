package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;

public class PortalGodMode3 extends Module {

    public PortalGodMode3(){
        super(Simple.cat, "PortalGodMode3", "Portal God Mode.");
    }

   Packet<?> a;

    @EventHandler
    private void POPS(PacketEvent.Send e) {

    	if(e.packet instanceof TeleportConfirmC2SPacket) e.cancel();
         a = e.packet;
    }

    @Override
    public void onDeactivate() {
    	mc.player.networkHandler.sendPacket(a);
    }
}
