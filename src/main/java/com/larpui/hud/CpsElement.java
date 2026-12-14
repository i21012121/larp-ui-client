package com.larpui.hud;

import com.larpui.config.LarpConfig;
import com.larpui.state.LarpState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class CpsElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.cps;
    }

    @Override
    public String name() {
        return "CPS";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        graphics.fill(80, 8, 150, 29, LarpConfig.background);
        graphics.drawString(minecraft.font, "CPS " + LarpState.getLeftCps(), 86, 12, LarpConfig.accent, true);
    }
}
