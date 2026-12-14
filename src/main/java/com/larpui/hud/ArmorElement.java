package com.larpui.hud;

import com.larpui.config.LarpConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public final class ArmorElement implements HudElement {
    @Override
    public boolean isEnabled() {
        return LarpConfig.armor;
    }

    @Override
    public String name() {
        return "Armor";
    }

    @Override
    public void render(GuiGraphics graphics, Minecraft minecraft, float tickDelta) {
        if (minecraft.player == null) return;
        int x = graphics.guiWidth() / 2 - 82;
        int y = graphics.guiHeight() - 55;
        EquipmentSlot[] slots = {
                EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
        };
        for (int i = 0; i < slots.length; i++) {
            ItemStack stack = minecraft.player.getItemBySlot(slots[i]);
            if (!stack.isEmpty()) {
                graphics.renderItem(stack, x + i * 41, y);
            }
        }
    }
}
