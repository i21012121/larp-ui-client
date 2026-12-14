package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;

public final class TargetHudElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.targetHud;
    }

    @Override
    public String name() {
        return "Target HUD";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        if (minecraft.crosshairPickEntity == null || minecraft.crosshairPickEntity instanceof LivingEntity == false) {
            return;
        }
        LivingEntity target = (LivingEntity) minecraft.crosshairPickEntity;
        int x = 12;
        int y = 72;
        int width = 168;
        graphics.fill(x, y, x + width, y + 56, LarpConfig.background);
        graphics.fill(x, y, x + 3, y + 56, LarpConfig.accent);
        graphics.drawString(minecraft.font, target.getName().getString(), x + 10, y + 8, 0xFFFFFFFF, true);
        float health = target.getHealth();
        float max = Math.max(target.getMaxHealth(), 1.0f);
        int bar = (int) (150.0f * health / max);
        graphics.fill(x + 9, y + 38, x + 159, y + 42, 0xFF24202E);
        graphics.fill(x + 9, y + 38, x + 9 + bar, y + 42, 0xFFB56DFF);
    }
}
