package com.larpui.hud;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class HudManager {
    private static final List<HudElement> ELEMENTS = new CopyOnWriteArrayList<>();

    private HudManager() {}

    public static void initialize() {
        if (!ELEMENTS.isEmpty()) return;
        ELEMENTS.add(new FpsElement());
        ELEMENTS.add(new CpsElement());
        ELEMENTS.add(new PingElement());
        ELEMENTS.add(new CoordinatesElement());
        ELEMENTS.add(new ArmorElement());
        ELEMENTS.add(new KeystrokesElement());
        ELEMENTS.add(new TargetHudElement());
        ELEMENTS.add(new KeybindPanelElement());
    }

    public static List<HudElement> elements() {
        return ELEMENTS;
    }
}
