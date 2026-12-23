# Установка BlueOS 1.1 на Samsung Galaxy M52 5G (`m52xq`)

[English](INSTALL-GalaxyM52.md) | **Русский**

Пошаговая инструкция по чистой установке **BlueOS 1.1 (LineageOS 24.0 / Android 17)** на **Samsung Galaxy M52 5G** (модели **SM-M526B**, **SM-M526BR**, **SM-M526B/DS**, **SM-M526BR/DS**, кодовое имя `m52xq`, Snapdragon 778G). Google Play (MindTheGapps) уже встроен.

> **Ограничение Samsung на LineageOS (IMS):** VoLTE и VoWiFi на устройствах Samsung с прошивками на базе LineageOS не работают. Мобильный интернет 4G/5G и голосовые звонки через 2G/3G работают штатно.

## Перед началом

1. **Сделайте резервную копию всех данных** (фото, контакты, чаты, 2FA). Разблокировка загрузчика, прошивка `vbmeta` и форматирование полностью стирают память телефона.
2. **Проверьте модель и базовую прошивку:**
   - Только **Samsung Galaxy M52 5G** (`SM-M526B` / `SM-M526BR` / `m52xq`). Не подходит для других моделей серии M/A.
   - На телефоне обязательно должна стоять официальная прошивка на базе **Android 13 (One UI 5.1)** (инсталлятор проверяет версию загрузчика `C` и откажет на Android 11/12). Если кастомный recovery уже стоит, обновить прошивку модема/загрузчика можно из [samsung-sm7325-fw](https://github.com/Simon1511/samsung-sm7325-fw/releases) через `samloader-rs`.
3. Зарядите телефон минимум до 50 %.
4. Подготовьте инструменты на ПК:
   - [samloader-rs](https://github.com/topjohnwu/samloader-rs/releases/latest) (прошивает `.img` в Download Mode напрямую без Odin).
   - [Android Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (для `adb sideload`).
   - Для Windows установите [Samsung USB Driver](https://developer.samsung.com/android-usb-driver).
   - Скачайте `BlueOS-1.1-m52xq-20261219.zip`, `vbmeta.img`, `recovery.img`, `boot.img`, `dtbo.img`, `vendor_boot.img` и `SHA256SUMS` из [одного релиза](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-m52xq) и сверьте суммы с `SHA256SUMS`.

## Чистая установка

1. **Разблокировка загрузчика и прошивка `vbmeta.img`** (переходите к шагу 2, если загрузчик уже разблокирован и пустой `vbmeta.img` уже прошивался):
   - Подключитесь к Wi-Fi, откройте **Настройки → Сведения о телефоне → Сведения о ПО**, нажмите 7 раз на **Номер сборки** и включите **Разблокировка OEM (OEM unlocking)** в **Параметрах разработчика**.
   - Выключите телефон, зажмите **Громкость вверх + Громкость вниз** и подключите USB (**Download Mode**). Длительно нажмите **Громкость вверх** для разблокировки и подтвердите.
   - После перезагрузки, Wi-Fi и повторного включения **OEM unlocking** снова войдите в **Download Mode** и выполните:
     ```cmd
     samloader flash --partition VBMETA vbmeta.img
     ```
   - Подтвердите **Factory reset**, снова подключите Wi-Fi и проверьте, что **Разблокировка OEM** включена.
2. **Прошивка BlueOS Recovery (`recovery.img`):**
   - Войдите в **Download Mode** (**Громкость вверх + Громкость вниз** + USB-кабель → **Громкость вверх**).
   - Выполните:
     ```cmd
     samloader flash --partition RECOVERY recovery.img --no-reboot
     ```
   - **Сразу перейдите в Recovery**: не отключая USB, зажмите **Громкость вниз + Питание** на 8–10 с до погасания экрана, затем **сразу** зажмите **Громкость вверх + Питание** до появления **BlueOS Recovery**.
3. **Сброс данных и прошивка BlueOS:**
   - В Recovery: **Factory reset → Format data / factory reset** → подтвердите.
   - Назад → **Apply update → Apply from ADB**, затем выполните:
     ```cmd
     adb sideload BlueOS-1.1-m52xq-20261219.zip
     ```
   - Индикатор на ПК может остановиться на **47 %** — ориентируйтесь на экран телефона. Если Recovery спросит о перезагрузке для доп. архивов, нажмите **No** (Google Play уже встроен).
   - Выберите **Reboot system now**. Первая загрузка занимает 2–4 минуты.

## Обновление

С уже установленной BlueOS на Galaxy M52 5G можно обновиться **без сброса данных** через **Настройки → Система → Обновление системы** (OTA или локальный ZIP) либо через `adb sideload BlueOS-1.1-m52xq-20261219.zip` в BlueOS Recovery.

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
