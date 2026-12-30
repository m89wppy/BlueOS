# Installing ready-made BlueOS on a Nothing Phone (2a)

**English** | [Русский](INSTALL-NothingPhone2a.ru.md)

This guide and this zip are **only for the Nothing Phone (2a)** (model **A142**, codename `Pacman`), build from the [BlueOS 1.1.1 Nothing Phone (2a) release](https://github.com/m89wppy/BlueOS/releases/tag/v1.1.1-Pacman). Do **not** install it on Nothing Phone (2a) Plus (`PacmanPro`), Phone (1), Phone (2), or CMF devices: it will not boot.

## ⚠️ Read before you start
- **Unofficial fan ROM, no warranty of any kind.** Whatever you do to your phone is at your own risk. This build has been verified on a PC (OTA signature, checksums, AVB images) and verified booting and working on a physical Nothing Phone (2a). Don't report BlueOS bugs to LineageOS — report them here (Issues).
- **Everything on the phone will be erased**: unlocking the bootloader, wiping `super`, and formatting data erase the current OS, apps, and user files. Save your photos, chats, and **two-factor codes** beforehand, and prepare a way to return to stock Nothing OS if needed.
- **The bootloader stays unlocked.** The warning on boot is expected. **Don't lock the bootloader while BlueOS is installed**: the phone will stop booting.
- **Some apps may not work:** tap to pay (Google Wallet), some banking apps, and games that check Play Integrity.
- **Blue-chan (original BlueOS mascot) is built in; Blue Archive files are not included.** You can add Arona/Plana character files right on the phone: Settings → Character files ([ASSETS.md](../ASSETS.md)). Where to get them: [t.me/BlueOSfirmware](https://t.me/BlueOSfirmware) or extract them yourself.
- **Google Play is included** (MindTheGapps) — do not flash separate GApps.

## What to download
| File | What for |
|---|---|
| `BlueOS-1.1.1-Pacman-20261226.zip` | the full A/B OTA package (do not extract it) |
| `boot.img`, `dtbo.img`, `init_boot.img`, `vendor_boot.img` | matched boot images (`vendor_boot.img` includes BlueOS recovery with touch support) |
| `super_empty.img` | clean dynamic partition layout for `fastboot wipe-super` on first install |
| `SHA256SUMS` | checksums to verify downloads before flashing |

Use files from the same release only. Check: Windows (PowerShell) `Get-FileHash -Algorithm SHA256 .\*`, Linux/macOS `sha256sum -c SHA256SUMS`. If any sum does not match, re-download and do not flash.

## Before you start
- Make sure the phone is running official **Nothing OS 5.0 (Android 17, `C5.0` base, kernel 6.18)** before the first install. This build will **not** boot on Android 15/16 (`5.15` kernel) firmware.
- Unlock the bootloader and enable **USB debugging** in Developer options.
- A computer, a USB cable, and [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` and `fastboot`).
- Charge the phone to at least 50 %.

## 1. First (clean) install
1. Connect the phone to your PC and reboot to Fastboot (Bootloader):
   ```
   adb reboot bootloader
   ```
   *(Or power off the phone and hold Power + Volume Down.)*
2. Verify connection and device codename:
   ```
   fastboot getvar product
   ```
   Continue **only** if it prints `Pacman`.
3. Flash the matched boot images and reset the `super` dynamic partition layout (erases the current system partitions):
   ```
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash init_boot init_boot.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot wipe-super super_empty.img
   ```
4. Reboot to Recovery:
   ```
   fastboot reboot recovery
   ```
   *(If it reboots normally instead, re-enter Fastboot, pick **Recovery mode** with volume keys, and press Power.)*
5. In Recovery, select **Factory reset → Format data / factory reset**.
6. Select **Apply update → Apply from ADB**, then sideload BlueOS from your PC:
   ```
   adb sideload BlueOS-1.1.1-Pacman-20261226.zip
   ```
   *(Progress on PC may stop around `47%` with `Total xfer: 1.00x` — that is normal; confirm completion on the phone screen.)*
7. Select **Reboot system now**.

## Updating from an earlier BlueOS build (C5.0 / 6.18 base)
No data wipe or Fastboot flashing is needed (still back up important data):
- **On the phone:** Settings → System → System updates (OTA or **⋮ → Local update**), or
- **Via Recovery:** `adb reboot recovery` → **Apply update → Apply from ADB** → `adb sideload BlueOS-1.1.1-Pacman-20261226.zip` → **Reboot system now**.

## After installation
Check calls, mobile data (4G/5G), Wi-Fi, hotspot, Bluetooth, GPS, NFC, cameras, fingerprint sensor, display, audio, charging, and Glyph lights. Character files (Arona/Plana models, voices, lobbies) are imported separately via **Settings → Character files**.

BlueOS by [m89wppy](https://github.com/m89wppy/BlueOS). [Telegram channel](https://t.me/BlueOSfirmware)
