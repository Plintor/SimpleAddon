package com.simple.addon.modules;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.entity.BoatMoveEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class SetBoatYaw extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final Setting<Boolean> boatNoClip = sgGeneral.add(new BoolSetting.Builder()
        .name("boat-noclip")
        .description("Make boat go thought blocks")
        .defaultValue(false)
        .build());
    @EventHandler
    private void onBoatMove(BoatMoveEvent event) {
        if (event.boat.getPrimaryPassenger() != mc.player) return;
        event.boat.setYaw(mc.player.getYaw());
        event.boat.noClip = boatNoClip.get();
        System.out.println("Boat Yaw");
    }
    public SetBoatYaw() {
        super(Simple.cat,"BoatYaw","Set boat yaw to player bot yaw");
    }
}
