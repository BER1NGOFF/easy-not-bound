# Easy Not Bound (Fabric, Minecraft 1.21.11)

Reserves one key for the mod. If you assign that same key to any other action in
Options > Controls > Key Binds, that action shows "Not Bound" instead.

- The reserved key is in Key Binds under "Easy Not Bound" (default: numpad Enter).
- Turn the mod on/off in Mod Menu (open Mod Menu > Easy Not Bound > configure).
- Needs Fabric API. Mod Menu is optional (only for the on/off screen).

## Build
Install JDK 25 (e.g. Eclipse Temurin), then in this folder run:

    gradlew build        (Windows: gradlew.bat build)

The finished mod is `build/libs/easy-not-bound-1.0.0.jar` (not the -sources jar).
Alternatively push this folder to GitHub: the "build" workflow in the Actions tab
produces the jar under "Artifacts".
