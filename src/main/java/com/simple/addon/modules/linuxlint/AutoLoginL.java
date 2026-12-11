package com.simple.addon.modules.linuxlint;

//Updated by squidoodly 24/07/2020

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.text.Text;

public class AutoLoginL extends Module {

    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<String> message = sgGeneral.add(new StringSetting.Builder()
            .name("password")
            .description("password")
            .defaultValue("12345678")
            .build()
    );

    public AutoLoginL() {
        super(Simple.cat, "auto-loginL", "login u");
    }

    public void onActivate() {
        assert this.mc.player != null;
        mc.player.sendMessage(Text.of("/login " + this.message));
        mc.player.sendMessage(Text.of("/l " + this.message));
        mc.player.sendMessage(Text.of("/register " + this.message + " " + this.message));
        mc.player.sendMessage(Text.of("/register " + this.message));
        toggle();
        }
    }

