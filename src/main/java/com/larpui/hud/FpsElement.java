package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class FpsElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.fps;
    }

    @Override
    public String name() {
        return "FPS";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        graphics.fill(8, 8, 72, 29, LarpConfig.background);
        graphics.drawString(minecraft.font, "FPS " + minecraft.getFps(), 14, 12, LarpConfig.accent, true);
    }

    @Override
    public int defaultX(int screenWidth) {
        return 8;
    }
}
