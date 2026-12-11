package com.simple.addon.modules.linuxlint;

import com.simple.addon.utils.linuxlint.InvUtils;
import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Material;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class AutoTNTL extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Double> maxDistance = sgGeneral.add(new DoubleSetting.Builder()
            .name("distance")
            .description("Maximum distance.")
            .defaultValue(5)
            .build()
    );

    public AutoTNTL() {
        super(Simple.cat, "auto-tntL", "Activates tnt using flint and steel/fire charge.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {

            HitResult hitResult = mc.player.raycast(maxDistance.get(), 1f / 20f, false);

            if (hitResult.getType() == HitResult.Type.ENTITY && mc.player.interact(((EntityHitResult) hitResult).getEntity(), Hand.MAIN_HAND) != ActionResult.PASS) return;

            if (hitResult.getType() == HitResult.Type.BLOCK) {
                BlockPos pos = ((BlockHitResult) hitResult).getBlockPos();

                if(mc.world.getBlockState(pos).getMaterial()==Material.TNT){

            	    int fire = InvUtils.findItemInHotbar(Items.FLINT_AND_STEEL);
            	    if (fire == -1) {
            	    	InvUtils.findItemInHotbar(Items.FIRE_CHARGE);
            	    }

                	if(fire!=-1){

                        int preSlot = mc.player.getInventory().selectedSlot;
                        mc.player.getInventory().selectedSlot = fire;
                        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND,
                        		new BlockHitResult(mc.player.getPos(), Direction.UP, pos, true));
                        mc.player.getInventory().selectedSlot = preSlot;
                }
            }
        }
    }
}
