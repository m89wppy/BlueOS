# BlueOS 1.0 для Redmi Note 8 / 8T (ginkgo / willow)

[English](INSTALL-RedmiNote8.md) | **Русский**

Это тестовая унифицированная сборка Android 17 (LineageOS 24.0) для **Xiaomi Redmi Note 8 (`ginkgo`)** и **Xiaomi Redmi Note 8T (`willow`, с NFC)**. В [релизе BlueOS 1.0 для Redmi Note 8 / 8T](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-ginkgo) есть ZIP прошивки и образы от той же сборки. Google Play уже включён. Загрузку и работу оборудования предстоит проверить на телефоне.

## Перед установкой

- Сделайте копию пользовательских данных. Разблокировка загрузчика и форматирование стирают данные.
- Убедитесь, что на телефоне установлена последняя базовая прошивка MIUI на **Android 11** именно для вашей модели (`willow` для Redmi Note 8T или `ginkgo` для Redmi Note 8) и региона. [Справка LineageOS для Redmi Note 8T](https://wiki.lineageos.org/devices/ginkgo/install/variant2/)
- Установите [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) и проверьте SHA-256 скачанных файлов по `SHA256SUMS`.

## Чистая установка

1. На телефоне с разблокированным загрузчиком войдите в Fastboot кнопками питания и уменьшения громкости. Подключите USB и выполните `fastboot getvar product`. Продолжайте, если команда показывает `willow` или `ginkgo`.
2. Прошейте Recovery: `fastboot flash recovery recovery.img`.
3. Сразу загрузитесь в Recovery: зажмите кнопки питания и увеличения громкости, а после появления логотипа MI отпустите питание (удерживая увеличение громкости до экрана Recovery).
4. В Recovery выберите **Factory reset → Format data / factory reset**. Этот шаг стирает приложения и пользовательские файлы.
5. Выберите **Apply update → Apply from ADB** и выполните `adb sideload BlueOS-1.0-ginkgo-20261203.zip`. Дождитесь сообщения об успешной установке в Recovery, затем выберите **Reboot system now**.

`dtbo.img` и `vbmeta.img` уже входят в OTA и прошиваются автоматически при sideload (отдельные копии также лежат в папке сборки).

При первом запуске проверьте звонки и мобильные данные, Wi-Fi, Bluetooth, NFC (на Redmi Note 8T / `willow`), камеры, сканер отпечатка, звук и зарядку.

BlueOS by m89wppy. [Исходники проекта](https://github.com/m89wppy/BlueOS)
