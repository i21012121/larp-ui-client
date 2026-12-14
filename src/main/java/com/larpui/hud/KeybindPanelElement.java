package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class KeybindPanelElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.keybindPanel;
    }

    @Override
    public String name() {
        return "KeyBinds";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        int w = 160;
        int h = 82;
        int x = graphics.guiWidth() - w - 18;
        int y = graphics.guiHeight() / 2 - h / 2;
        graphics.fill(x, y, x + w, y + h, 0xD0141724);
        graphics.fill(x, y, x + w, y + 26, 0xFF10131F);
        graphics.drawString(minecraft.font, "KeyBinds", x + 9, y + 8, LarpConfig.accent, true);
        graphics.fill(x + w - 24, y + 8, x + w - 14, y + 10, 0xFF4A4F5C);
        graphics.fill(x + w - 20, y + 4, x + w - 18, y + 14, 0xFF4A4F5C);

        graphics.drawString(minecraft.font, "Sprint", x + 9, y + 35, 0xFF72798A, false);
        graphics.drawString(minecraft.font, "Shift", x + w - 50, y + 35, 0xFFE7E5F0, true);
        graphics.drawString(minecraft.font, "Right Flight", x + 9, y + 58, 0xFF72798A, false);
        graphics.drawString(minecraft.font, "N", x + w - 18, y + 58, 0xFFE7E5F0, true);
    }
}
