<p align="center">
  <img src="banner.png" alt="FrostBackportLib Banner" width="760"/>
</p>

# ❄️ FrostBackportLib

[![CurseForge](https://img.shields.io/badge/CurseForge-FrostBackportLib-F16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/frostbackportlib)
[![Modrinth](https://img.shields.io/badge/Modrinth-FrostBackportLib-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/frostbackportlib)
[![Loader](https://img.shields.io/badge/Loader-Forge-222222?style=for-the-badge)](#supported-versions)

**FrostBackportLib** (`frostbackport`) is the lightweight shared library powering the **FrostBackport Ecosystem** of modular Minecraft backport mods. It enables **automatic cross-version interoperability** between backport mods and 3rd-party mods — while keeping worlds 100% safe when adding or removing companion mods.

---

## 📦 Supported Versions

| Minecraft | Latest Version | Loader | Java | Status |
| :--- | :---: | :--- | :---: | :---: |
| **1.20.1** | `1.0.1` | Forge 47.x (rec. `47.3.0`) | 17 | ✅ Supported |
| **1.19.2** | `1.0.1` | Forge 43.x (rec. `43.5.0`) | 17 | ✅ Supported |
| **1.18.2** | `1.0.1` | Forge 40.x (rec. `40.2.0`) | 17 | ✅ Supported |
| **1.16.5** | `1.0.1` | Forge 36.x (rec. `36.2.39`) | 8 | ✅ Supported |
| **1.12.2** | `1.0.1` | Forge 14.23.5 (rec. `2860`) | 8 | ✅ Supported |
| **1.7.10** | `1.0.1` | Forge 10.13.4 (rec. `1614`) | 8 | ✅ Supported |

---

## ⚙️ Core Capabilities

- **Cross-Version Canonical Tags & OreDictionary** (`#backport:`, `#forge:`, OreDict in 1.12.2) — Automatically detects Copper, Amethyst, Tuff, Deepslate, Moss, Sculk Sensors, Pottery Sherds, and Armor Trim Templates across vanilla, FrostBackport mods, and 3rd-party mods.
- **World-Safe Feature & Recipe Gating** — `frostbackport:tag_present` (with automatic fallback support) and `frostbackport:feature_enabled` toggle recipes and Creative visibility without ever removing registered block/item IDs.
- **Shared Content APIs** — `ArmorTrimApi`, namespaced `WoodTypeApi`, `BackportCapabilities`, and `CreativeVisibilityHelper`.
- **Unified Modpack Config** — `config/frostbackport-common.toml` (`config/frostbackport.cfg` in 1.12.2) to toggle synergies, fallback recipes, or individual features by ID.

---

## 🔗 FrostBackport Ecosystem

| Mod | Backports | Repository |
| :--- | :--- | :--- |
| **FrostBackportLib** *(this repo)* | Shared APIs, tags & config | [FrostBreker/FrostBackportLib](https://github.com/FrostBreker/FrostBackportLib) |
| **OneTwentyOneBackport** | Minecraft 1.21 *Tricky Trials* | [FrostBreker/OneTwentyOneBackport](https://github.com/FrostBreker/OneTwentyOneBackport) |
| **OneTwentyBackport** | Minecraft 1.20 *Trails & Tales* | [FrostBreker/OneTwentyBackport](https://github.com/FrostBreker/OneTwentyBackport) |
| **CavesAndCliffsBackport** | Minecraft 1.17 & 1.18 *Caves & Cliffs* | [FrostBreker/CavesAndCliffsBackport](https://github.com/FrostBreker/CavesAndCliffsBackport) |
| **NetherUpdate** | Minecraft 1.16 *Nether Update* | [FrostBreker/NetherUpdate-Backport-Mod](https://github.com/FrostBreker/NetherUpdate-Backport-Mod) |

---

## 🛠️ Building from Source

```bash
# Multi-module build (1.20.1, 1.19.2, 1.18.2, 1.16.5) — requires JDK 17 (plus JDK 8 toolchain for 1.16.5)
./gradlew build publishToMavenLocal

# Standalone 1.12.2 build — requires JDK 8 toolchain
cd 1.12.2-forge && ./gradlew build publishToMavenLocal

# Standalone 1.7.10 build (RetroFuturaGradle) — requires JDK 8 toolchain
cd 1.7.10-forge && ./gradlew build publishToMavenLocal
```

---

## 📄 License

All Rights Reserved — © 2026 **FrostBreker**. See [LICENSE](LICENSE) for details.
