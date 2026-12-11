package com.simple.addon.modules.zeon;


import com.simple.addon.Simple;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.text.Text;
import java.io.File;
public class AutoLogin3 extends Module {

    public AutoLogin3() {
        super(Simple.cat, "AutoLogin3", "Auto /login on join.");
    }

    @EventHandler
    private void Send(PacketEvent.Send e) {
        if (e.packet instanceof ChatMessageC2SPacket) {
            String s = ((ChatMessageC2SPacket) e.packet).chatMessage();
            if (s.startsWith("/login ") || s.startsWith("/l ") || s.startsWith("/reg ") || s.startsWith("/register ")) {
                String[] text = s.split(" ");
                if (text.length > 1)
                    save(mc.getCurrentServerEntry().address.toLowerCase(), mc.player.getName().toString().toLowerCase(), text[1]);
            }
        }
    }
    File file = new File(MeteorClient.FOLDER, "Login.nbt");
    String prefix = String.format("§8§l［§b%s§8§l］ ", name);

    public NbtCompound getTag() {
        NbtCompound tag = new NbtCompound();
        try {
            if (file.exists()) {
                tag = NbtIo.read(file);
            } else {
                file.createNewFile();
            }
        } catch (Exception ex) {
        }
        return tag;
    }

    public void login() {
        NbtCompound tag = getTag();
        String name = mc.player.getName().toString().toLowerCase();
        String server = mc.getCurrentServerEntry().address.toLowerCase();
        if (tag.contains(server) && tag.getCompound(server).contains(name)) {
            mc.player.sendChatMessage("/login ", Text.of(tag.getCompound(server).getString(name)));
        } else {
            info(String.format(prefix + "§cПароль для игрока §f%s§c не найден!", name));
        }
    }

    public void save(String server, String name, String pass) {
        NbtCompound tag = getTag();
        if (tag.contains(server) && tag.getCompound(server).contains(name) && tag.getCompound(server).getString(name).equals(pass))
            return;
        if (!tag.contains(server)) tag.put(server, new NbtCompound());
        tag.getCompound(server).putString(name, pass);
        try {
            NbtIo.write(tag, file);
            info(String.format(prefix + "§aПароль для игрока §f%s§a на сервере §f%s§a сохранён!", name, server));
        } catch (Exception e) {
            info(String.format(prefix + "§aДаун что то пошло не так"));
        }
    }
}
