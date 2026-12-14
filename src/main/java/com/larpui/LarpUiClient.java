package com.larpui;

import com.larpui.config.LarpConfig;
import com.larpui.hud.HudManager;
import net.fabricmc.api.ClientModInitializer;

public final class LarpUiClient implements ClientModInitializer {
    public static final String MOD_ID = "larp-ui";

    @Override
    public void onInitializeClient() {
        LarpConfig.load();
        HudManager.initialize();
    }
}
