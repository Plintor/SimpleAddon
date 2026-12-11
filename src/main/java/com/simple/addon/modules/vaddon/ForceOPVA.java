package com.simple.addon.modules.vaddon;

import com.simple.addon.Simple;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.meteorclient.systems.modules.Module;

public class ForceOPVA extends Module {
    public ForceOPVA() {
        super(Simple.cat, "ForgeOP", "A module that gives you operator status on any server!");
    }

    @Override
    public void onActivate() {
        info("Gathering OP...");
        ChatUtils.sendPlayerMsg("I just gained OP status thanks to Meteor!");
        toggle();
        //mc.close();
        //mc.stop();
    }
}
