> **Important (size > 2 GB):** due to the GitHub Releases 2 GiB per-file limit, `BlueOS-1.0-zeus-20261204.zip` is split into two parts, `.001` and `.002`. Before flashing, download both parts into the same folder and join them without extracting:
> - **Windows (CMD):** `copy /b BlueOS-1.0-zeus-20261204.zip.001+BlueOS-1.0-zeus-20261204.zip.002 BlueOS-1.0-zeus-20261204.zip`
> - **Linux / macOS:** `cat BlueOS-1.0-zeus-20261204.zip.001 BlueOS-1.0-zeus-20261204.zip.002 > BlueOS-1.0-zeus-20261204.zip`
> - **7-Zip:** select `.001` → *File → Combine files...*
> After combining, verify the SHA-256 of `BlueOS-1.0-zeus-20261204.zip` against `SHA256SUMS`.

# BlueOS 1.0 for Xiaomi 12 Pro (zeus)

**English** | [Русский](INSTALL-Xiaomi12Pro.ru.md)

This is an Android 17 (LineageOS 24.0) test build for **Xiaomi 12 Pro (`zeus`, models 2201122G / 2201122C, Snapdragon 8 Gen 1)**. The [BlueOS 1.0 Xiaomi 12 Pro release](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-zeus) includes the ROM zip and partition images extracted from the same build. Google Play is already included. Booting and hardware functionality still need to be verified on the device.

## Before installing

- Back up your user data. Unlocking the bootloader and formatting erase your data.
- Make sure your phone is running stock HyperOS firmware on **Android 15** (LineageOS requirement for `zeus`). [LineageOS guide for Xiaomi 12 Pro](https://wiki.lineageos.org/devices/zeus/install/)
- Install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) and verify the SHA-256 checksums of the downloaded files against `SHA256SUMS`.

## Clean install

1. On a phone with an unlocked bootloader, boot into Fastboot using Power + Volume Down. Connect via USB and run `fastboot getvar product`. Continue only if the output is `zeus`.
2. Flash the base images and Recovery:
   ```
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot flash recovery recovery.img
   ```
3. Reboot into Recovery: `fastboot reboot recovery` (or hold Power + Volume Up until the MI logo appears).
4. In Recovery, select **Factory reset → Format data / factory reset**. This step erases apps and user files.
5. Select **Apply update → Apply from ADB** and run `adb sideload BlueOS-1.0-zeus-20261204.zip`. Wait for installation to finish in Recovery, then select **Reboot system now**.

On first boot, test calls and mobile data (4G/5G), Wi-Fi, Bluetooth, NFC, cameras, in-display fingerprint scanner, 120 Hz display, audio and charging.

BlueOS by m89wppy. [Project source code](https://github.com/m89wppy/BlueOS)
