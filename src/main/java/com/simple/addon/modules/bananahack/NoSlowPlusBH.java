package com.simple.addon.modules.bananahack;

import com.google.common.eventbus.Subscribe;
import com.simple.addon.Simple;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.item.BowItem;
import net.minecraft.item.Item;
import net.minecraft.item.PotionItem;

public class NoSlowPlusBH
    extends Module {

    public NoSlowPlusBH() {
        super(Simple.cat, "NoSlow+BH", "only works with strafe and not sideways");
    }

    public static NoSlowPlusBH instance = new NoSlowPlusBH();

    public boolean isSneaking() {
        return sneaking;
    }

    boolean sneaking;

    public void onUpdate() {
        if(mc.world != null) {
            Item item = mc.player.getActiveItem().getItem();
            if (sneaking && ((!mc.player.isUsingItem() && item.isFood() || item instanceof PotionItem || item instanceof BowItem))) {
                sneaking = false;
            }
        }
    }

    @Subscribe
    public void onUseItem() {
        if (!sneaking) {
            sneaking = true;
        }
    }

}
