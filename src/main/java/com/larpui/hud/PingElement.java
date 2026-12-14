package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public final class PingElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.ping;
    }

    @Override
    public String name() {
        return "Ping";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        int ping = 0;
        if (minecraft.player != null) {
            PlayerInfo info = minecraft.getConnection() == null ? null
                    : minecraft.getConnection().getPlayerInfo(minecraft.player.getUUID());
            if (info != null) ping = info.getLatency();
        }
        graphics.fill(158, 8, 216, 29, LarpConfig.background);
        graphics.drawString(minecraft.font, ping + "ms", 164, 12, LarpConfig.accent, true);
    }
}
