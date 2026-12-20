package com.keyboardlook.mixin;

import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyMapping.class)
public interface KeyMappingAccessor {
    @Accessor("clickCount")
    int keyboardlook$getClickCount();

    @Accessor("clickCount")
    void keyboardlook$setClickCount(int value);
}
