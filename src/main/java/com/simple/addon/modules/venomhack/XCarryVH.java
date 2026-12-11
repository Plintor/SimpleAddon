package com.simple.addon.modules.venomhack;

import com.simple.addon.Simple;
import com.simple.addon.events.venomhack.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;

public class XCarryVH extends Module {
   public XCarryVH() {
      super(Simple.cat, "XCarryVH", "Allows you to carry items in your crafting slots.");
   }

   @EventHandler
   private void onSend(PacketEvent.Send event) {
      if (event.getPacket() instanceof CloseHandledScreenC2SPacket) {
         if (mc.currentScreen instanceof InventoryScreen) {
            event.cancel();
         }
      }
   }
}
