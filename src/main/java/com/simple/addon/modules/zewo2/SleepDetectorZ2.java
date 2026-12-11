package com.simple.addon.modules.zewo2;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.text.Text;

public class SleepDetectorZ2 extends Module {
    public SleepDetectorZ2() {
        super(Simple.cat, "SleepDetectorZ2", "Detect if someone hops in a bed from anywhere in the server :OOO");
    }

    @EventHandler
    private void onsleep(PacketEvent.Receive event){
        if (event.packet instanceof GameMessageS2CPacket packet){
            if (packet.content().contains(Text.of("sleep.players_sleeping"))){
                info("Someone is sleeping");
            }
        }
    }
}
