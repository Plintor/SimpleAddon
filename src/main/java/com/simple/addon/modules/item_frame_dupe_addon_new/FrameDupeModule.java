package com.simple.addon.modules.item_frame_dupe_addon_new;

import java.util.List;
import com.simple.addon.Simple;
import meteordevelopment.meteorclient.events.entity.player.InteractEntityEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
public class FrameDupeModule extends Module {
    private boolean canAttack = false;
    private boolean duping = false;

    public FrameDupeModule() {
        super(Simple.cat, "ItemFrameDupeNew", "auto frame dupe");
    }

    @Override
    public void onActivate() {
        super.onActivate();
        doDupe();
    }

    @EventHandler
    public void onInteractItemFrame(InteractEntityEvent interactEntityEvent) {
        if (!getShouldDupe()) {
            return;
        }

        if (interactEntityEvent.entity instanceof ItemFrameEntity) {
            duping = true;
        }
    }

    // Sound Handler
    @EventHandler
    public void onPacketReceive(PacketEvent.Receive event) {
        String soundName;
        if (event.packet instanceof PlaySoundS2CPacket) {
            PlaySoundS2CPacket soundPacket = (PlaySoundS2CPacket) event.packet;
            soundName = soundPacket.getSound().toString();
            if (soundName.equalsIgnoreCase("minecraft:block.piston.contract") || soundName.equalsIgnoreCase("block.piston.contract")) {
                if (mc.player != null) {
                    canAttack = true;
                }
            }
        }
    }


    public void doDupe() {
        ClientPlayerInteractionManager c = MinecraftClient.getInstance().interactionManager;
        PlayerEntity p = MinecraftClient.getInstance().player;
        ClientWorld w = MinecraftClient.getInstance().world;

        assert c != null;
        assert p != null;
        assert w != null;

        List<ItemFrameEntity> itemFrames;
        ItemFrameEntity itemFrame;
        Box box;

        while (duping) {
            box = new Box(p.getEyePos().add(-3, -3, -3), p.getEyePos().add(3, 3, 3));
            itemFrames = w.getEntitiesByClass(ItemFrameEntity.class, box, itemFrameEntity -> true);
            if (itemFrames.isEmpty())
                continue;
            itemFrame = itemFrames.get(0);
            c.interactEntity(p, itemFrame, Hand.MAIN_HAND);

            if (itemFrame.getHeldItemStack().getCount() > 0 && canAttack == true) {
                c.attackEntity(p, itemFrame);
                canAttack = false;
            }
            duping = false;
        }
    }

    public boolean getShouldDupe() {
        if (!isActive())
        {
            return false;
        }

        return MinecraftClient.getInstance().mouse.wasRightButtonClicked();
    }
}
