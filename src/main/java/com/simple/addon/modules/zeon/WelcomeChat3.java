package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class WelcomeChat3 extends Module {

    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgHello = settings.createGroup("Hello Messages");
    private final SettingGroup sgBye = settings.createGroup("Bye Messages");
    boolean p = true;
    private final Setting<Boolean> ignoreFriends = sgGeneral.add(new BoolSetting.Builder()
        .name("ignore-friends")
        .defaultValue(true)
        .build()
    );


    private final Setting<Boolean> enableHello = sgHello.add(new BoolSetting.Builder()
        .name("enable")
        .defaultValue(true)
        .build()
    );

    private final Setting<Integer> helloDelay = sgHello.add(new IntSetting.Builder()
        .name("hello-message-delay")
        .description("Ticks delay between send hello message.")
        .defaultValue(0)
        .min(0)
        .build()
    );

    private final Setting<Boolean> personalMessage = sgHello.add(new BoolSetting.Builder()
        .name("personal-message")
        .defaultValue(true)
        .build()
    );

    private final Setting<Boolean> enableBye = sgBye.add(new BoolSetting.Builder()
        .name("enable")
        .defaultValue(true)
        .build()
    );

    private final Setting<Integer> byeDelay = sgBye.add(new IntSetting.Builder()
        .name("bye-message-delay")
        .description("Ticks delay between send bye message.")
        .defaultValue(0)
        .min(0)
        .build()
    );

    Setting<List<String>> hello = sgGeneral.add(new StringListSetting.Builder()
        .name("messages")
        .defaultValue(Arrays.asList(
            "Hi, {player}!",
            "Hello, {player}!",
            "Welcome, {player}!"
        ))
        .visible(() -> !p)
        .build()
    );

    Setting<List<String>> bye = sgGeneral.add(new StringListSetting.Builder()
        .name("messages")
        .defaultValue(Arrays.asList(
            "Bye, {player}!",
            "Good bye, {player}!",
            "Good luck, {player}!"
        ))
        .visible(() -> !p)
        .build()
    );


    public WelcomeChat3() {
        super(Simple.cat, "WelcomeChat3", "Send a chat message when the player just join to the server!");
    }

    private PlayerEntity target;
    private int helloTimer;
    private int byeTimer;
    private boolean canSendHello;
    private boolean canSendBye;
    private List<PlayerListS2CPacket.Entry> prev;
    private List<PlayerListS2CPacket.Entry> entries;

    @Override
    public void onActivate() {
        prev = new ArrayList<>();
        helloTimer = 0;
        byeTimer = 0;
        canSendHello = false;
        canSendBye = false;
    }


    @EventHandler
    private void onReceivePacket(PacketEvent.Receive event) {
        if (event.packet instanceof PlayerRemoveS2CPacket packet) {
            onPlayerRemove(packet);
            return;
        }

        if (!(event.packet instanceof PlayerListS2CPacket packet)) return;
        if (!packet.getActions().contains(PlayerListS2CPacket.Action.ADD_PLAYER)) return;

        entries = packet.getEntries();

        if (canSendHello && enableHello.get()) {
            for (PlayerListS2CPacket.Entry entry : entries) {
                if (entry == null || entry.profile() == null) continue;

                String name = entry.profile().getName();
                if (name == null) continue;

                boolean joined = true;
                for (PlayerListS2CPacket.Entry prevEntry : prev) {
                    if (prevEntry != null && prevEntry.displayName() != null && entry.displayName() != null
                        && entry.displayName().getString().equals(prevEntry.displayName().getString())) {
                        joined = false;
                    }
                }
                if (!joined) continue;
                if (ignoreFriends.get() && Friends.get().get(name) != null) continue;

                String message = hello.get().get(Utils.random(0, hello.get().size())).replace("{player}", name);
                mc.player.networkHandler.sendChatMessage(personalMessage.get() ? "/w " + name + " " + message : message);
                canSendHello = false;
                break;
            }
        }

        prev = packet.getEntries();
    }

    private void onPlayerRemove(PlayerRemoveS2CPacket packet) {
        if (!canSendBye || !enableBye.get()) return;

        for (UUID uuid : packet.profileIds()) {
            PlayerListEntry playerListEntry = mc.getNetworkHandler() == null ? null : mc.getNetworkHandler().getPlayerListEntry(uuid);
            if (playerListEntry == null) continue;

            String name = playerListEntry.getProfile().getName();
            if (name == null) continue;
            if (ignoreFriends.get() && Friends.get().get(name) != null) continue;

            String message = bye.get().get(Utils.random(0, bye.get().size())).replace("{player}", name);
            mc.player.networkHandler.sendChatMessage(message);
            canSendBye = false;
            break;
        }
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (enableHello.get()) {
            if (helloTimer >= helloDelay.get()) {
                helloTimer = 0;

                canSendHello = true;
            } else helloTimer++;
        }

        if (enableBye.get()) {
            if (byeTimer >= byeDelay.get()) {
                byeTimer = 0;

                canSendBye = true;
            } else byeTimer++;
        }
    }
}
