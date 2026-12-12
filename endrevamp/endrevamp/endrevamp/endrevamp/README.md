# End Revamp (Fabric, Minecraft 1.21.11)

Version 0.1 adds:
- **Electrocuted** effect: 1 damage per second, 5 seconds.
- **End Jelly**: swims in Warped Water, shocks you on touch, drops **Ender Jelly**.
- **Warped Water**: glowing violet water, gives Regeneration while you swim in it. Spawns as pools on the outer End islands.
- **Ender Dinner**: Ender Jelly in the middle + 8 sugar around it. Eat it once for permanent Speed 3 + Haste 2.

## Build it (no coding needed)

### Option A: let GitHub build it for you (nothing to install)
1. Make a free account at github.com and create a new empty repository.
2. Upload ALL files from this folder (including the hidden `.github` folder) to the repository.
3. Open the **Actions** tab, wait for the green check, open the run, download **Artifacts**.
4. Inside is `endrevamp-0.1.0.jar` (ignore the `-sources` jar).
If the run shows a red X, copy the error text and send it to Claude.

### Option B: build on your computer
1. Install Java 21 or newer.
2. In this folder run `./gradlew build` (Windows: `gradlew.bat build`).
3. The jar appears in `build/libs/`.

## Play it
Install Fabric Loader for 1.21.11, put **Fabric API (0.141.7 or newer for 1.21.11)** and `endrevamp-0.1.0.jar` into your `mods` folder.

## Quick test commands
- `/give @s endrevamp:warped_water_bucket`
- `/give @s endrevamp:end_jelly_spawn_egg`
- `/effect give @s endrevamp:electrocuted 5`
- `/give @s endrevamp:ender_jelly` then craft the Ender Dinner

## Update 0.2.0
- New 3D End Jelly model (translucent bell, spotted core, swaying tentacles)
- Fewer jellies (spawn weight 4, single jelly instead of groups)
- Bigger Warped Water lakes (clusters of lakes that merge)
