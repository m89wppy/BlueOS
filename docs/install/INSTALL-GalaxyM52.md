# Install BlueOS 1.1 on Samsung Galaxy M52 5G

**English** | [Русский](INSTALL-GalaxyM52.ru.md)

This build targets the **Samsung Galaxy M52 5G** — models `SM-M526B`, `SM-M526BR`, `SM-M526B/DS`, and `SM-M526BR/DS` (codename `m52xq`, Snapdragon 778G). Google Play (MindTheGapps) is included.

> **Samsung IMS limitation:** VoLTE and VoWiFi do not work on Samsung devices running LineageOS-based ROMs. Mobile data (4G/5G) and voice calls over 2G/3G work normally.

## Before you start

1. **Back up your data** (photos, contacts, chats, 2FA codes). Unlocking the bootloader, flashing `vbmeta.img`, and formatting erase everything on the phone.
2. **Check the model and stock firmware:**
   - Only **Samsung Galaxy M52 5G** (`SM-M526B` / `SM-M526BR` / `m52xq`). Not compatible with other M/A-series phones.
   - Official **Android 13 (One UI 5.1)** firmware must be installed first (the installer enforces bootloader revision `C` and rejects Android 11/12). If you already have custom recovery, firmware can be updated via [samsung-sm7325-fw](https://github.com/Simon1511/samsung-sm7325-fw/releases) with `samloader-rs`.
3. Charge the phone to at least 50%.
4. Prepare tools on your PC:
   - [samloader-rs](https://github.com/topjohnwu/samloader-rs/releases/latest) (flashes `.img` files directly in Download Mode without Odin).
   - [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (for `adb sideload`).
   - On Windows, install the [Samsung USB Driver](https://developer.samsung.com/android-usb-driver).
   - Download `BlueOS-1.1-m52xq-20261219.zip`, `vbmeta.img`, `recovery.img`, `boot.img`, `dtbo.img`, `vendor_boot.img`, and `SHA256SUMS` from the [same release](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-m52xq) and verify them against `SHA256SUMS`.

## Clean installation

1. **Unlock the bootloader & flash `vbmeta.img`** (skip straight to step 2 if already unlocked and disabled `vbmeta` was previously flashed):
   - Connect to Wi-Fi, enable **Developer options** (tap **Build number** 7 times), and turn on **OEM unlocking**.
   - Power off, hold **Volume Up + Volume Down**, and plug in USB to enter **Download Mode**. Long-press **Volume Up** to unlock and confirm.
   - After setup/Wi-Fi, re-enable **Developer options**, confirm **OEM unlocking**, return to **Download Mode**, and run:
     ```sh
     samloader flash --partition VBMETA vbmeta.img
     ```
   - Confirm the requested **Factory reset**, finish basic setup, reconnect Wi-Fi, and verify **OEM unlocking** is still enabled.
2. **Flash BlueOS Recovery:**
   - Enter **Download Mode** (**Volume Up + Volume Down** + USB cable, press **Volume Up**).
   - Run:
     ```sh
     samloader flash --partition RECOVERY recovery.img --no-reboot
     ```
   - **Immediately boot into Recovery**: keep USB connected, hold **Volume Down + Power** for 8–10 s until the screen goes black, then immediately hold **Volume Up + Power** until **BlueOS Recovery** appears.
3. **Format data & sideload BlueOS:**
   - In Recovery: **Factory reset → Format data / factory reset** → confirm.
   - Go back → **Apply update → Apply from ADB**, then run:
     ```sh
     adb sideload BlueOS-1.1-m52xq-20261219.zip
     ```
   - Progress on the PC may pause at **47%** — follow the status on the phone. Decline any prompt to reboot to recovery for extra add-ons (Google Play is already built in).
   - Select **Reboot system now**. First boot takes 2–4 minutes.

## Updates

From an existing BlueOS installation on Galaxy M52 5G, update **without wiping data** via **Settings → System → System updates** (OTA or Local update ZIP), or in BlueOS Recovery via `adb sideload BlueOS-1.1-m52xq-20261219.zip`.

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
