package com.simple.addon.hud;

import com.simple.addon.Simple;
import com.simple.addon.modules.tpaura.TPAura;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class HudTPAura extends HudElement {

    public static final HudElementInfo<HudTPAura> INFO = new HudElementInfo<>(Simple.HUD_GROUP,
        "TPAura",
        "Displays current TPAura targets.",
        HudTPAura::new
    );

    public HudTPAura() {
        super(INFO);
    }

    @Override
    public void render(HudRenderer renderer) {
        setSize(renderer.textWidth("TPAura", true), renderer.textHeight(true));

        renderer.text("TPAura target: " + (TPAura.currentTarget != null ? TPAura.currentTarget.getEntityName() : "none"),
            x,
            y,
            Color.WHITE,
            true
        );
    }
}
