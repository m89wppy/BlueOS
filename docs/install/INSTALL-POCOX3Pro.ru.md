# Установка BlueOS 0.9.0 на POCO X3 Pro

[English](INSTALL-POCOX3Pro.md) | **Русский**

Первая сборка BlueOS для POCO X3 Pro (`vayu` / `bhima`). Подписанный ZIP прошёл проверку на компьютере. Сборку проверили на POCO X3 Pro. Google Play уже внутри.

## Подготовка

- Сохраните файлы, переписки и коды двухфакторной защиты. Разблокировка загрузчика и форматирование удаляют данные.
- Нужны разблокированный загрузчик и базовая прошивка из MIUI 14 на Android 13 для исходного региона телефона. В ней находятся компоненты для работы телефона, включая модем. Если уже стоит нужная версия MIUI, требование выполнено. Если стоит заводской Android 12, сначала обновите MIUI. Если стоит другая кастомная прошивка, выясните, какая заводская прошивка была установлена перед ней. Например, Global — `V14.0.3.0.TJUMIXM`, Россия — `V14.0.1.0.TJURUXM`. [Инструкция по базовой прошивке](https://wiki.lineageos.org/devices/vayu/fw_update/) · [Версии по регионам](https://github.com/LineageOS/lineage_wiki/blob/main/_data/devices/vayu.yml)
- Установите [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools). Скачайте из [релиза BlueOS 0.9.0 для POCO X3 Pro](https://github.com/m89wppy/BlueOS/releases/tag/v0.9.0-vayu) `recovery.img`, `BlueOS-0.9.0-vayu-20261117.zip` и `SHA256SUMS`. Перед установкой сравните SHA-256 скачанных файлов с `SHA256SUMS`. В PowerShell используйте `Get-FileHash`.

## Чистая установка

1. Войдите в Fastboot кнопками питания и уменьшения громкости и подключите телефон. Выполните `fastboot getvar product`. Продолжайте, если в ответе указано `vayu` или `bhima`.
2. Выполните `fastboot flash recovery recovery.img`. Сразу загрузитесь в Recovery кнопками питания и увеличения громкости. На логотипе POCO отпустите питание, продолжая удерживать увеличение громкости.
3. В Recovery выберите **Factory reset → Format data / factory reset**. Этот шаг сотрёт приложения и файлы с телефона.
4. Выберите **Apply update → Apply from ADB** и выполните:

```sh
adb sideload BlueOS-0.9.0-vayu-20261117.zip
```

5. Дождитесь сообщения об успешной установке в Recovery и выберите **Reboot system now**. Образы `dtbo.img` и `vbmeta.img` устанавливаются из ZIP автоматически.

В отчёте укажите модель, версию базовой прошивки и результат теста. [GitHub Issues](https://github.com/m89wppy/BlueOS/issues)

BlueOS by m89wppy. [Репозиторий проекта](https://github.com/m89wppy/BlueOS)
