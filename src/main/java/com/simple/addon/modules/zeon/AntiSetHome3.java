package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BedBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.math.BlockPos;

public class AntiSetHome3 extends Module {
   public AntiSetHome3() {
      super(Simple.cat, "anti-respawn-lose3", "Prevent the player from losing the respawn point.");
   }

   @EventHandler
   private void onSendPacket(PacketEvent.Send event) {
      if (mc.world != null) {
         if (event.packet instanceof PlayerInteractBlockC2SPacket) {
            BlockPos blockPos = ((PlayerInteractBlockC2SPacket)event.packet).getBlockHitResult().getBlockPos();
            boolean IsOverWorld = mc.world.getDimension().bedWorks();
            boolean IsNetherWorld = mc.world.getDimension().respawnAnchorWorks();
            boolean BlockIsBed = mc.world.getBlockState(blockPos).getBlock() instanceof BedBlock;
            boolean BlockIsAnchor = mc.world.getBlockState(blockPos).getBlock() instanceof RespawnAnchorBlock;
            if (BlockIsBed && IsOverWorld || BlockIsAnchor && IsNetherWorld) {
               event.cancel();
            }
         }
      }
   }
}
