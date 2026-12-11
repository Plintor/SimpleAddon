package com.simple.addon.hud;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class SimpleHud extends HudElement {
    public static final HudElementInfo<SimpleHud> INFO = new HudElementInfo<>(Simple.HUD_GROUP, "NeAddon", "Test NeAnti addon.", SimpleHud::new);

    public SimpleHud() {
        super(INFO);
    }

    @Override
    public void render(HudRenderer renderer) {
        setSize(renderer.textWidth("Simple", true), renderer.textHeight(true));

        renderer.text("Simple", x, y, Color.WHITE, true);
    }
}
