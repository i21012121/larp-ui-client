package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class KeystrokesElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.keystrokes;
    }

    @Override
    public String name() {
        return "Keystrokes";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        int x = 8;
        int y = graphics.guiHeight() - 96;
        drawKey(graphics, minecraft, "W", x + 20, y, minecraft.options.keyUp.isDown());
        drawKey(graphics, minecraft, "A", x, y + 20, minecraft.options.keyLeft.isDown());
        drawKey(graphics, minecraft, "S", x + 20, y + 20, minecraft.options.keyDown.isDown());
        drawKey(graphics, minecraft, "D", x + 40, y + 20, minecraft.options.keyRight.isDown());
    }

    private void drawKey(GuiGraphics graphics, Minecraft minecraft, String key, int x, int y, boolean active) {
        int fill = active ? LarpConfig.accent : LarpConfig.background;
        graphics.fill(x, y, x + 18, y + 18, fill);
        graphics.drawString(minecraft.font, key, x + 6, y + 5, 0xFFFFFFFF, true);
    }
}
