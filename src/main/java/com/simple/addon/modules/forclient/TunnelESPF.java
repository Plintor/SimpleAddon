package com.simple.addon.modules.forclient;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public class TunnelESPF extends Module {

    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final SettingGroup sgRender = settings.createGroup("Render");

    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Update delay")
        .defaultValue(20)
        .range(1,20)
        .sliderRange(1,20)
        .build()
    );

    private final Setting<Integer> range = sgGeneral.add(new IntSetting.Builder()
        .name("range")
        .description("Render range")
        .defaultValue(30)
        .min(0)
        .sliderMax(150)
        .build()
    );

    private final Setting<ShapeMode> shapeMode = sgRender.add(new EnumSetting.Builder<ShapeMode>()
        .name("shape-mode")
        .description("How the shapes are rendered.")
        .defaultValue(ShapeMode.Both)
        .build()
    );

    public final Setting<SettingColor> sideColor = sgRender.add(new ColorSetting.Builder()
        .name("side-color")
        .description("Side color of ESP")
        .defaultValue(new SettingColor(255, 255, 0, 20))
        .build()
    );

    public final Setting<SettingColor> lineColor = sgRender.add(new ColorSetting.Builder()
        .name("line-color")
        .description("Line color of ESP")
        .defaultValue(new SettingColor(255, 255, 0, 255))
        .build()
    );

    private final List<BlockPos> poses = new ArrayList();
    public Vec3d prevPos;

    public TunnelESPF() {
        super(Simple.cat, "Tunnel ESPF", "Finds tunnels that can be used to find bases.");
    }

    @EventHandler
    public void onTick(TickEvent.Pre e) {
        if(delay.get() != 0) {
            if (mc.player.age % delay.get() == 0) {
                update(range.get());
            }
        }
    }

    public void update(int range) {
        poses.clear();
        BlockPos player = mc.player.getBlockPos();
        prevPos = mc.player.getPos();

        for (int y = -Math.min(range, player.getY()); y < Math.min(range, 255 - player.getY()); y++) {
            for (int x = -range; x < range; x++) {
                for (int z = -range; z < range; z++) {
                    BlockPos pos = player.add(x, y, z);
                    if (mc.world.getBlockState(pos).isAir()
                        && mc.world.getBlockState(pos.up(1)).isAir()
                        && !mc.world.getBlockState(pos.down(1)).isAir()
                        && !mc.world.getBlockState(pos.up(2)).isAir()
                        && !mc.world.getBlockState(pos.north(1)).isAir()
                        && !mc.world.getBlockState(pos.south(1)).isAir()
                        && !mc.world.getBlockState(pos.up(1).north(1)).isAir()
                        && !mc.world.getBlockState(pos.up(1).south(1)).isAir()
                        && mc.world.getBlockState(pos.west(1)).isAir()
                        && mc.world.getBlockState(pos.west(1).up(1)).isAir()
                        && !mc.world.getBlockState(pos.west(1).down(1)).isAir()
                        && !mc.world.getBlockState(pos.west(1).up(2)).isAir()
                        && !mc.world.getBlockState(pos.west(1).north(1)).isAir()
                        && !mc.world.getBlockState(pos.west(1).south(1)).isAir()
                        && !mc.world.getBlockState(pos.west(1).up(1).north(1)).isAir()
                        && !mc.world.getBlockState(pos.west(1).up(1).south(1)).isAir()
                        || mc.world.getBlockState(pos).isAir()
                        && mc.world.getBlockState(pos.up(1)).isAir()
                        && !mc.world.getBlockState(pos.down(1)).isAir()
                        && !mc.world.getBlockState(pos.up(2)).isAir()
                        && !mc.world.getBlockState(pos.west(1)).isAir()
                        && !mc.world.getBlockState(pos.east(1)).isAir()
                        && !mc.world.getBlockState(pos.up(1).west(1)).isAir()
                        && !mc.world.getBlockState(pos.up(1).east(1)).isAir()
                        && mc.world.getBlockState(pos.north(1)).isAir()
                        && mc.world.getBlockState(pos.north(1).up(1)).isAir()
                        && !mc.world.getBlockState(pos.north(1).down(1)).isAir()
                        && !mc.world.getBlockState(pos.north(1).up(2)).isAir()
                        && !mc.world.getBlockState(pos.north(1).west(1)).isAir()
                        && !mc.world.getBlockState(pos.north(1).east(1)).isAir()
                        && !mc.world.getBlockState(pos.north(1).up(1).west(1)).isAir()
                        && !mc.world.getBlockState(pos.north(1).up(1).east(1)).isAir()) {
                        poses.add(pos);
                    }
                }
            }
        }
    }

    @EventHandler
    public void onRender(Render3DEvent event) {
        for (BlockPos p : poses) {
            event.renderer.box(p, sideColor.get(), lineColor.get(), shapeMode.get(), 0);
            event.renderer.box(p.up(), sideColor.get(), lineColor.get(), shapeMode.get(), 0);
        }
    }
}
