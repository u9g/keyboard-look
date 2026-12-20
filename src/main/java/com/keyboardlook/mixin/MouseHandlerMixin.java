package com.keyboardlook.mixin;

import com.keyboardlook.KeyboardLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MouseHandlerMixin {
    @Shadow @Final private Minecraft minecraft;

    @Unique private long keyboardlook$lastNanos = -1;

    @Inject(method = "handleAccumulatedMovement", at = @At("HEAD"))
    private void keyboardlook$turn(CallbackInfo ci) {
        long now = System.nanoTime();
        if (keyboardlook$lastNanos >= 0) {
            // Clamp so a lag spike doesn't spin the camera wildly.
            double dt = Math.min((now - keyboardlook$lastNanos) / 1.0e9, 0.1);
            KeyboardLook.turnCamera(minecraft, dt);
        }
        keyboardlook$lastNanos = now;
    }
}
