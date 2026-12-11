package com.simple.addon.modules.zeon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        if (!(event.packet instanceof PlayerListS2CPacket)) return;
        PlayerListS2CPacket packet = (PlayerListS2CPacket) event.packet;
        if (packet.getAction() != PlayerListS2CPacket.Action.ADD_PLAYER && packet.getAction() != PlayerListS2CPacket.Action.REMOVE_PLAYER)
            return;
        entries = packet.getEntries();
        if (packet.getAction() == PlayerListS2CPacket.Action.ADD_PLAYER && canSendHello == true) {
            for (PlayerListS2CPacket.Entry entry : entries) {
                if (enableHello.get() && entry != null && entry.getProfile() != null) {
                    String name = entry.getProfile().getName();
                    if (name == null) return;
                    boolean existed = true;
                    for (PlayerListS2CPacket.Entry prevEntry : prev) {
                        if (prevEntry != null && prevEntry.getDisplayName() != null && entry.getDisplayName().getString().equals(prevEntry.getDisplayName().getString()))
                            existed = false;
                    }
                    if (!canSendHello) return;
                    if (ignoreFriends.get() && Friends.get().get(name) != null) return;
                    if (existed) {
                        if (personalMessage.get()) {
                            mc.player.sendChatMessage("/w " + name + " "+hello.get().get(Utils.random(0, hello.get().size())).replace("{player}", name), Text.of("/w " + name + " "+hello.get().get(Utils.random(0, hello.get().size())).replace("{player}", name)));
                        } else
                            mc.player.sendChatMessage(hello.get().get(Utils.random(0, hello.get().size())).replace("{player}", name), Text.of(hello.get().get(Utils.random(0, hello.get().size())).replace("{player}", name)));
                    }
                    canSendHello = false;
                }
            }
        }

        if (packet.getAction() == PlayerListS2CPacket.Action.REMOVE_PLAYER && canSendBye == true) {
            for (PlayerListS2CPacket.Entry entry : entries) {
                if (enableBye.get() && entry != null && entry.getProfile() != null) {
                    String name = entry.getProfile().getName();
                    if (name == null) return;
                    boolean existed = true;
                    for (PlayerListS2CPacket.Entry prevEntry : prev) {
                        if (prevEntry != null && prevEntry.getDisplayName() != null && entry.getDisplayName().getString().equals(prevEntry.getDisplayName().getString()))
                            existed = false;
                    }
                    if (!canSendBye) return;
                    if (ignoreFriends.get() && Friends.get().get(name) != null) return;
                    if (existed) {
                        mc.player.sendChatMessage(bye.get().get(Utils.random(0, bye.get().size())).replace("{player}", name), Text.of(bye.get().get(Utils.random(0, bye.get().size())).replace("{player}", name)));
                    }
                    canSendBye = false;
                }
            }
        }
        prev = packet.getEntries();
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
