package com.simple.addon.modules.heedi;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class SprintPlusH extends Module {
    public SprintPlusH() {
        super(Simple.cat, "Sprint+H", "Alows you to sprint in any direction automatically");
    }

    @EventHandler
    public void onTick(TickEvent.Post event) {
        if (mc.options.forwardKey.isPressed()) mc.player.setSprinting(true);
        if (mc.options.backKey.isPressed()) mc.player.setSprinting(true);
        if (mc.options.leftKey.isPressed()) mc.player.setSprinting(true);
        if (mc.options.rightKey.isPressed()) mc.player.setSprinting(true);
    }
}
