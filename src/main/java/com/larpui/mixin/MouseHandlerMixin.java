package com.larpui.mixin;

import com.larpui.state.LarpState;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Inject(method = "onPress", at = @At("HEAD"))
    private void larp$onPress(long window, int button, int action, int modifiers, CallbackInfo ci) {
        if (button == 0 && action == 1) {
            LarpState.registerLeftClick();
        }
    }
}
