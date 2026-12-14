# LARP UI

LARP UI is a client-side Minecraft Fabric mod with a dark Russian PvP visual style, a custom title screen, ClickGUI, configurable themes and a draggable HUD editor.

## Requirements

- Minecraft 1.21.11
- Java 21
- Fabric Loader 0.18.4 or newer
- Fabric-compatible 1.21.11 game files

## Controls

- **Right Shift**: open or close the ClickGUI
- **R**: open or close the HUD editor
- **Escape**: return from a LARP UI screen

## Building

```bash
./gradlew build
```

The compiled mod JAR is written to `build/libs/larp-ui-1.0.0.jar`.

## Installation

1. Install the Fabric Loader for Minecraft 1.21.11.
2. Place the built JAR in `.minecraft/mods`.
3. Start the Minecraft 1.21.11 Fabric profile.

## Included Features

- Custom LARP-style title screen
- Custom purple-theme ClickGUI
- Draggable HUD editor
- FPS, CPS and ping counters
- XYZ coordinates
- Armor display
- Keystrokes
- Target health HUD
- Keybind panel
- Persistent JSON configuration
