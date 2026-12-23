# Установка BlueOS 1.1 на Samsung Galaxy S10+ (`beyond2lte`)

[English](INSTALL-GalaxyS10Plus.md) | **Русский**

Пошаговая инструкция по чистой установке **BlueOS 1.1 (LineageOS 24.0 / Android 17)** на **Samsung Galaxy S10+** (модели на Exynos 9820: **SM-G975F**, **SM-G975F/DS**, **SM-G975N**, кодовое имя `beyond2lte`). Google Play (MindTheGapps) уже встроен.

> **Ограничение Samsung (IMS):** как и у большинства устройств Samsung на базе LineageOS, работа VoLTE / VoWiFi не гарантируется (ограничение `ims` в документации LineageOS). Мобильный интернет 4G LTE и голосовые звонки через 2G/3G работают штатно.

## Перед началом

1. **Сделайте резервную копию всех данных** (фото, контакты, чаты, 2FA). Разблокировка загрузчика и форматирование полностью стирают память телефона.
2. **Проверьте точную модель и базовую прошивку:**
   - Только **Samsung Galaxy S10+ на Exynos 9820** (`SM-G975F`, `SM-G975F/DS`, `SM-G975N`). **Не подходит** для версий на Snapdragon (`SM-G975U`, `SM-G975U1`, `SM-G975W`, `SM-G9750`), S10e (`beyond0lte`), S10 (`beyond1lte`) и S10 5G (`beyondx`).
   - На телефоне должен стоять официальный **Android 12 (One UI 4.1)**. Архив BlueOS также включает фирменные образы модема и загрузчика Samsung (`ships_fw`) и автоматически обновляет их при прошивке (без понижения загрузчика).
3. Зарядите телефон минимум до 50 %.
4. Подготовьте инструменты на ПК:
   - [samloader-rs](https://github.com/topjohnwu/samloader-rs/releases/latest) (прошивает `recovery.img` в Download Mode напрямую без Odin).
   - [Android Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (для `adb sideload`).
   - Для Windows установите [Samsung USB Driver](https://developer.samsung.com/android-usb-driver).
   - Скачайте `BlueOS-1.1-beyond2lte-20261220.zip`, `recovery.img`, `boot.img`, `dtb.img`, `dtbo.img`, `vbmeta.img` и `SHA256SUMS` из [одного релиза](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-beyond2lte) и сверьте суммы с `SHA256SUMS`.

## Чистая установка

1. **Разблокировка загрузчика** (пропустите, если уже разблокирован):
   - Подключитесь к Wi-Fi, откройте **Настройки → Сведения о телефоне → Сведения о ПО**, нажмите 7 раз на **Номер сборки**, затем включите **Разблокировка OEM (OEM unlocking)** в **Параметрах разработчика**.
   - Выключите телефон, зажмите **Громкость вниз + кнопку Bixby** и подключите USB-кабель (**Download Mode**). Длительным удержанием **Громкость вверх** подтвердите разблокировку.
   - Пройдите базовую настройку после сброса, подключите Wi-Fi, снова включите **Параметры разработчика** и убедитесь, что **Разблокировка OEM** включена.
2. **Прошивка BlueOS Recovery (`recovery.img`):**
   - Войдите в **Download Mode** (**Громкость вниз + Bixby** + USB-кабель, коротко **Громкость вверх**).
   - Выполните:
     ```cmd
     samloader flash --partition RECOVERY recovery.img --no-reboot
     ```
   - **Сразу перейдите в Recovery, не давая загрузиться стоковой системе** (иначе сток перезапишет Recovery): не отключая USB, зажмите **Громкость вниз + Питание** на 8–10 с до погасания экрана, затем **сразу** зажмите **Громкость вверх + Bixby + Питание** до появления **BlueOS Recovery**.
3. **Сброс данных и прошивка BlueOS:**
   - В Recovery: **Factory reset → Format data / factory reset** → подтвердите.
   - Назад → **Apply update → Apply from ADB**, затем выполните:
     ```cmd
     adb sideload BlueOS-1.1-beyond2lte-20261220.zip
     ```
   - Индикатор на ПК может остановиться на **47 %** — ориентируйтесь на экран телефона. Если Recovery спросит о перезагрузке для доп. архивов, нажмите **No** (Google Play уже встроен).
   - Выберите **Reboot system now**. Первая загрузка занимает 2–4 минуты.

## Обновление

С уже установленной BlueOS на Galaxy S10+ можно обновиться **без сброса данных** через **Настройки → Система → Обновление системы** (OTA или локальный ZIP) либо через `adb sideload BlueOS-1.1-beyond2lte-20261220.zip` в BlueOS Recovery.

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
