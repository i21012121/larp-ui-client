package com.larpui.mixin;

import com.larpui.config.LarpConfig;
import com.larpui.gui.ClickGuiScreen;
import com.larpui.gui.HudEditorScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void larp$init(CallbackInfo ci) {
        Minecraft minecraft = Minecraft.getInstance();
        int panelW = 300;
        int panelH = 250;
        int x = (width - panelW) / 2;
        int y = (height - panelH) / 2;

        addRenderableWidget(Button.builder(Component.literal("Singleplayer"),
                button -> minecraft.setScreen(new SelectWorldScreen((TitleScreen) (Object) this)))
                .bounds(x + 60, y + 103, panelW - 120, 22).build());
        addRenderableWidget(Button.builder(Component.literal("Multiplayer"),
                button -> minecraft.setScreen(new JoinMultiplayerScreen((TitleScreen) (Object) this)))
                .bounds(x + 60, y + 129, panelW - 120, 22).build());
        addRenderableWidget(Button.builder(Component.literal("Minecraft Options"),
                button -> minecraft.setScreen(new OptionsScreen((TitleScreen) (Object) this, minecraft.options)))
                .bounds(x + 60, y + 155, panelW - 120, 22).build());
        addRenderableWidget(Button.builder(Component.literal("LARP UI Settings"),
                button -> minecraft.setScreen(new ClickGuiScreen()))
                .bounds(x + 60, y + 181, panelW - 120, 22).build());
        addRenderableWidget(Button.builder(Component.literal("Quit Game"),
                button -> minecraft.stop())
                .bounds(x + 60, y + 207, panelW - 120, 22).build());
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void larp$render(GuiGraphics graphics, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ci.cancel();
        graphics.fill(0, 0, width, height, 0xFF171A2B);

        int grid = 32;
        for (int gx = 0; gx < width; gx += grid) {
            graphics.fill(gx, 0, gx + 1, height, 0x0AFFFFFF);
        }
        for (int gy = 0; gy < height; gy += grid) {
            graphics.fill(0, gy, width, gy + 1, 0x0AFFFFFF);
        }

        int panelW = 300;
        int panelH = 250;
        int x = (width - panelW) / 2;
        int y = (height - panelH) / 2;
        graphics.fill(x - 1, y - 1, x + panelW + 1, y + panelH + 1, 0xFF11131F);
        graphics.fill(x, y, x + panelW, y + panelH, 0xD7181B2A);

        int cx = x + panelW / 2;
        drawLogo(graphics, cx - 8, y + 28);
        graphics.drawString(font, "Larp Client", cx - 7, y + 43, 0xFFF0EFF5, true);

        renderTitleButtons(graphics, mouseX, mouseY, x, y, panelW);
    }

    private void renderTitleButtons(GuiGraphics graphics, int mouseX, int mouseY, int x, int y, int panelW) {
        String[] labels = {"Singleplayer", "Multiplayer", "Minecraft Options", "LARP UI Settings", "Quit Game"};
        for (int i = 0; i < labels.length; i++) {
            int bx = x + 60;
            int by = y + 103 + i * 26;
            boolean hover = mouseX >= bx && mouseX <= bx + panelW - 120
                    && mouseY >= by && mouseY <= by + 22;
            if (hover) {
                graphics.fill(bx - 8, by - 3, bx + panelW - 112, by + 25, 0x1CB56DFF);
            }
            graphics.drawString(font, labels[i], bx + (panelW - 120 - font.width(labels[i])) / 2,
                    by + 7, hover ? LarpConfig.accent : 0xFF777D8E, false);
        }
    }

    private void drawLogo(GuiGraphics graphics, int x, int y) {
        int accent = 0xFFF3F1FA;
        graphics.fill(x + 7, y, x + 9, y + 8, accent);
        graphics.fill(x + 9, y + 7, x + 18, y + 9, accent);
        graphics.fill(x + 16, y + 2, x + 18, y + 11, accent);
        graphics.fill(x + 2, y + 11, x + 16, y + 13, accent);
        graphics.fill(x + 2, y + 12, x + 4, y + 21, accent);
        graphics.fill(x + 4, y + 19, x + 13, y + 21, accent);
        graphics.fill(x + 11, y + 14, x + 13, y + 20, accent);
    }
}
