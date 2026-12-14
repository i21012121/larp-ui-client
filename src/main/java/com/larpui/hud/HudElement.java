package com.larpui.hud;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.Minecraft;

public interface HudElement {
    void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta);

    default boolean isEnabled() {
        return true;
    }

    default String name() {
        return getClass().getSimpleName();
    }

    default int defaultX(int screenWidth) {
        return 8;
    }

    default int defaultY(int screenHeight) {
        return 8;
    }
}
