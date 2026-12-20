# Installing ready-made BlueOS on a Nothing Phone (1)

**English** | [Русский](INSTALL-NothingPhone1.ru.md)

This guide and this zip are **only for the Nothing Phone (1)** (model **A063**, codename `Spacewar`), build from the [BlueOS 1.1 Nothing Phone (1) release](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-Spacewar). Do not install it on Phone (2), Phone (2a), Phone (2a) Plus, Phone (3a), or CMF devices: it will not boot.

## ⚠️ Read before you start
- **Unofficial fan ROM, no warranty of any kind.** Whatever you do to your phone is at your own risk. This build was verified on a PC (OTA signature, checksums, images); on-device boot and hardware have not been tested by the author yet. Don't report BlueOS bugs to LineageOS — report them here (Issues).
- **Everything on the phone will be erased**: once when you unlock the bootloader and again when you install. Save your photos, chats and **two-factor codes** beforehand. Remove your Google account from the phone before wiping.
- **The bootloader stays unlocked.** The warning on boot is expected. **Don't lock the bootloader while BlueOS is installed**: the phone will stop booting.
- **Some apps may not work:** tap to pay (Google Wallet), some banking apps and games.
- **Blue-chan (original BlueOS mascot) is built in; Blue Archive files are not included.** You can add Arona/Plana character files right on the phone: Settings → Character files ([ASSETS.md](../ASSETS.md)). Where to get them: [t.me/BlueOSfirmware](https://t.me/BlueOSfirmware) or extract them yourself.
- **Google Play is included** (MindTheGapps).

## What to download
| File | What for |
|---|---|
| `BlueOS-1.1-Spacewar-20261217.zip` | the ROM itself (do not extract it; includes `Spacewar-U3.2-260416-1140` firmware) |
| `vendor_boot.img`, `boot.img` | for the first install: vendor boot and BlueOS recovery |
| `dtbo.img`, `vbmeta.img`, `vbmeta_system.img` | matched partition images (also updated during OTA sideload) |
| `SHA256SUMS` | checksums, to verify downloads before flashing |

Check: Windows (PowerShell) `Get-FileHash .\BlueOS-1.1-Spacewar-20261217.zip`, Linux/macOS `sha256sum -c SHA256SUMS`.
The sums must match. If they don't, download again and don't flash.

## Before you start
- Update the stock firmware to official **Nothing OS 3.2 (Android 15)** (the latest stock update for Phone (1)) before the first install.
- A computer, a USB cable and [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` and `fastboot`). On Windows also the [Google USB Driver](https://developer.android.com/studio/run/win-usb).
- Charge the phone to at least 50 %.

## 1. Unlock the bootloader (once)
1. Settings → About phone → tap «Build number» 7 times to enable developer mode.
2. Settings → System → Developer options: turn on **OEM unlocking** and **USB debugging**.
3. Connect the phone to the computer, allow debugging, and in the platform-tools folder run:
```
adb reboot bootloader
fastboot flashing unlock
```
4. Pick «Unlock the bootloader» with the volume buttons and confirm with power. The phone erases userdata and reboots.

## 2. Flash the BlueOS recovery
Power off the phone and enter Fastboot (hold **Volume Down + Power**), connect to the PC, and run:
```
fastboot flash vendor_boot vendor_boot.img
fastboot reboot bootloader
fastboot flash boot boot.img
```
Then pick **Recovery mode** with the volume buttons and press power: the BlueOS recovery opens. If you don't see the BlueOS recovery, stop here and do not continue.

## 3. Install BlueOS
1. In recovery: **Factory reset → Format data / factory reset** → confirm.
2. Back → **Apply update → Apply from ADB**.
3. On the computer:
```
adb sideload BlueOS-1.1-Spacewar-20261217.zip
```
   It may stop at 47 % on the PC — that's normal. Watch the phone screen until `Step 1/2` and `Step 2/2` finish.
4. If recovery asks about rebooting for add-ons, choose **No** — Google Play is already included.
5. **Reboot system now.** The first boot takes 2–4 minutes.

## Updates
To update an existing BlueOS installation without wiping data, use Settings → System → System updates or `adb sideload <new zip>` in BlueOS recovery. Back up important data beforehand.

## If something goes wrong
- Stuck on the logo for more than 10 minutes: enter recovery, do **Format data / factory reset**, and sideload the zip again.
- Found a bug? Open an Issue: what you did and what you saw, ideally with a screenshot or logcat.
