/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.simple.addon.modules.zewo2;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.world.GameMode;

public class GMnotifierZ2 extends Module {

    public GMnotifierZ2() {
        super(Simple.cat, "GM-notifierZ2", "Tells you if someone switches GM");
    }

    @EventHandler
    public void onPacket(PacketEvent.Receive event) {
        if (event.packet instanceof PlayerListS2CPacket packet) {
            for (PlayerListS2CPacket.Entry gamemode : packet.getEntries()) {
                if (!packet.getAction().equals(PlayerListS2CPacket.Action.UPDATE_GAME_MODE)) continue;
                PlayerListEntry entry1 = mc.getNetworkHandler().getPlayerListEntry(gamemode.getProfile().getId());
                if (entry1 == null) continue;
                GameMode gameMode = gamemode.getGameMode();
                if (entry1.getGameMode() != gameMode) {
                    info("Player %s changed gamemode to %s", entry1.getProfile().getName(), gamemode.getGameMode());
                }
            }
        }
    }
}
