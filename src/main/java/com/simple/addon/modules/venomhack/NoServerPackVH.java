package com.simple.addon.modules.venomhack;

import com.simple.addon.Simple;
import com.simple.addon.events.venomhack.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.s2c.play.ResourcePackSendS2CPacket;

public class NoServerPackVH extends Module {
   public NoServerPackVH() {
      super(Simple.cat, "NoServerPackVH", "Blocks server resource packs.");
   }

   @EventHandler
   private void onReceive(PacketEvent.Receive event) {
      if (event.getPacket() instanceof ResourcePackSendS2CPacket) {
         event.cancel();
      }
   }
}
