# Keyboard Look (Fabric, Minecraft 26.4 / 26.4.1)

Play Minecraft without a mouse or trackpad.

| Key | Action |
|-----|--------|
| I / K | Look up / down |
| J / L | Look left / right |
| U | Left click (attack, break blocks; hold to keep mining) |
| O | Right click (use, place; hold to repeat) |

All keys are rebindable under Options → Controls → Key Binds → "Keyboard Look".

Note: vanilla binds **L** to Advancements. Rebind or unbind Advancements in Controls to avoid the conflict.

## Install
1. Install Fabric Loader 0.20.1+ for Minecraft 26.4 or 26.4.1, plus Fabric API.
2. Drop `keyboard-look-1.0.0.jar` into your `mods` folder.

## Build
`./gradlew build` (needs Java 25) → `build/libs/keyboard-look-1.0.0.jar`

Turn speed: `TURN_SPEED_DEG_PER_SEC` in `src/main/java/com/keyboardlook/KeyboardLook.java` (default 180°/s).
