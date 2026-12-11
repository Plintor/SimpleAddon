package com.simple.addon.modules.vaddon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.systems.modules.Module;

public class NoGravityVA extends Module {
    public NoGravityVA() {
        super(Simple.cat, "NoGravity", "Replicates suffocating to death!");
    }

    @Override
    public void onActivate() {
        assert mc.player != null;
        mc.player.setNoGravity(true);

        info("You are now in no gravity.");
    }

    @Override
    public void onDeactivate() {
        assert mc.player != null;
        mc.player.setNoGravity(false);

        info("You are now on the Earth.");
    }
}
