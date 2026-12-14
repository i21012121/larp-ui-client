package com.larpui.mixin;

import com.larpui.gui.ClickGuiScreen;
import com.larpui.gui.HudEditorScreen;
import com.larpui.state.LarpState;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void larp$tick(CallbackInfo ci) {
        Minecraft minecraft = (Minecraft) (Object) this;
        long window = minecraft.getWindow().getHandle();

        if (LarpState.consumeAttackPress(minecraft.options.keyAttack.isDown())) {
            LarpState.registerLeftClick();
        }

        boolean rightShift = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
        if (LarpState.consumeRightShift(rightShift)) {
            if (minecraft.screen instanceof ClickGuiScreen) {
                minecraft.setScreen(null);
            } else {
                minecraft.setScreen(new ClickGuiScreen());
            }
        }

        boolean r = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_R) == GLFW.GLFW_PRESS;
        if (LarpState.consumeR(r) && minecraft.screen == null) {
            minecraft.setScreen(new HudEditorScreen());
        }
    }
}
