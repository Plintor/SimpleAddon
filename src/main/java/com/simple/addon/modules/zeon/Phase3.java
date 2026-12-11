package com.simple.addon.modules.zeon;


import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.Vec3d;

public class Phase3 extends Module {

	public enum Mode {
        Normal,
        Client,
        SetBack,
        Teleport,
        SetBackPos
    }

    private double prevX = Double.NaN;
    private double prevZ = Double.NaN;

    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Mode> mode = sgGeneral.add(new EnumSetting.Builder<Mode>()
        .name("mode")
        .description("The phase mode used.")
        .defaultValue(Mode.Client)
        .onChanged(mode -> setPos())
        .build()
    );

    private final Setting<Double> distance = sgGeneral.add(new DoubleSetting.Builder()
            .name("speed")
            .description("The X and Z distance per clip.")
            .defaultValue(0.1)
            .min(0)
            .sliderRange(0, 10.0)
            .build()
        );

    public Phase3() {
        super(Simple.cat, "Phase3", "Enable walk through the blocks.");
    }

    @Override
    public void onActivate() {
        if (mc.player == null) return;
        setPos();
    }

    @Override
    public void onDeactivate() {
        prevX = Double.NaN;
        prevZ = Double.NaN;
    }
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (mc.player == null) return;
        if (Double.isNaN(prevX) || Double.isNaN(prevZ)) setPos();
        Vec3d yawForward = Vec3d.fromPolar(0.0f, mc.player.getYaw());
        Vec3d yawBack = Vec3d.fromPolar(0.0f, mc.player.getYaw() - 180f);
        Vec3d yawLeft = Vec3d.fromPolar(0.0f, mc.player.getYaw() - 90f);
        Vec3d yawRight = Vec3d.fromPolar(0.0f, mc.player.getYaw() - 270f);

        if (mode.get() == Mode.Normal) {

            if (mc.options.forwardKey.isPressed()) {
                mc.player.setPos(
                    mc.player.getX() + yawForward.x * distance.get(),
                    mc.player.getY(),
                    mc.player.getZ() + yawForward.z * distance.get()
                );
            }

            if (mc.options.backKey.isPressed()) {
                mc.player.setPos(
                    mc.player.getX() + yawBack.x * distance.get(),
                    mc.player.getY(),
                    mc.player.getZ() + yawBack.z * distance.get()
                );
            }

            if (mc.options.leftKey.isPressed()) {
                mc.player.setPos(
                    mc.player.getX() + yawLeft.x * distance.get(),
                    mc.player.getY(),
                    mc.player.getZ() + yawLeft.z * distance.get()
                );
            }

            if (mc.options.rightKey.isPressed()) {
                mc.player.setPos(
                    mc.player.getX() + yawRight.x * distance.get(),
                    mc.player.getY(),
                    mc.player.getZ() + yawRight.z * distance.get()
                );
            }
        } else if (mode.get() == Mode.Client) {
            if (mc.options.forwardKey.isPressed()) {
                prevX += yawForward.x * distance.get();
                prevZ += yawForward.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }

            if (mc.options.backKey.isPressed()) {
                prevX += yawBack.x * distance.get();
                prevZ += yawBack.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }

            if (mc.options.leftKey.isPressed()) {
                prevX += yawLeft.x * distance.get();
                prevZ += yawLeft.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }

            if (mc.options.rightKey.isPressed()) {
                prevX += yawRight.x * distance.get();
                prevZ += yawRight.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }
        } else if (mode.get() == Mode.Teleport) {
            if (mc.options.forwardKey.isPressed()) {
                prevX += yawForward.x * distance.get();
                prevZ += yawForward.z * distance.get();
                mc.player.updatePosition(prevX, mc.player.getY(), prevZ);
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY(), prevZ, mc.player.isOnGround()));
            }

            if (mc.options.backKey.isPressed()) {
                prevX += yawBack.x * distance.get();
                prevZ += yawBack.z * distance.get();
                mc.player.updatePosition(prevX, mc.player.getY(), prevZ);
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY(), prevZ, mc.player.isOnGround()));

            }

            if (mc.options.leftKey.isPressed()) {
                prevX += yawLeft.x * distance.get();
                prevZ += yawLeft.z * distance.get();
                mc.player.updatePosition(prevX, mc.player.getY(), prevZ);
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY(), prevZ, mc.player.isOnGround()));

            }

            if (mc.options.rightKey.isPressed()) {
                prevX += yawRight.x * distance.get();
                prevZ += yawRight.z * distance.get();
                mc.player.updatePosition(prevX, mc.player.getY(), prevZ);
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY(), prevZ, mc.player.isOnGround()));

            }
        } else if (mode.get() == Mode.SetBack) {
            if (mc.options.forwardKey.isPressed()) {
                prevX += yawForward.x * distance.get();
                prevZ += yawForward.z * distance.get();
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY() + distance.get() / 1000.0, prevZ, mc.player.isOnGround()));
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, 0.0, prevZ, mc.player.isOnGround()));
            }

            if (mc.options.backKey.isPressed()) {
                prevX += yawBack.x * distance.get();
                prevZ += yawBack.z * distance.get();
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY() + distance.get() / 1000.0, prevZ, mc.player.isOnGround()));
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, 0.0, prevZ, mc.player.isOnGround()));
            }

            if (mc.options.leftKey.isPressed()) {
                prevX += yawLeft.x * distance.get();
                prevZ += yawLeft.z * distance.get();
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY() + distance.get() / 1000.0, prevZ, mc.player.isOnGround()));
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, 0.0, prevZ, mc.player.isOnGround()));
            }

            if (mc.options.rightKey.isPressed()) {
                prevX += yawRight.x * distance.get();
                prevZ += yawRight.z * distance.get();
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, mc.player.getY() + distance.get() / 1000.0, prevZ, mc.player.isOnGround()));
                mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.PositionAndOnGround(prevX, 0.0, prevZ, mc.player.isOnGround()));
            }
        } else if (mode.get() == Mode.SetBackPos) {
            if (mc.options.forwardKey.isPressed()) {
                prevX += yawForward.x * distance.get();
                prevZ += yawForward.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }

            if (mc.options.backKey.isPressed()) {
                prevX += yawBack.x * distance.get();
                prevZ += yawBack.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }

            if (mc.options.leftKey.isPressed()) {
                prevX += yawLeft.x * distance.get();
                prevZ += yawLeft.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }

            if (mc.options.rightKey.isPressed()) {
                prevX += yawRight.x * distance.get();
                prevZ += yawRight.z * distance.get();
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
                mc.player.setPos(prevX, mc.player.getY(), prevZ);
            }
        }
    }

    private void setPos() {
        if (mc.player == null) return;
        prevX = mc.player.getX();
        prevZ = mc.player.getZ();
    }
}
