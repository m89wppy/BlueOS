# Installing ready-made BlueOS on a Samsung Galaxy S20 FE (Snapdragon)

**English** | [Русский](INSTALL-S20FE.ru.md)

This guide and this zip are **only for the Galaxy S20 FE with Snapdragon 865** (codename `r8q`), build in the [BlueOS 1.1.1 S20 FE release](https://github.com/m89wppy/BlueOS/releases/tag/v1.1.1-r8q). Testers checked the build on their S20 FE: it boots and works. If you find a bug, open an Issue.

Check your model: Settings → About phone → Model number.

| Model | Supported? |
|---|---|
| SM-G780G, SM-G780G/DS (S20 FE) | ✅ |
| SM-G781B, SM-G781B/DS, SM-G781N, SM-G7810 (S20 FE 5G) | ✅ |
| **SM-G780F** and other Exynos models | ❌ **not supported**, different hardware |

Official LineageOS for the S20 FE is currently still on Android 16. BlueOS for it is built on Android 17: device tree from 16, common tree and kernel from 17, and the missing pieces ported from Samsung tablets with the same SoC ([ports/r8q](../../ports/r8q/README.md)).

## ⚠️ Read before you start
- **Unofficial fan ROM, no warranty of any kind.** Whatever you do to your phone is at your own risk. This is not a LineageOS build: don't report BlueOS bugs to LineageOS, report them here (Issues).
- **Unlocking the bootloader permanently trips Samsung Knox:** Samsung Pay, Secure Folder and some banking apps will stop working even if you return to the stock firmware later. Warranty may also be voided.
- **Everything on the phone will be erased**, more than once. Save your photos, chats and **two-factor codes** (Google Authenticator and the like). Remove your Google and Samsung accounts from the phone so it doesn't ask for the old accounts after a reset.
- **Don't lock the bootloader while BlueOS is installed**: the phone will stop booting. The unlocked bootloader warning on every boot is normal and cannot be removed.
- **This build has no Blue Archive character or sounds.** Everything else works. You can add the game files right on the phone: Wallpaper & style → Character → Character files ([ASSETS.md](../ASSETS.md)). Where to get them: the posts in the BlueOS Telegram channel, [t.me/BlueOSfirmware](https://t.me/BlueOSfirmware), or put them together yourself from the game.
- **Google Play is included** (MindTheGapps).

## What to download
| File | What for |
|---|---|
| `BlueOS-1.1.1-r8q-20261227.zip` | the ROM itself (do not extract it) |
| `recovery.img` | BlueOS recovery — you must use this one; LineageOS recovery will reject this zip |
| `vbmeta.img` | for the first install |
| `SHA256SUMS` | checksums, to check that the files downloaded completely |

Check: Windows (PowerShell) `Get-FileHash .\BlueOS-1.1.1-r8q-20261227.zip`, Linux/macOS `sha256sum -c SHA256SUMS`.
The sums must match. If they don't, download again and don't flash.

## Before you start
- The phone must be running the **latest stock Samsung firmware on Android 13**. This is required: Settings → About phone → Software information → Android version (check the Android version, not One UI).
- Make sure calls and SMS work on the stock firmware.
- Charge the phone to at least 50 %.
- A computer, a USB cable and:
  - [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb`);
  - **samloader-rs** for flashing Samsung devices — the link is on the [LineageOS S20 FE install page](https://wiki.lineageos.org/devices/r8q/install/variant1/);
  - on Windows — the [Samsung USB Driver](https://developer.samsung.com/android-usb-driver).

The steps below are the same as on the [LineageOS page for this phone](https://wiki.lineageos.org/devices/r8q/install/variant1/), using the BlueOS files.

## 1. Unlock the bootloader (erases the phone)
1. Connect the phone to Wi-Fi.
2. Settings → About phone → Software information → tap «Build number» 7 times.
3. Settings → Developer options: turn on **OEM unlocking** and **USB debugging**.
4. Power off the phone. Hold both volume buttons and, while holding them, plug the USB cable into the computer — Download mode opens.
5. Follow the on-screen prompts: «Device unlock mode» / «Unlock Bootloader», confirm. The phone will be erased and reboot.
6. Enable Developer options again and verify that **OEM unlocking** is still on.
7. Power off the phone and enter Download mode again using the same buttons. On the computer, in the folder with the files:
```
samloader flash --partition VBMETA vbmeta.img
```
8. The phone will reboot and ask for a factory reset — follow the prompts. Complete initial setup skipping everything you can, connect to Wi-Fi, and verify once more that **OEM unlocking** is enabled.

## 2. Flash the BlueOS recovery
1. Power off the phone, enter Download mode with the same buttons, choose «Continue» on the screen and plug in the cable.
2. On the computer:
```
samloader flash --partition RECOVERY recovery.img --no-reboot
```
3. The phone will keep showing «Downloading... Do not turn off target!!» even after flashing finishes — that's normal.
4. Hold **Volume Down + Power** for 8–10 seconds. As soon as the screen turns off, immediately release them and hold **Volume Up + Power** (with the USB cable connected to the computer) — recovery opens.
   You must boot into recovery **immediately**; otherwise the stock firmware will overwrite it with stock recovery and you will have to repeat step 2.
5. You should see the BlueOS logo. If you don't, stop here and do not continue.

## 3. Install BlueOS
1. In recovery: **Factory reset → Format data / factory reset** → confirm.
2. Back → **Apply update → Apply from ADB**.
3. On the computer:
```
adb -d sideload BlueOS-1.1.1-r8q-20261227.zip
```
   It may stop at 47 % or print «failed to read command» — that's normal. The phone should show that installation completed.
4. If recovery asks about rebooting for add-ons, choose **No** — Google Play is already included.
5. **Reboot system now.** The first boot can take up to 15 minutes.

## Updates
New BlueOS versions for the S20 FE install **without a wipe**: recovery (Volume Up + Power with the cable connected) → Apply update → Apply from ADB → `adb -d sideload <new zip>`. Your data stays.

## If something goes wrong
- Stuck on the logo for more than 15 minutes: go to recovery (Volume Down + Power until the screen turns off, then immediately Volume Up + Power), do Format data and install the zip again.
- **Going back to stock:** Download mode + stock Samsung firmware files for your model (AP, BL, CP, CSC); guides are easy to find by model number. Your data is erased and Knox stays tripped.
- Found a bug? Open an Issue: what you did and what you saw, ideally with a screenshot.
