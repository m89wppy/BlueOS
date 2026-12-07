# Installing BlueOS 1.0 on Redmi Note 8 / 8T

**English** | [Русский](INSTALL-RedmiNote8.ru.md)

This guide covers the unified BlueOS 1.0 build for **Xiaomi Redmi Note 8 (`ginkgo`)** and **Xiaomi Redmi Note 8T (`willow`, with NFC)** from the [BlueOS 1.0 Redmi Note 8 / 8T release](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-ginkgo). Google Play is included.

## Read before you start
- **No warranty.** Flashing an unofficial ROM is at your own risk. Report BlueOS bugs here in Issues, not to LineageOS.
- **Everything on the phone will be erased** when unlocking the bootloader and formatting data. Back up photos, chats, and 2FA codes beforehand.
- **Keep the bootloader unlocked** while BlueOS is installed; locking it will prevent the phone from booting.
- **No Blue Archive game files are included.** You can import character files directly on the phone: Wallpaper & style → Character → Character files ([ASSETS.md](../ASSETS.md)).

## What to download
| File | Purpose |
| --- | --- |
| `BlueOS-1.0-ginkgo-20261203.zip` | ROM package (do not extract) |
| `recovery.img` | BlueOS recovery |
| `dtbo.img`, `vbmeta.img` | Optional standalone copies (also flashed automatically by the OTA) |
| `SHA256SUMS` | Checksums to verify downloads |

Verify before flashing: Windows PowerShell `Get-FileHash .\BlueOS-1.0-ginkgo-20261203.zip`, Linux/macOS `sha256sum -c SHA256SUMS`.

## Before installing
- Make sure your phone is running the latest stock **Android 11** MIUI firmware for your exact model (`willow` for Redmi Note 8T, `ginkgo` for Redmi Note 8) and region. See the [LineageOS Redmi Note 8 / 8T guide](https://wiki.lineageos.org/devices/ginkgo/install/variant2/) if you need to update firmware first.
- Unlock the bootloader and install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` and `fastboot`).

## Clean install
1. Boot into Fastboot (Power + Volume Down), connect USB, and run `fastboot getvar product`. Continue only if it returns `ginkgo` or `willow`.
2. Flash BlueOS recovery:
   ```sh
   fastboot flash recovery recovery.img
   ```
3. Boot straight into Recovery: hold Power + Volume Up, release Power when the MI logo appears, and keep holding Volume Up until Recovery opens.
4. In Recovery, choose **Factory reset → Format data / factory reset** and confirm.
5. Choose **Apply update → Apply from ADB**, then run on your computer:
   ```sh
   adb sideload BlueOS-1.0-ginkgo-20261203.zip
   ```
   Stopping at 47% or printing "failed to read command" is normal as long as the phone reports install completed.
6. Choose **Reboot system now**. First boot takes a few minutes.

## Updates
Future BlueOS updates for `ginkgo` / `willow` can be installed without wiping data via BlueOS recovery → **Apply update → Apply from ADB** → `adb sideload <new zip>`.

## Going back to stock
Flash the official MIUI fastboot ROM for your model (`ginkgo` or `willow`) and region using Mi Flash Tool. Only relock the bootloader after stock MIUI is restored.
