# Installing BlueOS 1.0 on Xiaomi 12 Pro

**English** | [Русский](INSTALL-Xiaomi12Pro.ru.md)

This guide covers BlueOS 1.0 for **Xiaomi 12 Pro (`zeus`, models 2201122G / 2201122C, Snapdragon 8 Gen 1)** from the [BlueOS 1.0 Xiaomi 12 Pro release](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-zeus). Google Play is included.

> **Split ZIP (> 2 GiB):** Because GitHub Releases caps single files at 2 GiB, `BlueOS-1.0-zeus-20261204.zip` is split into `.001` and `.002`. Download both parts into the same folder and combine them without extracting:
> - **Windows (CMD):** `copy /b BlueOS-1.0-zeus-20261204.zip.001+BlueOS-1.0-zeus-20261204.zip.002 BlueOS-1.0-zeus-20261204.zip`
> - **Linux / macOS:** `cat BlueOS-1.0-zeus-20261204.zip.001 BlueOS-1.0-zeus-20261204.zip.002 > BlueOS-1.0-zeus-20261204.zip`
> - **7-Zip:** select `.001` → *File → Combine files...*
>
> Verify the combined `BlueOS-1.0-zeus-20261204.zip` against `SHA256SUMS`.

## Read before you start
- **No warranty.** Flashing an unofficial ROM is at your own risk. Report BlueOS bugs here in Issues, not to LineageOS.
- **Everything on the phone will be erased** when unlocking the bootloader and formatting data. Back up photos, chats, and 2FA codes beforehand.
- **Keep the bootloader unlocked** while BlueOS is installed; locking it will prevent the phone from booting.
- **No Blue Archive game files are included.** You can import character files directly on the phone: Wallpaper & style → Character → Character files ([ASSETS.md](../ASSETS.md)).

## What to download
| File | Purpose |
| --- | --- |
| `BlueOS-1.0-zeus-20261204.zip.001` + `.002` | ROM package (combine into one `.zip`, do not extract) |
| `boot.img`, `dtbo.img`, `vendor_boot.img`, `recovery.img` | Base partitions and BlueOS recovery for first install |
| `SHA256SUMS` | Checksums to verify downloads |

## Before installing
- Make sure your phone is running stock HyperOS firmware on **Android 15** (required by LineageOS for `zeus`). See the [LineageOS Xiaomi 12 Pro guide](https://wiki.lineageos.org/devices/zeus/install/).
- Unlock the bootloader and install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` and `fastboot`).

## Clean install
1. Boot into Fastboot (Power + Volume Down), connect USB, and run `fastboot getvar product`. Continue only if it returns `zeus`.
2. Flash the base images and recovery:
   ```sh
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot flash recovery recovery.img
   ```
3. Reboot into Recovery: `fastboot reboot recovery` (or hold Power + Volume Up until the MI logo appears).
4. In Recovery, choose **Factory reset → Format data / factory reset** and confirm.
5. Choose **Apply update → Apply from ADB**, then run on your computer:
   ```sh
   adb sideload BlueOS-1.0-zeus-20261204.zip
   ```
   Stopping at 47% or printing "failed to read command" is normal as long as the phone reports install completed.
6. Choose **Reboot system now**. First boot takes a few minutes.

## Updates
Future BlueOS updates for `zeus` can be installed without wiping data via BlueOS recovery → **Apply update → Apply from ADB** → `adb sideload <new zip>`.

## Going back to stock
Flash the official HyperOS fastboot ROM for `zeus` and your region using Mi Flash Tool. Only relock the bootloader after stock HyperOS is restored.
