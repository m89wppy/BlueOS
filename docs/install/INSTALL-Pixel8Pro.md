# Install BlueOS 1.1 on Google Pixel 8 Pro

**English** | [Русский](INSTALL-Pixel8Pro.ru.md)

This build targets the **Google Pixel 8 Pro** (codename `husky`). It is **not** compatible with Pixel 8 (`shiba`) or Pixel 8a (`akita`). Google Play (MindTheGapps) is included.

## Before you start

1. **Back up your data** (photos, contacts, chats, 2FA codes). Unlocking the bootloader and formatting in Recovery erase everything on the phone.
2. Make sure stock **Android 17** firmware is installed first. The OTA package also ships Google firmware partitions (`abl`, `bl1`, `bl2`, `bl31`, `gcf`, `gsa`, `gsa_bl1`, `ldfw`, `modem`, `pbl`, `tzsw`).
3. Charge the phone to at least 50%.
4. Install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (and [Google USB Driver](https://developer.android.com/studio/run/win-usb) on Windows). Download `BlueOS-1.1-husky-20261218.zip`, `boot.img`, `dtbo.img`, `vendor_kernel_boot.img`, `vendor_boot.img`, `init_boot.img`, `vbmeta.img`, and `SHA256SUMS` from the [same release](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-husky) and verify them against `SHA256SUMS`.

## Clean installation

1. **Unlock the bootloader** (skip if already unlocked): enable **OEM unlocking** and **USB debugging** in Developer options, reboot to bootloader (`adb reboot bootloader`), and run `fastboot flashing unlock`. Confirm on the phone (erases data).
2. **Flash BlueOS Recovery:** in Fastboot (**Volume Down + Power**), run in order:
   ```sh
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash vendor_kernel_boot vendor_kernel_boot.img
   fastboot reboot bootloader
   fastboot flash vendor_boot vendor_boot.img
   ```
   Use the volume buttons to select **Recovery Mode** and confirm with Power.
3. **Format data & sideload BlueOS:**
   - In Recovery: **Factory reset → Format data / factory reset** → confirm.
   - Go back → **Apply update → Apply from ADB**, then run:
     ```sh
     adb sideload BlueOS-1.1-husky-20261218.zip
     ```
   - Progress on the PC usually stops at **47%** — follow `Step 1/2` and `Step 2/2` on the phone. Decline any prompt to reboot to recovery for extra add-ons (Google Play is already built in).
   - Select **Reboot system now**. First boot takes 2–4 minutes.

## Updates

From an existing BlueOS installation on Pixel 8 Pro, update **without wiping data** via **Settings → System → System updates** (OTA or Local update ZIP), or in BlueOS Recovery via `adb sideload BlueOS-1.1-husky-20261218.zip`.

> **Root note:** For Magisk / KernelSU on Pixel 8 Pro, patch `init_boot.img` (included in the release).

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
