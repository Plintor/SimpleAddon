package com.simple.addon.modules.ion;

import com.simple.addon.Simple;
import com.simple.addon.utils.ion.ArmorUtil;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.ItemStack;

public class ArmorAlertI extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();
    private final Setting<Double> threshold = sgGeneral.add(new DoubleSetting.Builder().name("durability").description("How low an armor piece needs to be to alert you.").defaultValue(2).min(1).sliderMin(1).sliderMax(100).max(100).build());


    public ArmorAlertI() {
        super(Simple.cat, "armor-alertI", "Alerts you when your armor pieces are low.");
    }

    private boolean alertedHelm;
    private boolean alertedChest;
    private boolean alertedLegs;
    private boolean alertedBoots;

    @Override
    public void onActivate() {
        alertedHelm = false;
        alertedChest = false;
        alertedLegs = false;
        alertedBoots = false;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        Iterable<ItemStack> armorPieces = mc.player.getArmorItems();
        for (ItemStack armorPiece : armorPieces) {

            if (ArmorUtil.checkThreshold(armorPiece, threshold.get())) {
                if (ArmorUtil.isHelm(armorPiece) && !alertedHelm) {
                    error("helmet", armorPiece.getItem());
                    alertedHelm = true;
                }
                if (ArmorUtil.isChest(armorPiece) && !alertedChest) {
                    error("chestplate", armorPiece.getItem());
                    alertedChest = true;
                }
                if (ArmorUtil.isLegs(armorPiece) && !alertedLegs) {
                    error("leggings", armorPiece.getItem());
                    alertedLegs = true;
                }
                if (ArmorUtil.isBoots(armorPiece) && !alertedBoots) {
                    error("boots", armorPiece.getItem());
                    alertedBoots = true;
                }
            }
            if (!ArmorUtil.checkThreshold(armorPiece, threshold.get())) {
                if (ArmorUtil.isHelm(armorPiece) && alertedHelm) alertedHelm = false;
                if (ArmorUtil.isChest(armorPiece) && alertedChest) alertedChest = false;
                if (ArmorUtil.isLegs(armorPiece) && alertedLegs) alertedLegs = false;
                if (ArmorUtil.isBoots(armorPiece) && alertedBoots) alertedBoots = false;
            }
        }
    }
}
