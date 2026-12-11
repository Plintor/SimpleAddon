package com.simple.addon.modules.bananahack;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;


public class SprintPlusBH extends Module {
    public SprintPlusBH() {
        super(Simple.cat, "Sprint+BH", "Better sprint");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if ((mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed() || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed()) && !mc.player.isSneaking() && !mc.player.horizontalCollision && !((float)mc.player.getHungerManager().getFoodLevel() <= 6.0f)) {
            mc.player.setSprinting(true);
        }
    }
}
