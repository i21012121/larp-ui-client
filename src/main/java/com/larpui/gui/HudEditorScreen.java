package com.larpui.gui;

import com.larpui.config.LarpConfig;
import com.larpui.hud.HudManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class HudEditorScreen extends Screen {
    private boolean dragging;
    private int dragOffsetX;
    private int dragOffsetY;
    private int activeIndex = -1;
    private final int[] xs = new int[8];
    private final int[] ys = new int[8];

    public HudEditorScreen() {
        super(Component.literal("LARP HUD Editor"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        graphics.fill(0, 0, width, height, 0xA00A0D16);
        graphics.drawString(font, "HUD EDITOR", 12, 12, LarpConfig.accent, true);
        graphics.drawString(font, "Drag elements to reposition", 12, 24, 0xFF858997, false);

        if (xs[0] == 0 && ys[0] == 0) {
            xs[0] = 8; ys[0] = 8;
            xs[1] = 80; ys[1] = 8;
            xs[2] = 158; ys[2] = 8;
            xs[3] = 7; ys[3] = height - 40;
            xs[4] = width / 2 - 82; ys[4] = height - 55;
            xs[5] = 8; ys[5] = height - 96;
            xs[6] = 12; ys[6] = 72;
            xs[7] = width - 178; ys[7] = height / 2 - 41;
        }

        for (int i = 0; i < HudManager.elements().size(); i++) {
            if (!HudManager.elements().get(i).isEnabled()) continue;
            int x = xs[i];
            int y = ys[i];
            int w = i == 6 ? 168 : i == 7 ? 160 : i == 4 ? 164 : i == 5 ? 58 : i == 3 ? 180 : 64;
            int h = i == 6 ? 56 : i == 7 ? 82 : i == 4 ? 20 : i == 5 ? 58 : i == 3 ? 18 : 21;
            graphics.fill(x - 2, y - 2, x + w + 2, y + h + 2, 0x30FFFFFF);
            graphics.drawString(font, HudManager.elements().get(i).name(), x + 4, y + 4, 0xFFFFFFFF, true);
        }

        if (dragging && activeIndex >= 0) {
            xs[activeIndex] = mouseX - dragOffsetX;
            ys[activeIndex] = mouseY - dragOffsetY;
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        if (event.button() == 0) {
            for (int i = 0; i < HudManager.elements().size(); i++) {
                if (!HudManager.elements().get(i).isEnabled()) continue;
                int w = i == 6 ? 168 : i == 7 ? 160 : i == 4 ? 164 : i == 5 ? 58 : i == 3 ? 180 : 64;
                int h = i == 6 ? 56 : i == 7 ? 82 : i == 4 ? 20 : i == 5 ? 58 : i == 3 ? 18 : 21;
                if (mouseX >= xs[i] - 2 && mouseX <= xs[i] + w + 2
                        && mouseY >= ys[i] - 2 && mouseY <= ys[i] + h + 2) {
                    activeIndex = i;
                    dragging = true;
                    dragOffsetX = (int) mouseX - xs[i];
                    dragOffsetY = (int) mouseY - ys[i];
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        dragging = false;
        return super.mouseReleased(event);
    }
}
