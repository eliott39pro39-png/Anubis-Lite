# Anubis Lite — Beta (Fabric 1.21.11)

Utility client : combat, base finding (Donut), Litematica printer légit, HUD, modes.

## Download jar

1. Go to **Actions** tab on this repo
2. Open the latest **Build** workflow run
3. Download artifact **anubis-lite-jar**
4. Put `anubis-lite-1.0.0.jar` in your `mods/` folder

Or build locally:
```bash
gradle wrapper --gradle-version 8.12
./gradlew build
```

## Install

1. Minecraft **1.21.11** + **Fabric Loader** + **Fabric API**
2. Put the jar in `mods/`
3. Optional: **MaLiLib** + **Litematica** (for the printer)
4. **Right Shift** = ClickGUI

## Features

- Combat: SwordAura, CrystalAura, MaceAura, AimAssist, Triggerbot, KillAura, AutoTotem, Surround
- Donut: AutoRTP, BaseFinder, StorageESP, StorageTracer, SusChunks, NewChunks, BlockSearch, NetheriteFinder
- Misc: LitematicaPrinter, AutoBuild, FastBreak, FastPlace, AutoTool
- Movement: Speed, Sprint, AutoWalk, Jesus, NoFall
- Render: XRay, Fullbright, ESP, Freelook
- HUD + config save

## Disclaimer

For educational / personal use. Using cheats on multiplayer servers may violate rules and result in bans. You are responsible for how you use this software.
