package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class CoordinatesElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.coordinates;
    }

    @Override
    public String name() {
        return "Coordinates";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        if (minecraft.player == null) return;
        String text = String.format("XYZ  %.1f, %.1f, %.1f",
                minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ());
        int y = graphics.guiHeight() - 40;
        graphics.fill(7, y - 5, 7 + minecraft.font.width(text) + 12, y + 13, LarpConfig.background);
        graphics.drawString(minecraft.font, text, 13, y, LarpConfig.accent, true);
    }
}
