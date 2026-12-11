package com.simple.addon.mixin.bananaplus;

import com.simple.addon.modules.bananaplus.AnchorPlusBP;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {
    @Inject(method = "jump", at = @At("HEAD"), cancellable = true)
    public void dontJump(CallbackInfo info) {
        AnchorPlusBP anchorPlus = Modules.get().get(AnchorPlusBP.class);
        if ((anchorPlus.isActive() && anchorPlus.cancelJump) ) info.cancel();
    }
}
