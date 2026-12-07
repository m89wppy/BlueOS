> **Важно (размер > 2 ГБ):** из-за ограничения GitHub Releases (2 ГиБ на один файл) архив `BlueOS-1.0-zeus-20261204.zip` разделён на две части `.001` и `.002`. Перед прошивкой скачайте обе части в одну папку и склейте их без распаковки:
> - **Windows (CMD):** `copy /b BlueOS-1.0-zeus-20261204.zip.001+BlueOS-1.0-zeus-20261204.zip.002 BlueOS-1.0-zeus-20261204.zip`
> - **Linux / macOS:** `cat BlueOS-1.0-zeus-20261204.zip.001 BlueOS-1.0-zeus-20261204.zip.002 > BlueOS-1.0-zeus-20261204.zip`
> - **7-Zip:** выберите `.001` → *Файл → Объединить файлы...*
> После объединения сверьте SHA-256 файла `BlueOS-1.0-zeus-20261204.zip` с `SHA256SUMS`.

# BlueOS 1.0 для Xiaomi 12 Pro (zeus)

[English](INSTALL-Xiaomi12Pro.md) | **Русский**

Это тестовая сборка Android 17 (LineageOS 24.0) для **Xiaomi 12 Pro (`zeus`, модели 2201122G / 2201122C, Snapdragon 8 Gen 1)**. В [релизе BlueOS 1.0 для Xiaomi 12 Pro](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-zeus) есть ZIP прошивки и образы, извлечённые из той же сборки. Google Play уже включён. Загрузку и работу оборудования предстоит проверить на телефоне.

## Перед установкой

- Сделайте копию пользовательских данных. Разблокировка загрузчика и форматирование стирают данные.
- Убедитесь, что на телефоне установлена базовая прошивка HyperOS на **Android 15** (требование LineageOS для `zeus`). [Справка LineageOS для Xiaomi 12 Pro](https://wiki.lineageos.org/devices/zeus/install/)
- Установите [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) и проверьте SHA-256 скачанных файлов по `SHA256SUMS`.

## Чистая установка

1. На телефоне с разблокированным загрузчиком войдите в Fastboot кнопками питания и уменьшения громкости. Подключите USB и выполните `fastboot getvar product`. Продолжайте, если команда показывает `zeus`.
2. Прошейте базовые образы и Recovery:
   ```
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot flash recovery recovery.img
   ```
3. Перезагрузитесь в Recovery: `fastboot reboot recovery` (или кнопками питания и увеличения громкости до логотипа MI).
4. В Recovery выберите **Factory reset → Format data / factory reset**. Этот шаг стирает приложения и пользовательские файлы.
5. Выберите **Apply update → Apply from ADB** и выполните `adb sideload BlueOS-1.0-zeus-20261204.zip`. Дождитесь завершения установки в Recovery, затем выберите **Reboot system now**.

При первом запуске проверьте звонки и мобильные данные (4G/5G), Wi-Fi, Bluetooth, NFC, камеры, экранный сканер отпечатка, 120 Гц дисплей, звук и зарядку.

BlueOS by m89wppy. [Исходники проекта](https://github.com/m89wppy/BlueOS)
