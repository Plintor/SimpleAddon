package com.simple.addon.modules.forclient;

import com.google.common.collect.Lists;
import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Random;

public class MassSpamF extends Module {

    public MassSpamF(){
        super(Simple.cat,"mass-spamF","Spams to every player on server");
    }

    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Delay in ms between message sending")
        .defaultValue(0)
        .range(1,200)
        .sliderRange(1,200)
        .build()
    );

    private final Setting<String> message = sgGeneral.add(new StringSetting.Builder()
        .name("message")
        .description("The message to send.")
        .defaultValue("Simple Client on top !")
        .build()
    );

    @EventHandler
    private void onTick(TickEvent.Pre event){
        if (mc.player.age % delay.get() == 0) {
            if (message.get().isEmpty()) return;
            ArrayList<PlayerListEntry> playerList = Lists.newArrayList(mc.player.networkHandler.getPlayerList());
                if (playerList.size() >= 1) {
                    for (int i = 0; i < playerList.size(); i++) {
                        PlayerListEntry entry = playerList.get(i);
                        if (entry.getProfile().getName().equalsIgnoreCase(mc.player.getGameProfile().getName()))
                            playerList.remove(entry);
                    }
                    if (playerList.isEmpty())
                        return;
                    int size = playerList.size();
                    PlayerListEntry playerListEntry = playerList.get(new Random().nextInt(size));
                    //mc.player.networkHandler.sendChatMessage("/tell " + playerListEntry.getProfile().getName() + " " + message);
                    mc.player.sendMessage(Text.of("/tell " + playerListEntry.getProfile().getName() + " " + message));
                }
            }
        }
    }

