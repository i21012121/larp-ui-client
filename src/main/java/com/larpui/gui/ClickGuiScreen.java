package com.larpui.gui;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ClickGuiScreen extends Screen {
    private final String[] groups = {"Combat", "Movement", "Render", "World", "Client"};
    private final String[][] modules = {
            {"Target HUD", "Armor HUD", "Crosshair"},
            {"Sprint", "Flight", "Keystrokes"},
            {"FPS", "CPS", "Coordinates", "Ping"},
            {"Chest ESP", "Tracers", "Waypoints"},
            {"KeyBinds", "Theme", "Config"}
    };
    private int selected = 0;

    public ClickGuiScreen() {
        super(Component.literal("LARP UI"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        int w = 390;
        int h = 270;
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        graphics.fill(x - 2, y - 2, x + w + 2, y + h + 2, 0xFF070A12);
        graphics.fill(x, y, x + w, y + h, 0xF0181B28);
        graphics.fill(x, y, x + w, y + 28, 0xFF111420);
        graphics.fill(x, y + 27, x + w, y + 29, LarpConfig.accent);
        graphics.drawString(font, "LARP UI", x + 12, y + 9, 0xFFE9E7F1, true);

        int leftW = 94;
        graphics.fill(x, y + 29, x + leftW, y + h, 0xE9141722);
        for (int i = 0; i < groups.length; i++) {
            int gy = y + 42 + i * 38;
            int color = i == selected ? LarpConfig.accent : 0xFF9A9DA8;
            graphics.fill(x + 7, gy - 7, x + leftW - 7, gy + 17, i == selected ? 0x25242B3B : 0x00000000);
            graphics.drawString(font, groups[i], x + 14, gy, color, i == selected);
        }

        int mx = x + leftW + 12;
        for (int i = 0; i < modules[selected].length; i++) {
            int my = y + 43 + i * 42;
            boolean enabled = moduleEnabled(modules[selected][i]);
            graphics.fill(mx, my - 7, x + w - 12, my + 22, enabled ? 0xFF24243A : 0xFF20232F);
            graphics.fill(mx, my - 7, mx + 3, my + 22, enabled ? LarpConfig.accent : 0xFF454958);
            graphics.drawString(font, modules[selected][i], mx + 12, my + 1, enabled ? 0xFFF3F1FA : 0xFF8B8F9B, true);
            graphics.fill(x + w - 42, my - 2, x + w - 22, my + 10, enabled ? LarpConfig.accent : 0xFF565A67);
        }

        drawThemeDots(graphics, x + w - 92, y + h - 24);
    }

    private void drawThemeDots(GuiGraphics graphics, int x, int y) {
        int[] colors = {0xFFB56DFF, 0xFF5AA7FF, 0xFFFF6A9F, 0xFF63DCA5, 0xFFFFC45A};
        for (int i = 0; i < colors.length; i++) {
            graphics.fill(x + i * 16, y, x + i * 16 + 10, y + 10, colors[i]);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        if (event.button() != 0) return super.mouseClicked(event, doubleClick);
        int w = 390;
        int h = 270;
        int x = (width - w) / 2;
        int y = (height - h) / 2;
        if (mouseX >= x && mouseX <= x + 94 && mouseY >= y + 29 && mouseY <= y + h) {
            int index = ((int) mouseY - (y + 42) + 7) / 38;
            if (index >= 0 && index < groups.length) selected = index;
            return true;
        }

        int mx = x + 106;
        for (int i = 0; i < modules[selected].length; i++) {
            int my = y + 43 + i * 42;
            if (mouseX >= mx && mouseX <= x + w - 12 && mouseY >= my - 7 && mouseY <= my + 22) {
                toggle(modules[selected][i]);
                LarpConfig.save();
                return true;
            }
        }

        int tx = x + w - 92;
        int ty = y + h - 24;
        if (mouseY >= ty && mouseY <= ty + 10) {
            int index = ((int) mouseX - tx) / 16;
            int[] colors = {0xFFB56DFF, 0xFF5AA7FF, 0xFFFF6A9F, 0xFF63DCA5, 0xFFFFC45A};
            if (index >= 0 && index < colors.length) {
                LarpConfig.accent = colors[index];
                LarpConfig.save();
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    private boolean moduleEnabled(String name) {
        return switch (name) {
            case "FPS" -> LarpConfig.fps;
            case "CPS" -> LarpConfig.cps;
            case "Ping" -> LarpConfig.ping;
            case "Coordinates" -> LarpConfig.coordinates;
            case "Armor HUD" -> LarpConfig.armor;
            case "Keystrokes" -> LarpConfig.keystrokes;
            case "Target HUD" -> LarpConfig.targetHud;
            case "KeyBinds" -> LarpConfig.keybindPanel;
            default -> false;
        };
    }

    private void toggle(String name) {
        switch (name) {
            case "FPS" -> LarpConfig.fps = !LarpConfig.fps;
            case "CPS" -> LarpConfig.cps = !LarpConfig.cps;
            case "Ping" -> LarpConfig.ping = !LarpConfig.ping;
            case "Coordinates" -> LarpConfig.coordinates = !LarpConfig.coordinates;
            case "Armor HUD" -> LarpConfig.armor = !LarpConfig.armor;
            case "Keystrokes" -> LarpConfig.keystrokes = !LarpConfig.keystrokes;
            case "Target HUD" -> LarpConfig.targetHud = !LarpConfig.targetHud;
            case "KeyBinds" -> LarpConfig.keybindPanel = !LarpConfig.keybindPanel;
        }
    }
}
