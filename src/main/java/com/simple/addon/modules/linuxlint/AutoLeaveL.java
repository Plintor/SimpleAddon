/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client/).
 * Copyright (c) 2021 Meteor Development.
 */

package com.simple.addon.modules.linuxlint;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.s2c.play.DisconnectS2CPacket;
import net.minecraft.text.Text;

public class AutoLeaveL extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    public AutoLeaveL() {
        super(Simple.cat, "AutoLeaveL", "Leaves server");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        assert mc.player != null;
        mc.player.networkHandler.onDisconnect(new DisconnectS2CPacket(Text.of("ya just left")));
            toggle();
        }

    }

