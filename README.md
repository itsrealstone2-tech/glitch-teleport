# Glitch Teleport

A Fabric mod for Minecraft Java Edition 1.21.11. Press a key and your player breaks into purple and black glitch
particles, vanishes, and re-forms at the block you were looking at.

> **Status: not compiled and not tested in game yet.** The code is set up to build on GitHub Actions the same way as
> Spider Ultimate. See *Honest status* below.

## Install
1. Create a Minecraft **1.21.11** profile with **Fabric Loader 0.17 or newer**.
2. Put **Fabric API 0.141.6+1.21.11** (or newer for 1.21.11) and `glitch-teleport-1.0.0.jar` in the `mods` folder.
3. Install the mod on the **server** too. Teleporting is decided by the server. Without the mod there, pressing the key only shows a message.

## Controls
- Default key: **G**.
- Change it in **Options > Controls > Glitch Teleport**.

## How it works
- The target is the point your crosshair is on, up to **24 blocks** away. The player lands on the nearest solid floor at that point, keeping the same horizontal position.
- The glitch takes about half a second: the body goes purple and black and is hidden, the player teleports, then the body re-forms at the destination.
- The caster gets a short screen distortion.
- Cooldown: **2 seconds** by default.
- The server checks everything (range, floor, cooldown, one glitch at a time). The client only sends the key press.

## Config
`config/glitchteleport.json` is created on first start:

| Setting | Default | Meaning |
|---|---|---|
| `rangeBlocks` | `24.0` | Longest distance in blocks (4 to 64) |
| `cooldownTicks` | `40` | Cooldown in ticks, 20 ticks = 1 second (0 to 1200) |

## Honest status
- **Not compiled yet.** Gradle could not run in the development sandbox. The first GitHub Actions build will show any compile errors.
- **Not tested in game.** The teleport, the visual effects, the distortion overlay and multiplayer are all untested.
- **Visual limit:** the body does not shatter into separate model pieces. It is hidden and covered with purple and black particles, which is the closest the mod gets without custom rendering.
- **Not the vanilla Enderman mechanic.** The mod does not use the Enderman's own teleport code.
