package com.simple.addon.modules.numbyhack;


import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.CollisionShapeEvent;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.block.Material;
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
        if (e.state.getMaterial() == Material.FIRE) {
            e.shape = VoxelShapes.fullCube();
        }
    }
}

