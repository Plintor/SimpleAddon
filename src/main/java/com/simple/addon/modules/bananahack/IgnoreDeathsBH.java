package com.simple.addon.modules.bananahack;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;

import java.util.List;

public class IgnoreDeathsBH extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<List<String>> names = sgGeneral.add(new StringListSetting.Builder()
        .name("player names")
        .description("The names of players who's death messages you wish to hide.")
        .defaultValue(List.of())
        .build()
    );

    public IgnoreDeathsBH() {
        super(Simple.cat, "IgnoreDeathsBH", "Removes chat messages containing a death spammers name from chat.");
    }

    @EventHandler
    private void onMessageReceive(ReceiveMessageEvent event) {
        Text message = event.getMessage();

        for (String name : names.get()) {
            if (message.getString().contains(name)) {
                event.cancel();
            }
        }

        event.setMessage(message);
    }
}
