# Installing ready-made BlueOS on a Google Pixel 6

**English** | [Русский](INSTALL-Pixel6.ru.md)

This guide and this zip are **only for the Pixel 6** (codename `oriole`), build from the [BlueOS 1.0 Pixel 6 release](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-oriole). Do not install it on a Pixel 6 Pro or Pixel 6a: it will not boot. For the Pixel 6 Pro see [INSTALL-Pixel6Pro.md](INSTALL-Pixel6Pro.md), and for the Pixel 6a see [INSTALL.md](INSTALL.md).

The 1.0 build passed computer-side checks. Booting and daily use on a Pixel 6 still need to be verified on the device.

## ⚠️ Read before you start
- **Unofficial fan ROM, no warranty of any kind.** Whatever you do to your phone is at your own risk. This is not a LineageOS build: don't report BlueOS bugs to LineageOS, report them here (Issues).
- **Everything on the phone will be erased**: once when you unlock the bootloader and again when you install. Save your photos, chats and **two-factor codes** (Google Authenticator and the like) beforehand. Remove your Google account from the phone so it doesn't ask for the old account after a reset.
- **The bootloader stays unlocked.** The phone shows a warning about it on every boot, and that is expected. **Don't lock the bootloader while BlueOS is installed**: the phone will stop booting.
- **Some apps may not work:** tap to pay (Google Wallet), some banking apps and games.
- **This build has no Blue Archive character or sounds.** You can add the game files right on the phone: Wallpaper & style → Character → Character files ([ASSETS.md](ASSETS.md)). Where to get them: the posts in the BlueOS Telegram channel, [t.me/BlueOSfirmware](https://t.me/BlueOSfirmware), or put them together yourself from the game.
- **Google Play is included** (MindTheGapps).
- A carrier-locked phone can't unlock its bootloader, and then BlueOS can't be installed.

## What to download
| File | What for |
|---|---|
| `BlueOS-1.0-oriole-20261202.zip` | the ROM itself (do not extract it) |
| `boot.img`, `dtbo.img`, `vendor_boot.img` | for the first install: the boot partition and the BlueOS recovery |
| `SHA256SUMS` | checksums, to check that the files downloaded completely |

Check: Windows (PowerShell) `Get-FileHash .\BlueOS-1.0-oriole-20261202.zip`, Linux/macOS `sha256sum -c SHA256SUMS`.
The sums must match. If they don't, download again and don't flash.

## Before you start
- Update the stock firmware to **Android 17, the October 2026 update or newer**. BlueOS may not boot on older firmware.
- Make sure calls and SMS work on the stock firmware.
- A computer, a USB cable and [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` and `fastboot`). On Windows also the [Google USB Driver](https://developer.android.com/studio/run/win-usb).
- Charge the phone to at least 50 %.

## 1. Unlock the bootloader (once)
1. Settings → About phone → tap «Build number» 7 times: developer mode turns on.
2. Settings → System → Developer options: turn on **OEM unlocking** and **USB debugging**.
3. Connect the phone to the computer and allow debugging on the phone. In the platform-tools folder:
```
adb reboot bootloader
fastboot flashing unlock
```
4. On the phone, pick «Unlock the bootloader» with the volume buttons and confirm with the power button. The phone is erased. After it boots, turn on USB debugging again.

## 2. Flash the BlueOS recovery
```
adb reboot bootloader
fastboot flash boot boot.img
fastboot flash dtbo dtbo.img
fastboot reboot bootloader
fastboot flash vendor_boot vendor_boot.img
```
Then pick **Recovery mode** with the volume buttons and press power: the BlueOS recovery opens (the logo with a halo). If you don't see the BlueOS logo, stop here and do not continue.

## 3. Install BlueOS
1. In recovery: **Factory reset → Format data / factory reset** → confirm.
2. Back → **Apply update → Apply from ADB**.
3. On the computer:
```
adb sideload BlueOS-1.0-oriole-20261202.zip
```
   It may stop at 47 % or print «failed to read command» — that's normal. The phone should say «Install completed».
4. If recovery asks about rebooting for add-ons, choose **No** — Google Play is already included.
5. **Reboot system now.** The first boot takes a few minutes.

## Updates
To update BlueOS on a Pixel 6, use recovery → Apply update → Apply from ADB → `adb sideload BlueOS-1.0-oriole-20261202.zip`. Upgrading from a previous version without a wipe has not been verified on the device yet. Back up your data before testing.

## If something goes wrong
- Stuck on the logo for more than 10 minutes: go to recovery (power + volume down, then Recovery mode), do Format data and install the zip again.
- **Going back to stock:** [flash.android.com](https://flash.android.com) (Chrome or Edge). Your data is erased. Lock the bootloader only after returning to the stock firmware.
- Found a bug? Open an Issue: what you did and what you saw, ideally with a screenshot.
