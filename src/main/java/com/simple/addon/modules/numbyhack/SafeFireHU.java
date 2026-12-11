package com.simple.addon.modules.numbyhack;

import net.minecraft.block.Blocks;


import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.CollisionShapeEvent;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.util.shape.VoxelShapes;

/**
 * from Tanuki made by walaryne
 */
public class SafeFireHU extends Module {
    public SafeFireHU() {
        super(Simple.cat, "SafeFireHU", "Prevents you from walking into fire.");
    }

    @EventHandler
    public void onCollisionShape(CollisionShapeEvent e) {
        if (e.state.isOf(Blocks.FIRE)) {
            e.shape = VoxelShapes.fullCube();
        }
    }
}

