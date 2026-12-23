# Install BlueOS 1.1 on OnePlus 15 (untested)

**English** | [Русский](INSTALL-OnePlus15.ru.md)

> **Untested on hardware:** This build passed offline checks on a PC (signed A/B OTA, payload signature, SHA-256 checksums, AVB images), but **first boot and hardware have NOT been tested on a physical OnePlus 15 yet**. Flash at your own risk and back up all data first.

Targets **OnePlus 15** (`infiniti`): models `CPH2745`, `CPH2747`, `CPH2749`, and `PLK110`. Google Play (MindTheGapps) and all 40 `CPH2745_17.0.1.201(EX01)` firmware partitions are included.

## Split ZIP (> 2 GiB)

Because GitHub Releases caps single assets at 2 GiB, `BlueOS-1.1-infiniti-20261219.zip` is split into `.001` and `.002`. Download both parts into the same folder and combine them **without extracting**:

- **Windows (CMD):** `copy /b BlueOS-1.1-infiniti-20261219.zip.001+BlueOS-1.1-infiniti-20261219.zip.002 BlueOS-1.1-infiniti-20261219.zip`
- **Linux / macOS:** `cat BlueOS-1.1-infiniti-20261219.zip.001 BlueOS-1.1-infiniti-20261219.zip.002 > BlueOS-1.1-infiniti-20261219.zip`
- **7-Zip:** select `.001` → *File → Combine files...*

Verify the reassembled ZIP and all `.img` files against `SHA256SUMS`.

## Before you start

1. **Back up your data.** Unlocking the bootloader and formatting erase everything.
2. Official **OxygenOS / ColorOS (Android 17)** firmware must be installed first. For the Chinese model (`PLK110`), OnePlus unlock permission is required — see the [LineageOS Wiki for infiniti](https://wiki.lineageos.org/devices/infiniti/install/).
3. Install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (and OnePlus / [Google USB Driver](https://developer.android.com/studio/run/win-usb) on Windows).

## Clean installation

1. **Unlock the bootloader** (skip if already unlocked): enable **OEM unlocking** and **USB debugging** in Developer options, reboot to bootloader (`adb reboot bootloader`), run `fastboot flashing unlock`, and confirm on the phone.
2. **Flash BlueOS Recovery:** in Fastboot (**Volume Up + Volume Down + Power**), run in order:
   ```sh
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash init_boot init_boot.img
   fastboot flash vbmeta vbmeta.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot reboot bootloader
   fastboot flash recovery recovery.img
   ```
   Select **Recovery mode** with the volume buttons and confirm with Power.
3. **Format data & sideload BlueOS:**
   - In Recovery: **Factory reset → Format data / factory reset** → confirm.
   - Go back → **Apply update → Apply from ADB**, then run:
     ```sh
     adb sideload BlueOS-1.1-infiniti-20261219.zip
     ```
   - Progress on the PC may pause at **47%** — follow `Step 1/2` and `Step 2/2` on the phone. Decline any prompt to reboot for extra add-ons (Google Play is built in).
   - Select **Reboot system now**. Please report results in [Issues](https://github.com/m89wppy/BlueOS/issues).

> **Root note:** OnePlus 15 uses `init_boot.img` (or GKI `boot.img` depending on root method; both are included).

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
