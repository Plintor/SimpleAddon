package com.simple.addon;

import meteordevelopment.meteorclient.mixininterface.IChatHud;
import meteordevelopment.meteorclient.systems.config.Config;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.Objects;

public class Settinggs extends Module {

    public Settinggs(Category category, String name, String description) {
        super(category, name, description);
    }
    String prefix = Formatting.DARK_BLUE+"["+Formatting.GOLD+"Simple"+Formatting.DARK_PURPLE+"Addon"+Formatting.DARK_BLUE+"] ";
    public void sendToggledMsg() {
        if (Config.get().chatFeedback.get() && chatFeedback && mc.world != null) {
            ChatUtils.forceNextPrefixClass(getClass());
            String msg = prefix+Formatting.WHITE + name + (isActive() ? Formatting.GREEN + " on " : Formatting.RED + " off ");
            Text message = Text.of(msg);
            ((IChatHud) mc.inGameHud.getChatHud()).meteor$add(message, hashCode());
        }
    }

    public void sendDisableMsg(String text) {
        if (mc.world != null) {
            ChatUtils.forceNextPrefixClass(getClass());
            String msg = prefix+Formatting.WHITE + name + Formatting.RED + " OFF " + Formatting.GRAY + text;
            Text message = Text.of(msg);
            ((IChatHud) mc.inGameHud.getChatHud()).meteor$add(message, hashCode());
        }
    }

    public void sendBOInfo(String text) {
        if (mc.world != null) {
            ChatUtils.forceNextPrefixClass(getClass());
            String msg = prefix+Formatting.WHITE + name + " " + text;
            Text message = Text.of(msg);
            ((IChatHud) mc.inGameHud.getChatHud()).meteor$add(message, Objects.hash(name + "-info"));
        }
    }
    public void debug(String text) {
        if (mc.world != null) {
            ChatUtils.forceNextPrefixClass(getClass());
            String msg = prefix+Formatting.WHITE + name + " " + Formatting.AQUA + text;
            Text message = Text.of(msg);
            ((IChatHud) mc.inGameHud.getChatHud()).meteor$add(message, 0);
        }
    }
}
