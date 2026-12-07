# Installing ready-made BlueOS on a Google Pixel 6 Pro

**English** | [Русский](INSTALL-Pixel6Pro.ru.md)

This guide and this zip are **only for the Pixel 6 Pro** (codename `raven`); the build is on the **Releases** page
(`v0.8.1-raven`). Don't install it on a Pixel 6 or a Pixel 6a: it won't boot. For the Pixel 6 see
[INSTALL-Pixel6.md](INSTALL-Pixel6.md), for the Pixel 6a [INSTALL.md](INSTALL.md).

Testers checked the build on their own Pixel 6 Pro: it boots and works. If you find a bug, open an Issue.

## ⚠️ Read before you start
- **Unofficial fan ROM, no warranty of any kind.** Whatever you do to your phone is at your own risk. This is not a
  LineageOS build: don't report BlueOS bugs to LineageOS, report them here (Issues).
- **Everything on the phone will be erased**: once when you unlock the bootloader and again when you install. Save
  your photos, chats and **two-factor codes** (Google Authenticator and the like) beforehand. Remove your Google
  account from the phone so that it doesn't ask for the old one after the reset.
- **The bootloader stays unlocked.** The phone shows a warning about it on every boot, and that is expected.
  **Don't lock the bootloader while BlueOS is installed**: the phone will stop booting.
- **Some apps may not work:** tap to pay (Google Wallet), some banking apps and games.
- **This build has no Blue Archive character or sounds.** Everything else works. You can add the game files right
  on the phone: Wallpaper & style → Character → Character files ([ASSETS.md](../ASSETS.md)). Where to get them: the posts in the BlueOS Telegram channel,
  [t.me/BlueOSfirmware](https://t.me/BlueOSfirmware), or put them together yourself from the game.
- **Google Play is included** (MindTheGapps).
- A carrier-locked phone can't unlock its bootloader, and then BlueOS can't be installed.

## What to download
| File | What for |
|---|---|
| `BlueOS-0.8.1-raven-20261105.zip` | the ROM itself, don't unpack it |
| `boot.img`, `dtbo.img`, `vendor_boot.img` | for the first install: the boot partition and the BlueOS recovery |
| `SHA256SUMS` | checksums, to check that the files downloaded completely |

Check: Windows (PowerShell) `Get-FileHash .\BlueOS-0.8.1-raven-20261105.zip`, Linux/macOS `sha256sum -c SHA256SUMS`.
The sums must match. If they don't, download again and don't flash.

## Before you start
- Update the stock firmware to **Android 17, the October 2026 update or newer**. BlueOS may not boot on older firmware.
- Check that calls and SMS work on the stock firmware.
- A computer, a USB cable and [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools)
  (`adb` and `fastboot`). On Windows also the [Google USB Driver](https://developer.android.com/studio/run/win-usb).
- Charge the phone to at least 50 %.

## 1. Unlock the bootloader (once)
1. Settings → About phone → tap «Build number» 7 times: developer mode turns on.
2. Settings → System → Developer options: turn on **OEM unlocking** and **USB debugging**.
3. Connect the phone to the computer and allow debugging on the phone. In the platform-tools folder:
```
adb reboot bootloader
fastboot flashing unlock
```
4. On the phone, pick «Unlock the bootloader» with the volume buttons and confirm with the power button. The phone is
   erased. After it boots, turn on USB debugging again.

## 2. Flash the BlueOS recovery
```
adb reboot bootloader
fastboot flash boot boot.img
fastboot flash dtbo dtbo.img
fastboot reboot bootloader
fastboot flash vendor_boot vendor_boot.img
```
Then pick **Recovery mode** with the volume buttons and press power: the BlueOS recovery opens (the logo with a halo).
If there is no BlueOS logo, stop here.

## 3. Install BlueOS
1. In recovery: **Factory reset → Format data / factory reset** → confirm.
2. Back → **Apply update → Apply from ADB**.
3. On the computer:
```
adb sideload BlueOS-0.8.1-raven-20261105.zip
```
   It may stop at 47 % or print «failed to read command»: that's normal. The phone should say «Install completed».
4. If recovery asks whether to reboot to install add-ons, answer «No»: Google Play is already included.
5. **Reboot system now.** The first boot takes a few minutes.

## Updates
New BlueOS versions for the Pixel 6 Pro install **without a wipe**: recovery → Apply update → Apply from ADB →
`adb sideload <new zip>`. Your data stays.

## If something goes wrong
- Stuck on the logo for more than 10 minutes: go to recovery (power + volume down, then Recovery mode), do Format data
  and install the zip again.
- **Going back to stock:** [flash.android.com](https://flash.android.com) (Chrome or Edge). Your data is erased. Lock
  the bootloader only after you are back on the stock firmware.
- Found a bug? Open an Issue: what you did and what you saw, ideally with a screenshot.
