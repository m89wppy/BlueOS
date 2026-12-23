# Установка BlueOS 1.1.1 на OnePlus 9 Pro

[English](INSTALL-OnePlus9Pro.md) | **Русский**

Эта сборка предназначена для OnePlus 9 Pro (`lemonadep`). Загрузка и работа на устройстве проверены тестером. Google Play (MindTheGapps) уже входит в сборку.

## Подготовка

- Сделайте резервную копию файлов, переписок и кодов двухфакторной защиты. Разблокировка загрузчика и форматирование в Recovery стирают данные. Не блокируйте загрузчик, пока установлена BlueOS.
- Сверьте модель. Для первой установки нужна прошивка от штатной системы на Android 13 или 14 для вашей модели и региона (на китайской версии — ColorOS). [LE2120, LE2121, LE2123, LE2125](https://wiki.lineageos.org/devices/lemonadep/install/variant1/) · [LE2127 (T-Mobile)](https://wiki.lineageos.org/devices/lemonadep/install/variant2/)
- Установите [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools). Скачайте `BlueOS-1.1.1-lemonadep-20261222.zip`, `boot.img`, `dtbo.img`, `vbmeta.img`, `vendor_boot.img` и `SHA256SUMS` из [одного релиза](https://github.com/m89wppy/BlueOS/releases/tag/v1.1.1-lemonadep). Сверьте суммы с `SHA256SUMS` командой `sha256sum -c SHA256SUMS` (Linux) или `Get-FileHash -Algorithm SHA256` (PowerShell).

## Чистая установка

1. Если загрузчик заблокирован, включите **«Заводскую разблокировку»** на LE2120, LE2121, LE2123 и LE2125 (если доступна). Выключите телефон и зажмите обе кнопки громкости + питание, чтобы войти в Fastboot. Выполните `fastboot devices`, затем `fastboot oem unlock` и подтвердите на экране. Для LE2127 выполните [процедуру для T-Mobile](https://wiki.lineageos.org/devices/lemonadep/install/variant2/#unlocking-the-bootloader).
2. Вернитесь в Fastboot и откройте терминал в папке со скачанными файлами. Выполняйте команды по порядку и остановитесь при любой ошибке:

   ```sh
   fastboot flash dtbo dtbo.img
   fastboot flash vbmeta vbmeta.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot reboot bootloader
   ```

3. Дождитесь возвращения в Fastboot и выполните `fastboot flash boot boot.img`. Выберите **Recovery mode** на телефоне.
4. В Recovery выберите **Factory reset → Format data / factory reset** и подтвердите. Затем выберите **Apply update → Apply from ADB** и выполните `adb -d sideload BlueOS-1.1.1-lemonadep-20261222.zip`. Дождитесь подтверждения успеха на экране телефона и выберите **Reboot system now**.

## Обновление

С уже установленной BlueOS на OnePlus 9 Pro можно обновиться **без сброса данных**: через **Настройки → Система → Обновление системы** (OTA или локальный ZIP) либо через **Apply update → Apply from ADB** в Recovery командой `adb -d sideload BlueOS-1.1.1-lemonadep-20261222.zip`.

Индикатор ADB на ПК иногда останавливается на 47% — ориентируйтесь на статус на экране телефона. При ошибке сохраните сообщение из Recovery и [создайте Issue](https://github.com/m89wppy/BlueOS/issues).

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
