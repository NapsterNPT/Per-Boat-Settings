# Per Boat Settings

A client-side Fabric mod for Minecraft 1.21.4 that automatically applies a custom settings profile whenever you ride a boat, then restores your original settings the moment you dismount.

---

## Features

- Detects boat mounting and dismounting every tick — zero delay.
- Saves and restores settings **in memory only**. Your `options.txt` and Sodium config files are never modified during a boat ride, so a game crash always leaves your settings intact.
- One keybind to snapshot your current settings as the boat profile — no config editing required.
- Fully optional Sodium and Sodium Extra support. The mod works fine without either.

### Settings covered

| Layer | What is managed |
|---|---|
| **Vanilla** | FOV, camera perspective (1st / 3rd person), mouse sensitivity, render distance, simulation distance, entity distance scaling, brightness, smooth camera, view bobbing, cloud rendering, graphics mode, particles, mipmap levels, ambient occlusion, entity shadows |
| **Sodium 0.6+** | Weather quality, leaves quality, vignette, chunk builder threads, defer chunk updates, animate-only-visible-textures, entity culling, fog occlusion, block face culling, translucency sorting |
| **Sodium Extra 0.6+** | All animation toggles (water, lava, fire, portal, block, sculk sensor), particle toggles (rain splash, block break), detail toggles (sky, sun, moon, stars, rain/snow, biome colors), render toggles (fog distance, light updates, item frames, armor stands, paintings, pistons, beacon beams, enchanting table book, name tags), HUD toggles (FPS counter, coordinates, toasts, cloud height and distance) |

---

## Requirements

| Dependency | Version |
|---|---|
| Minecraft | 1.21.4 |
| Fabric Loader | ≥ 0.19.3 |
| Fabric API | 0.119.4+1.21.4 or newer |
| Sodium *(optional)* | 0.6.x for 1.21.4 |
| Sodium Extra *(optional)* | 0.6.x for 1.21.4 |

---

## How to use

### First-time setup

1. Launch the game and load into a world.
2. Open **Options → Controls → Key Binds** and scroll to the **"Per Boat Settings"** category.
3. Assign a key to **"Save Boat Settings"** (it is unbound by default).

### Saving your boat profile

1. Configure your game exactly how you want it to look while on a boat — change your FOV, switch to third-person, adjust sensitivity, tweak Sodium settings, whatever you like.
2. Get on a boat (or stay on one you are already riding).
3. Press your assigned **Save Boat Settings** key.
4. A chat message confirms the snapshot was saved.

That's it. The profile is written to:
```
<game directory>/config/perboatsettings/boat-profile.json
```

### Normal gameplay

- **Mount a boat** → the mod instantly applies your saved profile.
- **Dismount** → your original settings are restored automatically.

You can update the profile at any time by tweaking your settings and pressing the save key again.

---

## Known limitations

- Some Sodium performance settings (e.g. block face culling) carry an internal `REQUIRES_RENDERER_RELOAD` flag. Changing them in-memory mid-session will not produce a visual difference until the renderer reloads. The values are still captured and restored correctly.
- Settings are restored on dismount within the same game session. If you quit to the main menu and re-join, the boat profile will be re-applied on your next boat ride and your settings will be restored on dismount as usual.

---

## License

Copyright (c) 2026 NapsterNPT. Licensed under the **GNU General Public License v3.0 or later** (GPL-3.0-or-later).
See the [LICENSE](LICENSE) file for the full text.
