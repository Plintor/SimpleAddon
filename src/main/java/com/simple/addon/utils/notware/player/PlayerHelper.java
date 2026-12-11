package com.simple.addon.utils.notware.player;

import com.simple.addon.modules.notware.chat.PopCounterNW;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.entity.player.PlayerEntity;

public class PlayerHelper {

    public static int getPops(PlayerEntity p) {
        PopCounterNW popCounter = Modules.get().get(PopCounterNW.class);
        if (!popCounter.isActive()) return 0;
        if (!popCounter.totemPops.containsKey(p.getUuid())) return 0;
        return popCounter.totemPops.getOrDefault(p.getUuid(), 0);
    }

}
