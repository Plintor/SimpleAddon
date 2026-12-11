/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.simple.addon.modules.zewo2;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;

public class NoChatFormattingZ2 extends Module {
    public NoChatFormattingZ2() {
        super(Simple.cat, "NoChatFormattingZ2", "Stops Chat Colour Codes");
    }

    @EventHandler
    private void onRevieve(ReceiveMessageEvent event){
        event.setMessage(Text.literal(event.getMessage().getString()));
    }
}
