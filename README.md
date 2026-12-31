# FREAK VISUAL — Minecraft 1.21.1 / Fabric

Client-side starter project for an original visual client mod.

## Included in this first build
- Minimal FPS HUD (H toggles it).
- Hold C for zoom; the previous FOV is restored when the key is released.
- Russian and English key names.

## Build
Requires JDK 21 and Gradle (or use the included Gradle wrapper if you add one):
```bash
gradle build
```
The mod JAR will be in `build/libs/`.

## Planned next modules
- Free Look (camera rotation independent of player body; requires a dedicated mixin and multiplayer-safe testing).
- Visual module screen with categories, toggles, sliders and color themes.
- Performance settings with safe, user-configurable options.
- HUD editor and additional visual effects.

This is an original implementation, not a copy of third-party source/assets. It does not include cheats or bypasses.
