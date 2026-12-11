package com.simpledeathbans.mixin.client;

import com.simpledeathbans.client.SinglePlayerBanHandler;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import com.simpledeathbans.compat.ScreenCompat;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin to block keyboard input when banned in single-player.
 * Allows ESC key for pause menu, F3 for debug, T for chat (to use /sdb unban),
 * ENTER for sending chat, and slash for commands.
 */
@Mixin(KeyboardHandler.class)
public class KeyboardMixin {
    
    @Shadow @Final private Minecraft minecraft;
    
    @Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
    private void onKeyPress(long window, int action, KeyEvent keyInput, CallbackInfo ci) {
        // Only block in single-player when banned
        if (minecraft.hasSingleplayerServer() && SinglePlayerBanHandler.isBanned()) {
            if (ScreenCompat.current(minecraft) != null) {
                // Allow all input in screens (needed for typing in chat)
                return;
            }
            
            int key = keyInput.key();
            if (key != InputConstants.KEY_ESCAPE && key != InputConstants.KEY_F3 && key != InputConstants.KEY_T
                    && key != InputConstants.KEY_SLASH && key != InputConstants.KEY_RETURN) {
                ci.cancel();
            }
        }
    }
}
