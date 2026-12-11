/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.simple.addon.modules.zewo2;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class NoClearChatZ2 extends Module {
    public NoClearChatZ2() {
        super(Simple.cat, "NoChatClearZ2", "Stops shitty skript ClearChat");
    }

    @EventHandler
    private void revieveMessage(ReceiveMessageEvent event){
        String message = event.getMessage().getString();

        if (message.isEmpty()){
            event.cancel();
        }
    }

    @Override
    public void onActivate() {

    }
}
