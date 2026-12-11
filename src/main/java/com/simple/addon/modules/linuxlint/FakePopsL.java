package com.simple.addon.modules.linuxlint;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;

import java.util.concurrent.ThreadLocalRandom;

public class FakePopsL extends Module {
    private final SettingGroup sgGeneral;
    private final Setting<String> target;
    private final Setting<Integer> min;
    private final Setting<Integer> max;
    private final Setting<Integer> maxPops;
    private final Setting<String> popMessage;
    private int timer;
    private int i;

    public FakePopsL() {
        super(Simple.cat, "FakePopsL", "FakePops");
        this.sgGeneral = this.settings.getDefaultGroup();
        this.target = this.sgGeneral.add((Setting<String>)new StringSetting.Builder().name("target").description("The player's name to fake the totem pops of").defaultValue("Griffer310").build());
        this.min = this.sgGeneral.add((Setting<Integer>)new IntSetting.Builder().name("min-delay").description("The minimum delay between pop messages in ticks.").defaultValue(40).min(0).sliderMax(200).build());
        this.max = this.sgGeneral.add((Setting<Integer>)new IntSetting.Builder().name("max-delay").description("The maximumdelay between pop messages in ticks.").defaultValue(80).min(0).sliderMax(200).build());
        this.maxPops = this.sgGeneral.add((Setting<Integer>)new IntSetting.Builder().name("Max-amount-of-pops").description("Specify after how many pops it will stop.").defaultValue(12).min(1).sliderMax(37).build());
        this.popMessage = this.sgGeneral.add((Setting<String>)new StringSetting.Builder().name("pop-message").description("Chat alert to send when a player pops.").defaultValue("Bown down {player}! You popped {pops} {totems}!").build());
        this.i = 1;
    }

    @Override
    public void onActivate() {
        this.timer = ThreadLocalRandom.current().nextInt(this.min.get(), this.max.get() + 1);
    }

    @EventHandler
    private void onTick(final TickEvent.Post event) {
        if (this.timer <= 0) {
            String tots = " totems";
            if (this.i == 1) {
                tots = " totem";
            }
            assert this.mc.player != null;
            final String msg = this.popMessage.get().replace("{player}", this.target.get()).replace("{pops}", Integer.toString(this.i)).replace("{totems}", (this.i == 1) ? "totem" : "totems");
            this.mc.player.sendMessage(Text.of(msg));
            ++this.i;
            this.timer = ThreadLocalRandom.current().nextInt(this.min.get(), this.max.get() + 1);
        }
        else {
            --this.timer;
        }
        if (this.i == this.maxPops.get() + 1) {
            this.toggle();
        }
    }
}
