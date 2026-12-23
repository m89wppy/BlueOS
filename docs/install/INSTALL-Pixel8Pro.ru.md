# Установка BlueOS 1.1 на Google Pixel 8 Pro (`husky`)

[English](INSTALL-Pixel8Pro.md) | **Русский**

Пошаговая инструкция по чистой установке **BlueOS 1.1 (LineageOS 24.0 / Android 17)** на **Google Pixel 8 Pro** (кодовое имя `husky`). **Не подходит** для Pixel 8 (`shiba`) и Pixel 8a (`akita`). Google Play (MindTheGapps) уже встроен.

## Перед началом

1. **Сделайте резервную копию всех данных** (фото, контакты, чаты, 2FA). Разблокировка загрузчика и форматирование полностью стирают память телефона.
2. Перед первой установкой на телефоне должен стоять официальный **Android 17** (архив OTA также включает фирменные разделы `abl`, `bl1`, `bl2`, `bl31`, `gcf`, `gsa`, `gsa_bl1`, `ldfw`, `modem`, `pbl`, `tzsw`).
3. Зарядите телефон минимум до 50 %.
4. Установите [Android Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (на Windows — также [Google USB Driver](https://developer.android.com/studio/run/win-usb)). Скачайте `BlueOS-1.1-husky-20261218.zip`, `boot.img`, `dtbo.img`, `vendor_kernel_boot.img`, `vendor_boot.img`, `init_boot.img`, `vbmeta.img` и `SHA256SUMS` из [одного релиза](https://github.com/m89wppy/BlueOS/releases/tag/v1.1-husky) и сверьте суммы с `SHA256SUMS`.

## Чистая установка

1. **Разблокировка загрузчика** (пропустите, если уже разблокирован): включите **Заводская разблокировка (OEM unlocking)** и **Отладка по USB** в параметрах разработчика, выполните `adb reboot bootloader` и `fastboot flashing unlock`. Подтвердите на экране (данные сотрутся).
2. **Прошивка BlueOS Recovery:** в Fastboot (**Громкость вниз + Питание**) выполните по порядку:
   ```cmd
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash vendor_kernel_boot vendor_kernel_boot.img
   fastboot reboot bootloader
   fastboot flash vendor_boot vendor_boot.img
   ```
   Выберите **Recovery Mode** кнопками громкости и подтвердите кнопкой питания.
3. **Сброс данных и прошивка системы:**
   - В Recovery: **Factory reset → Format data / factory reset** → подтвердите.
   - Назад → **Apply update → Apply from ADB**, затем выполните:
     ```cmd
     adb sideload BlueOS-1.1-husky-20261218.zip
     ```
   - Индикатор на ПК обычно останавливается на **47 %** — дождитесь завершения `Step 1/2` и `Step 2/2` на экране телефона. Если Recovery спросит о доп. архивах, нажмите **No** (Google Play уже встроен).
   - Выберите **Reboot system now**. Первая загрузка занимает 2–4 минуты.

## Обновление

С уже установленной BlueOS на Pixel 8 Pro можно обновиться **без сброса данных** через **Настройки → Система → Обновление системы** (OTA или локальный ZIP) либо через `adb sideload BlueOS-1.1-husky-20261218.zip` в BlueOS Recovery.

> **Примечание для root (KernelSU / Magisk):** на Pixel 8 Pro патчится `init_boot.img` (лежит в релизе).

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
