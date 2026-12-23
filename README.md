# Keyboard Look (Fabric, Minecraft 1.21.11 and 26.4 / 26.4.1)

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
1. Install Fabric Loader and Fabric API for your Minecraft version.
2. Drop the matching jar into your `mods` folder:

| Minecraft | Jar | Fabric Loader |
|-----------|-----|---------------|
| 26.4, 26.4.1 | `keyboard-look-1.0.0+26.4.jar` | 0.20.1+ |
| 1.21.11 | `keyboard-look-1.0.0+1.21.11.jar` | 0.18.4+ |

## Build
`./gradlew buildAndCollect` (run it with Java 25) builds every version into `build/libs/`.

One source tree covers all versions through [Stonecutter](https://stonecutter.kikugie.dev/): version differences are `//?` comments in the code, and dependency versions are in `stonecutter.properties.toml`.

Turn speed: `TURN_SPEED_DEG_PER_SEC` in `src/main/java/com/keyboardlook/KeyboardLook.java` (default 180°/s).
