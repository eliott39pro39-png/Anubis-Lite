package net.anubislite.mixin;

import net.anubislite.module.ModuleManager;
import net.anubislite.module.impl.misc.FastPlace;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MixinMinecraftClient {

    @Shadow
    private int itemUseCooldown;

    @Inject(method = "tick", at = @At("HEAD"))
    private void anubis$fastPlace(CallbackInfo ci) {
        var mod = ModuleManager.get().getByName("FastPlace");
        if (mod instanceof FastPlace fp && fp.isEnabled()) {
            if (itemUseCooldown > fp.getDelay()) {
                itemUseCooldown = fp.getDelay();
            }
        }
    }
}
