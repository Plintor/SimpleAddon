package com.simple.addon.modules.linuxlint;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.Optional;

public class KamiElytraFlyL extends Module {
    public KamiElytraFlyL(){
        super(Simple.cat,"KamiElytraFlyL", "Kami ElytraFly");
    }
    public enum Mode {
        Boost,
        Fly
    }

    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Mode> mode = sgGeneral.add(new EnumSetting.Builder<KamiElytraFlyL.Mode>()
            .name("mode")
            .description("The mode used to make you fly.")
            .defaultValue(KamiElytraFlyL.Mode.Fly)
            .build()
    );

    @Override
    public void onDeactivate() {
        assert mc.player != null;
        if (mc.player.getAbilities().creativeMode) return;
        mc.player.getAbilities().flying = false;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        ClientPlayerEntity player = mc.player;
        assert player != null;
        if (!player.isFallFlying()) return;
        switch (mode.get()) {
            case Boost:
                Vec3d vec3d = new Vec3d(0, 0, 0);
                if (player.isSubmergedInWater()) {
                    Optional.ofNullable(mc.getNetworkHandler()).ifPresent(handler -> handler.sendPacket(new ClientCommandC2SPacket(player, ClientCommandC2SPacket.Mode.START_FALL_FLYING)));
                    return;
                }

                if (mc.options.jumpKey.isPressed()) {
                    vec3d.add(mc.player.getX(), mc.player.getY() + 0.08, mc.player.getZ());
                } else if (mc.options.sneakKey.isPressed()) {
                    vec3d.add(mc.player.getX(), mc.player.getY() - 0.04, mc.player.getZ());
                }

                if (mc.options.forwardKey.isPressed()) {
                    float yaw = (float) Math.toRadians(player.getYaw());
                    player.addVelocity(MathHelper.sin(yaw) * -0.05F, 0, MathHelper.cos(yaw) * 0.05F);
                } else if (mc.options.backKey.isPressed()) {
                    float yaw = (float) Math.toRadians(player.getYaw());
                    player.addVelocity(MathHelper.sin(yaw) * 0.05F, 0, MathHelper.cos(yaw) * -0.05F);
                }
                break;
            case Fly:
                player.getAbilities().flying = true;
        }
    };
}
