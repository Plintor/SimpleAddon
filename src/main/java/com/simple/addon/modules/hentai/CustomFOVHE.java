package com.simple.addon.modules.hentai;

import com.simple.addon.Settinggs;
import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.render.GetFovEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.orbit.EventHandler;

public class CustomFOVHE extends Settinggs {
    public CustomFOVHE() {super(Simple.cat, "CustomFOVHE", "Allows more customisation to the FOV");}

    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> FOV = sgGeneral.add(new IntSetting.Builder()
        .name("FOV")
        .description("What the FOV should be")
        .defaultValue(120)
        .min(0)
        .sliderMax(360)
        .build()
    );

    @EventHandler
    private void onFov(GetFovEvent event) {
        event.fov = FOV.get();
    }
}
