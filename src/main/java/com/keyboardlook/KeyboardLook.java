package com.keyboardlook;

import com.keyboardlook.mixin.KeyMappingAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//? if >=26.1 {
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
//?} else
//import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class KeyboardLook implements ClientModInitializer {
    /** How fast the camera turns while a look key is held, in degrees per second. */
    public static final double TURN_SPEED_DEG_PER_SEC = 180.0;

    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("keyboardlook", "controls"));

    public static KeyMapping lookUp;
    public static KeyMapping lookLeft;
    public static KeyMapping lookDown;
    public static KeyMapping lookRight;
    public static KeyMapping leftClick;
    public static KeyMapping rightClick;

    private static boolean leftWasDown;
    private static boolean rightWasDown;

    @Override
    public void onInitializeClient() {
        lookUp = register("look_up", InputConstants.KEY_I);
        lookLeft = register("look_left", InputConstants.KEY_J);
        lookDown = register("look_down", InputConstants.KEY_K);
        lookRight = register("look_right", InputConstants.KEY_L);
        leftClick = register("left_click", InputConstants.KEY_U);
        rightClick = register("right_click", InputConstants.KEY_O);

        // Runs before vanilla handles attack/use each tick.
        ClientTickEvents.START_CLIENT_TICK.register(KeyboardLook::forwardClicks);
    }

    private static KeyMapping register(String name, int key) {
        KeyMapping mapping = new KeyMapping("key.keyboardlook." + name, key, CATEGORY);
        //? if >=26.1 {
        return KeyMappingHelper.registerKeyMapping(mapping);
        //?} else
        //return KeyBindingHelper.registerKeyBinding(mapping);
    }

    /** Mirror the U/O keys onto vanilla's attack/use mappings, as if the mouse buttons were pressed. */
    private static void forwardClicks(Minecraft mc) {
        boolean inGame = mc.player != null && !isScreenOpen(mc);
        leftWasDown = forward(leftClick.isDown() && inGame, leftWasDown, mc.options.keyAttack);
        rightWasDown = forward(rightClick.isDown() && inGame, rightWasDown, mc.options.keyUse);
    }

    private static boolean forward(boolean down, boolean wasDown, KeyMapping target) {
        if (down && !wasDown) {
            target.setDown(true);
            KeyMappingAccessor acc = (KeyMappingAccessor) target;
            acc.keyboardlook$setClickCount(acc.keyboardlook$getClickCount() + 1);
        } else if (!down && wasDown) {
            target.setDown(false);
        }
        return down;
    }

    private static boolean isScreenOpen(Minecraft mc) {
        //? if >=26.2 {
        return mc.gui.screen() != null;
        //?} else
        //return mc.screen != null;
    }

    /** Called every frame (from MouseHandler) so camera movement is smooth regardless of tick rate. */
    public static void turnCamera(Minecraft mc, double deltaSeconds) {
        if (mc.player == null || isScreenOpen(mc) || !mc.isWindowActive()) return;
        double yaw = 0, pitch = 0;
        if (lookLeft.isDown()) yaw -= 1;
        if (lookRight.isDown()) yaw += 1;
        if (lookUp.isDown()) pitch -= 1;
        if (lookDown.isDown()) pitch += 1;
        if (yaw == 0 && pitch == 0) return;
        double degrees = TURN_SPEED_DEG_PER_SEC * deltaSeconds;
        // Entity.turn scales its input by 0.15 degrees per unit.
        mc.player.turn(yaw * degrees / 0.15, pitch * degrees / 0.15);
    }
}
