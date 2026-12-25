# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [2.5.1] - 2026-12-25

### Added

- A Discord link in Mod Menu, which also shows in the mod's settings with OneConfig 1.13.0 or newer.

### Changed

- The Discord button in the Support category now opens the invite directly.

## [2.5.0] - 2026-12-24

### Added

- A Support category in the settings, with links to Discord, the bug tracker, Ko-fi and my other mods, plus a button that copies debug info for bug reports.

## [2.4.1] - 2026-12-20

### Changed

- Now works with Fabric Loader 0.19.5 or newer. Minecraft 26.4 still needs 0.20.1.

## [2.4.0] - 2026-12-18

### Changed

- Now needs OneConfig 1.12.1 or newer.
- The 26.4 build now targets 26.4.1.

### Removed

- Dropped support for Minecraft 1.21.4 to 1.21.10.

## [2.3.5] - 2026-12-16

### Fixed

- On 1.8.9, fullbright no longer starts turned off for people who used BetterGamma on a newer version first. Brightness, fade, the toggle key and notification settings still carry over.
- On 1.8.9, fullbright now stays on when Cera applies a resource pack's custom lightmap.

## [2.3.4] - 2026-12-14

### Changed

- If both PolyFullBright and Gamma Utils left settings behind, the first-launch notification now has a button for each, so you can choose which one to import. You can still import later from the config menu.

## [2.3.3] - 2026-12-12

### Fixed

- Fullbright no longer tints the sky and fog the way night vision does, and the brightness slider works again, with or without shader packs.
- Fixed PolyFullBright settings being imported again on every launch while a OneConfig profile is open.
- On 1.8.9, the default toggle key is now G as intended. It used to be 5, which also selects hotbar slot 5. If you already have a config, rebind it in the OneConfig menu.

## [2.3.2] - 2026-12-11

### Changed

- The Fullbright switch and BetterGamma's mod toggle are now the same setting, so the toggle in the OneConfig mod list, the G key and `/bettergamma toggle` all do the same thing. Fullbright stays on or off as you left it.
- On new installs, BetterGamma starts on in 1.8.9 and off in 1.21 and newer.

## [2.3.1] - 2026-12-11

### Changed

- 1.8.9 now keeps its own settings in `bettergamma-1.8.9.json`, so launchers that share one game folder across versions no longer carry fullbright between 1.8.9 and newer versions. The first time 1.8.9 starts, it copies your current settings over.
- Fullbright starts on by default on 1.8.9. Existing settings aren't changed.

## [2.3.0] - 2026-12-11

### Added

- Imports your settings from PolyFullBright or Gamma Utils the first time it starts, including Gamma Utils' toggle key. You can import again from the config or with `/bettergamma import`.
- Warns you when PolyFullBright or Gamma Utils is installed too, since they fight BetterGamma over your brightness.
- On 1.8.9, placing and breaking blocks stutters much less while fullbright is on. The light catches up when you turn fullbright off. You can turn this off under Performance.

### Changed

- A real night vision effect now takes priority over fullbright's hidden one.
- Does a little less work for every mob each tick.

## [2.2.0] - 2026-12-09

### Added

- Works on Minecraft 26.4, where it needs OneConfig 1.11.2 or newer.

## [2.1.0] - 2026-11-21

### Changed

- Updated to OneConfig 1.9.0, which needs PolyCompose installed.

## [2.0.0] - 2026-11-08

### Added

- Fullbright still never touches your brightness setting. It now also gives you a hidden night vision effect that only your game sees, so shader packs that react to night vision light up too. Servers can't clear it, and it doesn't show up in your effects.
- The fullbright keybind is set in the OneConfig menu, and you can turn notifications for it on or off.
- Added `/bettergamma`, with `toggle` and `brightness <0-1500>`.
- New logo.

### Changed

- BetterGamma now runs on OneConfig and needs it installed. All of its settings are in the OneConfig menu.
- Night vision is no longer a separate toggle. It's part of fullbright.
- Fullbright fades in and out instead of switching instantly, and shader packs that react to night vision fade with it. You can change how long it takes and its easing, or turn it off.
- Settings from older versions move over on first launch. If you had night vision on, fullbright is turned on.
- Supports Minecraft 1.21 to 1.21.1, 1.21.4, 1.21.5, 1.21.8, 1.21.10, 1.21.11 and 26.1 to 26.3 on Fabric, and 1.8.9 on Ornithe.
- BetterGamma is now licensed under AGPL-3.0-or-later.

### Removed

- Dropped support for Minecraft 1.18.2 to 1.20.6.
- The Russian translation has been removed, since BetterGamma no longer has any translatable text.

## [1.1.1] - 2024-06-13

### Added

- Added support for Minecraft 1.21

### Fixed

- Fixed night vision not staying on

## [1.1.0] - 2024-06-04

### Added

- Added support for Minecraft 1.18.2 and 1.19.4 to 1.20.6
- Added a Russian translation

## [1.0.1] - 2023-02-19

### Fixed

- Fixed the toggle keys working while a menu is open

## [1.0.0] - 2023-02-19

### Added

- First release
