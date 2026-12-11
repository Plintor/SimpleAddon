package com.simple.addon.modules.linuxlint;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.game.SendMessageEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import java.util.Random;

public class AntiSpamL extends Module {
    public AntiSpamL(){
        super(Simple.cat,"AntiSpamL", "AntiSpam");
    }
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<String> format = sgGeneral.add(new StringSetting.Builder()
            .name("format")
            .description("%msg% = chat message.\n%random% = random value.")
            .defaultValue("%msg% >%random%<")
            .build()
    );

    @EventHandler(priority = -10000)
    private void onSendMessage(SendMessageEvent e) {

        if(e.message.startsWith(".")) return;

        Random r = new Random();
        String eng = "abcdefghijklmnopqrstuvwxyz";
        String sum = eng + eng.toUpperCase() + "0123456789";

        int min = 6;
        int max = 15;
        int num = r.nextInt(max + 1 - min) + min;

        String random="";
        for (int x = 0; x < num; x++){
            char c = sum.charAt(r.nextInt(sum.length()));
            random=random+c;
        }

        String result = format.get().replace("%random%", random).replace("%msg%", e.message);

        e.message = result;
    }
}
