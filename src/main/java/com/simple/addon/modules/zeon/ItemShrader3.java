package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import com.simple.addon.utils.zeon.Ezz;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.screen.slot.SlotActionType;
import java.util.ArrayList;
import java.util.List;

public class ItemShrader3 extends Module {

    public ItemShrader3() {
        super(Simple.cat, "ItemShrader3", "Automaticly removes choosing items.");
    }
    private final SettingGroup g = settings.getDefaultGroup();
    private final Setting<List<Item>> items = g.add(new ItemListSetting.Builder()
        .name("items")
        .defaultValue(new ArrayList<>(0))
        .build()
    );

    private boolean isInventory() {
        return (mc.player.currentScreenHandler != null && mc.player.currentScreenHandler.syncId == 0);
    }

    @EventHandler
    private void a(TickEvent.Pre e) {
        if (isInventory()) {
            FindItemResult item = InvUtils.find(a -> items.get().contains(a.getItem()));
            if (item.found())
                mc.interactionManager.clickSlot(0, Ezz.invIndexToSlotId(item.slot()), 300, SlotActionType.SWAP, mc.player);
        }
    }
}
