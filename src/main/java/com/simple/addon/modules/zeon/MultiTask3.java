package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import com.simple.addon.events.genesis.InteractEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class MultiTask3 extends Module {

    public MultiTask3() {
        super(Simple.cat,"MultiTask3", "Allows you to eat while mining a block.");
    }

    @EventHandler
    public void onInteractEvent(InteractEvent event) {
        event.usingItem = false;
    }
}
