# BlueOS 1.0 for Redmi Note 8 / 8T (ginkgo / willow)

**English** | [Русский](INSTALL-RedmiNote8.ru.md)

This is a unified Android 17 (LineageOS 24.0) test build for **Xiaomi Redmi Note 8 (`ginkgo`)** and **Xiaomi Redmi Note 8T (`willow`, with NFC)**. The [BlueOS 1.0 Redmi Note 8 / 8T release](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-ginkgo) includes the ROM zip and partition images from the same build. Google Play is already included. Booting and hardware functionality still need to be verified on the device.

## Before installing

- Back up your user data. Unlocking the bootloader and formatting erase your data.
- Make sure your phone is running the latest stock **Android 11** MIUI firmware for your exact model (`willow` for Redmi Note 8T or `ginkgo` for Redmi Note 8) and region. [LineageOS guide for Redmi Note 8T](https://wiki.lineageos.org/devices/ginkgo/install/variant2/)
- Install [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) and verify the SHA-256 checksums of the downloaded files against `SHA256SUMS`.

## Clean install

1. On a phone with an unlocked bootloader, boot into Fastboot using Power + Volume Down. Connect via USB and run `fastboot getvar product`. Continue only if the output is `willow` or `ginkgo`.
2. Flash recovery: `fastboot flash recovery recovery.img`.
3. Immediately boot into Recovery: hold Power + Volume Up, and release Power once the MI logo appears (keep holding Volume Up until the Recovery screen appears).
4. In Recovery, select **Factory reset → Format data / factory reset**. This step erases apps and user files.
5. Select **Apply update → Apply from ADB** and run `adb sideload BlueOS-1.0-ginkgo-20261203.zip`. Wait for the success message in Recovery, then select **Reboot system now**.

`dtbo.img` and `vbmeta.img` are already included in the OTA and flashed automatically during sideload (separate copies are also provided in the release).

On first boot, test calls and mobile data, Wi-Fi, Bluetooth, NFC (on Redmi Note 8T / `willow`), cameras, fingerprint scanner, audio and charging.

BlueOS by m89wppy. [Project source code](https://github.com/m89wppy/BlueOS)
