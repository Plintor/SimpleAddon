package com.simple.addon.modules.linuxlint;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.mixininterface.IVec3d;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.Vec3d;

public class FishL extends Module {

    // Descriptions for the ClickGUI
    public FishL() {
        super(Simple.cat, "FishL", "Disables underwater gravity.");
    }

    @EventHandler
    //On every single tick, check these things:
    private void onTick(TickEvent.Post event) {

        // If the sneak key is pressed, keep gravity because you want to go down.
        if (mc.options.sneakKey.isPressed()) {
            return;
        }

        //If in water, set upwards velocity equal to downwards velocity, in order to stay stable.
        if (mc.player.isTouchingWater()) {
            Vec3d velocity = mc.player.getVelocity();
            ((IVec3d) velocity).set(velocity.x, 0.005, velocity.z);
        }
    }
}
