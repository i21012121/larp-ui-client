package com.larpui.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class LarpConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("larp-ui.json");
    private static Data data = new Data();

    public static int accent = 0xFFB56DFF;
    public static int background = 0xF01A1A2A;
    public static boolean fps = true;
    public static boolean cps = true;
    public static boolean ping = true;
    public static boolean coordinates = true;
    public static boolean armor = true;
    public static boolean keystrokes = true;
    public static boolean targetHud = true;
    public static boolean keybindPanel = true;

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                try (Reader reader = Files.newBufferedReader(FILE)) {
                    data = GSON.fromJson(reader, Data.class);
                }
                if (data == null) data = new Data();
            }
            accent = data.accent;
            background = data.background;
            fps = data.fps;
            cps = data.cps;
            ping = data.ping;
            coordinates = data.coordinates;
            armor = data.armor;
            keystrokes = data.keystrokes;
            targetHud = data.targetHud;
            keybindPanel = data.keybindPanel;
        } catch (Exception ignored) {
            data = new Data();
        }
    }

    public static void save() {
        data.accent = accent;
        data.background = background;
        data.fps = fps;
        data.cps = cps;
        data.ping = ping;
        data.coordinates = coordinates;
        data.armor = armor;
        data.keystrokes = keystrokes;
        data.targetHud = targetHud;
        data.keybindPanel = keybindPanel;
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                GSON.toJson(data, writer);
            }
        } catch (Exception ignored) {
        }
    }

    private static final class Data {
        int accent = 0xFFB56DFF;
        int background = 0xF01A1A2A;
        boolean fps = true;
        boolean cps = true;
        boolean ping = true;
        boolean coordinates = true;
        boolean armor = true;
        boolean keystrokes = true;
        boolean targetHud = true;
        boolean keybindPanel = true;
    }
}
