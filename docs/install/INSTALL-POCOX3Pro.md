# Installing BlueOS 0.9.0 on POCO X3 Pro

**English** | [Русский](INSTALL-POCOX3Pro.ru.md)

This is the first BlueOS build for POCO X3 Pro (`vayu` / `bhima`). The signed package passed computer checks. This build was tested on a POCO X3 Pro. Google Play is included.

## Before installation

- Back up your files, chats and two-factor authentication codes. Unlocking the bootloader and formatting data erase user data.
- Start with an unlocked bootloader and the firmware from MIUI 14 on Android 13 for the phone's original region. This firmware supplies components such as the modem. If the phone already runs the corresponding MIUI version, this requirement is met. If it is on stock Android 12, update stock MIUI first. If it runs a custom ROM, check which stock firmware was applied before it. Examples include Global `V14.0.3.0.TJUMIXM` and Russia `V14.0.1.0.TJURUXM`. [Firmware instructions](https://wiki.lineageos.org/devices/vayu/fw_update/) · [Regional versions](https://github.com/LineageOS/lineage_wiki/blob/main/_data/devices/vayu.yml)
- Install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools). Download `recovery.img`, `BlueOS-0.9.0-vayu-20261117.zip` and `SHA256SUMS` from the [BlueOS 0.9.0 POCO X3 Pro release](https://github.com/m89wppy/BlueOS/releases/tag/v0.9.0-vayu). Compare the SHA-256 hashes before using the files. Use `Get-FileHash` on Windows, `sha256sum` on Linux, or `shasum -a 256` on macOS.

## Clean install

1. Enter Fastboot with Power + Volume Down and connect the phone. Run `fastboot getvar product`. Continue only if it reports `vayu` or `bhima`.
2. Run `fastboot flash recovery recovery.img`. Boot directly into Recovery with Power + Volume Up. Release Power at the POCO logo while keeping Volume Up held.
3. In Recovery, choose **Factory reset → Format data / factory reset**. This erases your apps and files.
4. Choose **Apply update → Apply from ADB**, then run:

```sh
adb sideload BlueOS-0.9.0-vayu-20261117.zip
```

5. Wait for the success message in Recovery. Choose **Reboot system now**. The OTA applies the included `dtbo.img` and `vbmeta.img`.

Report your device model, base firmware and what worked in [GitHub Issues](https://github.com/m89wppy/BlueOS/issues).

Part of BlueOS by m89wppy. [Project repository](https://github.com/m89wppy/BlueOS)
