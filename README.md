![example](https://github.com/user-attachments/assets/4b644ee7-1685-435d-bdee-b18cf5cb2ca8)

<a href="https://neoforged.net/"><img alt="neoforge" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/neoforge_vector.svg"></a>
<a href="https://files.minecraftforge.net/"><img alt="forge" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/forge_vector.svg"></a>
<a href="https://fabricmc.net/"><img alt="fabric" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/fabric_vector.svg"></a>
<a href="https://github.com/hikoma0000/Realistic-Nametag/issues"><img alt="issues-and-suggestions-on-github" src="https://raw.githubusercontent.com/hikoma0000/MinecraftBadges/e83b7ab154dab909ec85e99091282b02bff3bff3/github/issues_and_suggestions_on_github.svg"></a>

---

## Features
- Name tags will no longer render through opaque blocks and objects.

- Name tags remain visible through glass, stained glass, water and other see-through blocks, tinted just like the player behind them.

- If a name tag is partially obstructed, only the visible part will be drawn.

- If this mod is installed on the server, clients must also have it installed to join. This ensures fairness.
  - Clients without the mod, or with an incompatible version, are disconnected with a message showing the required version.
  - Clients with the mod can still join servers that don't have it.

---

## Supported Versions
| Minecraft | Loader |
|---|---|
| 26.3 | NeoForge, Fabric |
| 26.2 | NeoForge, Fabric |
| 26.1 - 26.1.2 | NeoForge, Fabric |
| 1.21.11 | NeoForge, Fabric |
| 1.21.9 - 1.21.10 | NeoForge, Fabric |
| 1.21.6 - 1.21.8 | NeoForge, Fabric |
| 1.21.5 | NeoForge, Fabric |
| 1.21.2 - 1.21.4 | NeoForge, Fabric |
| 1.21 - 1.21.1 | NeoForge, Fabric |
| 1.20.6 | NeoForge, Fabric |
| 1.20.5 | Fabric |
| 1.20.4 | NeoForge, Fabric |
| 1.20.2 - 1.20.3 | Fabric |
| 1.20 - 1.20.1 | Forge, Fabric |
| 1.19.3 - 1.19.4 | Forge, Fabric |
| 1.19 - 1.19.2 | Forge, Fabric |
| 1.18.2 | Forge, Fabric |
| 1.16.5 | Forge |

---

## Configuration
Settings can be changed in `realisticnametag-server.toml`.
Settings on the server are applied to every client that joins it.

- **`disableMOD`**: Set to `true` to completely disable the mod's features. (Default: `false`)

- **`disableInSpectator`**: Set this to `false` if you want the mod's effects to remain active while in spectator mode. (Default: `true`)

---

## Compatibility
Tested with the following mods:
- **Simple Voice Chat**
- **Essential Mod** (Forge, NeoForge)
- **Figura**

---

## Known Issues
- Currently, there is an incompatibility with the `namepain` mod. A solution is being investigated.
- Problems may occur with shaders or other rendering mods. If you run into one, please report it on [GitHub Issues](https://github.com/hikoma0000/Realistic-Nametag/issues).

---

## Credits
- [BluSpring](https://github.com/BluSpring)
  - Improved mixin compatibility

---

## My Mods

<a href="https://www.curseforge.com/minecraft/mc-mods/advancement-trophies-reforged" rel="nofollow"><img src="https://github.com/hikoma0000/Advancement-Trophies-Reforged/blob/gallery/data/logo.png?raw=true" alt="" width="150" height="150"></a> <a href="https://www.curseforge.com/minecraft/mc-mods/inspectability-reforged" rel="nofollow"><img src="https://github.com/hikoma0000/Inspectability-Reforged/blob/gallery/logo.png?raw=true" alt="" width="150" height="150"></a>