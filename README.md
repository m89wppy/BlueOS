# BlueOS

**English** | [Русский](README.ru.md) · [Website](https://m89wppy.github.io/BlueOS/)

BlueOS is a fan-made Android ROM inspired by **Blue Archive**, based on **LineageOS 24.0 (Android 17)**.
It is developed on the **Google Pixel 6a**. BlueOS 1.0 includes Google Play.

Find news, release announcements, and character files in the [BlueOS Telegram channel](https://t.me/BlueOSfirmware).

## Download BlueOS

| Device | Latest build | Instructions |
| --- | --- | --- |
| **Google Pixel 6a** (`bluejay`) | [1.0](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-bluejay) | [Install](INSTALL.md) |
| **Google Pixel 6** (`oriole`) | [1.0](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-oriole) | [Install](INSTALL-Pixel6.md) |
| **Samsung Galaxy S20 FE Snapdragon** (`r8q`) | [1.0](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-r8q) | [Install](INSTALL-S20FE.md) |
| **Xiaomi Redmi Note 8 / 8T** (`ginkgo`, `willow`) | [1.0](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-ginkgo) | [Install](INSTALL-RedmiNote8.md) |
| **Xiaomi 12 Pro** (`zeus`) | [1.0](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-zeus) | [Install](INSTALL-Xiaomi12Pro.md) |
| **TrebleDroid GSI** (`arm64_bvN4`) | [1.0](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-gsi-treble) | [DSU guide](GSI.md) |
| **POCO X3 Pro** (`vayu`, `bhima`) | [0.9.0](https://github.com/m89wppy/BlueOS/releases/tag/v0.9.0-vayu) | [Install](INSTALL-POCOX3Pro.md) |
| **Xiaomi Mi 9 Transparent Edition** (`cepheus`) | [0.9.0](https://github.com/m89wppy/BlueOS/releases/tag/v0.9.0-cepheus) | [Install](INSTALL-Mi9.md) |
| **OnePlus 9 Pro** (`lemonadep`) | [0.9.0](https://github.com/m89wppy/BlueOS/releases/tag/v0.9.0-lemonadep) | [Install](INSTALL-OnePlus9Pro.md) |
| **Google Pixel 6 Pro** (`raven`) | [0.8.1](https://github.com/m89wppy/BlueOS/releases/tag/v0.8.1-raven) | [Install](INSTALL-Pixel6Pro.md) |

GSI compatibility varies by device.
Follow the guide for your model and back up your data before installing. Unlocking the bootloader and formatting erase user data.

## BlueOS 1.0 changelog

BlueOS 1.0 adds Dynamic Island, floating windows, 3D chibis, and voice conversations with Arona and Plana.

<details>
<summary>Full changelog</summary>

### Dynamic Island

- **Five activity sources:** music, timers, stopwatch, screen recording, and calls in a compact capsule around the camera cutout. Switch between activities by swiping, tapping the secondary icon, or using tabs in the expanded card.
- **Expanded controls:** control playback, pause/resume a timer or add a minute, control the stopwatch, stop screen recording, or handle active calls.
- **Appearance:** widget style, OLED black, manual or dynamic styling, album-art colors with six music visualizer styles, and smooth cutout animations.
- **Screen behavior:** configurable lock screen visibility, three notification shade and Quick Settings modes, landscape handling, auto-hide, and Lobby visibility. Turns off on AOD and hides duplicate system chips.
- **Quick hide:** dismiss with the close button, long press, swipe up, or double tap while activities keep running. Tap the camera area to bring it back.

### Gestures, windows and home screen

- **App sidebar:** place the handle on either edge. Tap an app to open full screen, or hold/drag toward the center to open it in a floating window, with customizable pinned apps and styling.
- **Floating windows:** launch from Recents or the sidebar to move, resize, minimize, maximize, or close apps.
- **Held Back fan menu:** hold the Back gesture for three customizable shortcuts (flashlight, screenshot, floating window, sidebar, Home, notes); a short swipe still goes back.
- **Resizable folders and icons:** resize folders and icons on the home screen (or reset to 1×1), launch apps directly from large folders, choose smooth or system app transitions, and enjoy fixes for folder animations and themed icons.
- **Multi-select for icons:** select multiple or all home screen items to move, distribute, remove, or uninstall together.
- **Visual polish:** custom icon corner radius, separate blur and outline controls for icons and folders, optional widget styling for context menus and volume panels, and BlueOS widgets grouped under the BlueOS logo (the old Gifts widget was removed).

### Settings, wallpaper and colors

- **BlueOS hub in Settings:** all BlueOS options grouped by category with descriptions and system search support.
- **Three live previews in Wallpaper & style:** preview the Lobby, lock screen, and home screen with active clocks, characters, chibis, weather, visualizers, and Dynamic Island.
- **Shared widget colors:** apply background and accent colors across widget-styled surfaces, tune clock hours/minutes/halo separately, and let the island, sidebar, and fan menu adapt to screen colors.
- **Weather and jelly editor:** set separate colors for clouds/fog, sun rays, rain, and snow (or keep automatic colors); region deletion in the wallpaper jelly editor now sits next to the preview.
- **Settings backup:** export and import BlueOS settings as JSON (wallpapers and character files are imported separately).

### Arona, Plana, chibis and boot animation

- **Character volume and battery reactions:** follow the ringer or set an independent character volume (works even in silent mode), plus reactions when charging starts, reaches 100%, or drops to 15%.
- **Redesigned pickers:** Material 3 Expressive selectors for characters, chibis, and Lobbies with search, sorting, voice/music tags, bulk or single import/removal, and automatic boot-ending detection.
- **3D chibi improvements:** normalized model scale and ground contact, fixed missing textures/parts and glitched clips, per-page speech bubbles, and support for standing on large folders.
- **Full-color boot endings:** keep the stock boot ending or import a full-color Arona or Plana ending ZIP.
- **Biometrics:** restored the system fingerprint icon (experimental Halo and Tab icons were removed). Face unlock opens Android's built-in setup on supported hardware (not available on Pixel 6a).

### Voice assistant

- **Conversations with Arona and Plana:** talk by voice or text with selectable voices, speaking styles, facial expressions, and lip sync. Local Russian wake phrases (**"Окей, Арона"** / **"Окей, Плана"**) work on the unlocked home screen with hands-free follow-ups.
- **Flexible providers:** ElevenLabs for speech recognition and TTS; DeepSeek, Lebrel, AgentRouter, OpenCode Go, or any custom compatible API for chat; built-in search, SearXNG, Tavily, and Brave Search.
- **Device and media commands:** alarms, timers, stopwatch, media playback and sleep timer, app launching, brightness, volume, flashlight, Do Not Disturb, and phone/Bluetooth earbud battery checks.
- **Productivity and routines:** calendar events, time/location reminders, text notes, PDF search in Downloads, confirmed calls, SMS/Telegram drafts, screen-text explanation, link/event extraction, and saved multi-step routines.

### System updates and performance

- **Restyled System Update:** BlueOS styling with Arona and Plana status lines, and a clear "no updates available" state instead of a server error on devices without an OTA feed.
- **Rendering and memory optimizations:** reduced redundant redraws and per-frame work across Dynamic Island, blur, weather, visualizers, widgets, and the 3D chibi engine, with fixed resource cleanup.

</details>

## Screenshots

<table>
<tr>
<td align="center" width="33%"><img src="docs/screenshots/home-chibi.jpg" alt="3D chibi and widgets"><br><sub>3D chibi and widgets</sub></td>
<td align="center" width="33%"><img src="docs/screenshots/lobby.jpg" alt="Lock-screen lobby"><br><sub>Lock-screen lobby</sub></td>
<td align="center" width="33%"><img src="docs/screenshots/lock-moe.jpg" alt="Moe clock"><br><sub>Moe clock</sub></td>
</tr>
</table>

<sub>Captured on a Pixel 6a. Characters, scenes, and custom wallpapers were added separately.</sub>

## Character files

Blue Archive models, voices, music, and other game files are excluded from the source and builds. Import your own files on the phone through **Wallpaper & style → Character → Add character files**. [Import guide](ASSETS.md)

BlueOS is an unofficial fan project and is unaffiliated with Nexon, Yostar, or NEXON Games.

## Source and documentation

- [BlueOS 1.0 source](https://github.com/m89wppy/BlueOS/tree/v1.0-bluejay)
- [Build BlueOS](BUILDING.md) and [port it to another device](PORTING.md)
- [Build guide for AI coding agents](AGENTS.md)
- [Acknowledgements](THANKS.md)

## What's inside
- `config/blueos.mk` — everything that hooks BlueOS into the build (one line in `vendor/extra/product.mk`).
- `patches/<project>/*.patch` — changes to LineageOS/AOSP code: SystemUI, the launcher, Wallpaper & style,
  Settings, Clock, Calendar, Gallery, recovery. They apply automatically on `source build/envsetup.sh`.
- `libs/arona` — the shared library: BlueOS settings, color roles, phone motion, weather, characters.
- `overlay/` — resources over the stock ones (names, default values).
- `fonts/`, `media/` (logo, boot animations), `sepolicy/`.
- `tools/` — the scripts that made the logo, animations, fonts, and Moe clocks.

## Licenses
- **If you take something from BlueOS, credit the author.** BlueOS's own code and media are © 2026 m89wppy: the
  patches, `libs`, `tools`, `config`, `overlay`, logo, boot animations, and original sounds. They are under the
  Apache License 2.0 with one added condition ([LICENSE](LICENSE)).
  - The condition applies when you distribute BlueOS or work based on it: a ROM, GSI, port or fork, or code, patches,
    or media from here.
  - Keep the [NOTICE](NOTICE) file.
  - Say in your project's description, release notes, or README that it is based on BlueOS by m89wppy, with a link to
    [github.com/m89wppy/BlueOS](https://github.com/m89wppy/BlueOS).
  - Distribution without that is not licensed, and the author may ask for it to be taken down.
  - Installing and using BlueOS on your own phone requires nothing at all.
- The LineageOS/AOSP code that the patches change keeps its own license (Apache License 2.0).
- The fonts in `fonts/` are under the SIL Open Font License (`OFL.txt` files next to them).
- The Moe clock digits come from [Moe-Counter](https://github.com/journey-ad/Moe-Counter), MIT
  (`media/moe/src/LICENSE-Moe-Counter`).
- `prebuilts/spine` — [Spine Runtimes](https://esotericsoftware.com/spine-runtimes-license) by Esoteric Software.
  Under their license, anyone using the Spine runtime needs their own Spine Editor license. More in
  [NOTICE.md](NOTICE.md).
