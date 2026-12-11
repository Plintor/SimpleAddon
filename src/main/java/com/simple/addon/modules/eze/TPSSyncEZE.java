package com.simple.addon.modules.eze;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.systems.modules.world.Timer;
import meteordevelopment.orbit.EventHandler;
import static com.simple.addon.modules.eze.utils.misc.TimerUtils.getTPSMatch;

public class TPSSyncEZE extends Module {

    public TPSSyncEZE() {
        super(Simple.cat, "TPSSyncEZE", "Adds a general TPS Sync module.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (!isActive()) return;

        Modules.get().get(Timer.class).setOverride(getTPSMatch(true));
    }
}
