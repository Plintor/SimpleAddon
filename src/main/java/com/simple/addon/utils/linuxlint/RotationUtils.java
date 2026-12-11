package com.simple.addon.utils.linuxlint;

import meteordevelopment.meteorclient.utils.player.Rotations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public class RotationUtils {
    public static MinecraftClient mc = MinecraftClient.getInstance();

    public static void packetRotate(float yaw, float pitch) {
        mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(yaw, pitch, mc.player.isOnGround()));
        Rotations.setCamRotation(yaw, pitch);
    }
}
