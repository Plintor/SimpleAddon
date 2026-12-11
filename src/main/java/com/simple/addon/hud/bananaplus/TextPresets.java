package com.simple.addon.hud.bananaplus;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.elements.TextHud;

public class TextPresets {
    public static final HudElementInfo<TextHud> INFO = new HudElementInfo<>(Simple.HUD_GROUP, "stats-text", "Displays arbitrary text with Starscript.", TextPresets::create);

    static {
        addPreset("Kills", "Kills: #1{simple.kills}", 0);
        addPreset("Deaths", "Deaths: #1{simple.deaths}", 0);
        addPreset("KDR", "KDR: #1{simple.kdr}", 0);
        addPreset("Highscore", "Highscore: #1{simple.highscore}", 0);
        addPreset("Killstreak", "Killstreak: #1{simple.killstreak}", 0);
        addPreset("Crystals/s", "Crystals/s: #1{simple.crystalsps}", 0);
    }

    private static TextHud create() {
        return new TextHud(INFO);
    }

    private static HudElementInfo<TextHud>.Preset addPreset(String title, String text, int updateDelay) {
        return INFO.addPreset(title, textHud -> {
            if (text != null) textHud.text.set(text);
            if (updateDelay != -1) textHud.updateDelay.set(updateDelay);
        });
    }
}
