# Install BlueOS 1.1 on Samsung Galaxy S10+

**English** | [Русский](INSTALL-GalaxyS10Plus.ru.md)

This build targets the **Samsung Galaxy S10+ (Exynos 9820)** — models `SM-G975F`, `SM-G975F/DS`, and `SM-G975N` (codename `beyond2lte`). Google Play (MindTheGapps) is included.

> **Samsung IMS limitation:** As on most Samsung devices running LineageOS, VoLTE and VoWiFi are not guaranteed to work (`ims` limitation in LineageOS docs). Mobile data (4G LTE) and voice calls over 2G/3G work normally.

## Before you start

1. **Back up your data** (photos, contacts, chats, 2FA codes). Unlocking the bootloader and formatting in Recovery erase everything on the phone.
2. **Check the exact model and stock firmware:**
   - Only **Exynos 9820 Galaxy S10+** (`SM-G975F`, `SM-G975F/DS`, `SM-G975N`). **Not compatible** with Snapdragon models (`SM-G975U/U1/W/0`), S10e (`beyond0lte`), S10 (`beyond1lte`), or S10 5G (`beyondx`).
   - Make sure stock **Android 12 (One UI 4.1)** firmware is installed. The OTA package also ships Samsung firmware images (`ships_fw`) and updates them automatically without downgrading the bootloader.
3. Charge the phone to at least 50%.
4. Prepare tools on your PC:
   - [samloader-rs](https://github.com/topjohnwu/samloader-rs/releases/latest) (flashes `recovery.img` directly in Download Mode without Odin).
   - [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (for `adb sideload`).
   - On Windows, install the [Samsung USB Driver](https://developer.samsung.com/android-usb-driver).
   - Download `BlueOS-1.1-beyond2lte-20261220.zip`, `recovery.img`, `boot.img`, `dtb.img`, `dtbo.img`, `vbmeta.img`, and `SHA256SUMS` from the [same release](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-beyond2lte) and verify them against `SHA256SUMS`.

## Clean installation

1. **Unlock the bootloader** (skip if already unlocked):
   - Connect to Wi-Fi, enable **Developer options** (tap **Build number** 7 times), and turn on **OEM unlocking**.
   - Power off, hold **Volume Down + Bixby**, and plug in the USB cable to enter **Download Mode**. Long-press **Volume Up** to unlock and confirm.
   - Complete the factory reset, reconnect Wi-Fi, re-enable **Developer options**, and verify **OEM unlocking** is enabled.
2. **Flash BlueOS Recovery:**
   - Enter **Download Mode** (**Volume Down + Bixby** + USB cable, short-press **Volume Up**).
   - Run:
     ```sh
     samloader flash --partition RECOVERY recovery.img --no-reboot
     ```
   - **Immediately boot into Recovery** (do not let stock boot, or it will overwrite Recovery): keep USB connected, hold **Volume Down + Power** for 8–10 s until the screen goes black, then immediately hold **Volume Up + Bixby + Power** until **BlueOS Recovery** appears.
3. **Format data & sideload BlueOS:**
   - In Recovery: **Factory reset → Format data / factory reset** → confirm.
   - Go back → **Apply update → Apply from ADB**, then run:
     ```sh
     adb sideload BlueOS-1.1-beyond2lte-20261220.zip
     ```
   - Progress on the PC may pause at **47%** — follow the status on the phone. Decline any prompt to reboot to recovery for extra add-ons (Google Play is already built in).
   - Select **Reboot system now**. First boot takes 2–4 minutes.

## Updates

From an existing BlueOS installation on Galaxy S10+, update **without wiping data** via **Settings → System → System updates** (OTA or Local update ZIP), or in BlueOS Recovery via `adb sideload BlueOS-1.1-beyond2lte-20261220.zip`.

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
