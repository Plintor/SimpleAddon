package com.simple.addon.modules.linuxlint;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.mixin.MinecraftClientAccessor;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.EndCrystalItem;
import net.minecraft.item.ExperienceBottleItem;

public class FastUseL extends Module {
    public FastUseL(){
        super(Simple.cat,"FastUseL", "Extra FastUse");
    }
    public enum Item {
        All,
        Exp,
        Crystal,
        ExpAndCrystal
    }
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Item> itemChoose = sgGeneral.add(new EnumSetting.Builder<FastUseL.Item>()
            .name("Which item")
            .description(".")
            .defaultValue(FastUseL.Item.All)
            .build()
    );
    @EventHandler
    private void onTick(TickEvent.Post event) {
        switch(itemChoose.get()) {
            case All:
                setClickDelay();
                break;
            case Exp:
                assert mc.player != null;
                if(mc.player.getMainHandStack().getItem() instanceof ExperienceBottleItem)
                    setClickDelay();
                break;
            case Crystal:
                assert mc.player != null;
                if(mc.player.getMainHandStack().getItem() instanceof EndCrystalItem)
                    setClickDelay();
                break;
            case ExpAndCrystal:
                assert mc.player != null;
                if(mc.player.getMainHandStack().getItem() instanceof EndCrystalItem || mc.player.getMainHandStack().getItem() instanceof ExperienceBottleItem)
                    setClickDelay();
                break;
        }
    };

    private void setClickDelay() {
        ((MinecraftClientAccessor) mc).setItemUseCooldown(0);
    }
}
