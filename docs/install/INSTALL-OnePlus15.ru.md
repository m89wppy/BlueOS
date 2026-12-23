# Установка BlueOS 1.1 на OnePlus 15 (`infiniti`, не проверена)

[English](INSTALL-OnePlus15.md) | **Русский**

> **Не проверена на устройстве:** сборка прошла проверки на ПК (подпись A/B OTA и `payload.bin`, контрольные суммы, AVB-образы), но **загрузка и работа на реальном OnePlus 15 ещё НЕ проверялись**. Ставьте на свой страх и риск и заранее сделайте резервную копию данных.

Модели **OnePlus 15 (`infiniti`):** `CPH2745`, `CPH2747`, `CPH2749`, `PLK110`. Google Play (MindTheGapps) и все 40 фирменных разделов `CPH2745_17.0.1.201(EX01)` уже включены.

## Склейка архива (> 2 ГБ)

Из-за лимита GitHub Releases (2 ГиБ на один файл) `BlueOS-1.1-infiniti-20261219.zip` разбит на части `.001` и `.002`. Скачайте обе части в одну папку и склейте **без распаковки**:

- **Windows (CMD):** `copy /b BlueOS-1.1-infiniti-20261219.zip.001+BlueOS-1.1-infiniti-20261219.zip.002 BlueOS-1.1-infiniti-20261219.zip`
- **Linux / macOS:** `cat BlueOS-1.1-infiniti-20261219.zip.001 BlueOS-1.1-infiniti-20261219.zip.002 > BlueOS-1.1-infiniti-20261219.zip`
- **7-Zip:** выберите `.001` → *Файл → Объединить файлы...*

Сверьте склеенный ZIP и образы `.img` с `SHA256SUMS`.

## Перед началом

1. **Сделайте резервную копию всех данных.** Разблокировка загрузчика и форматирование стирают память телефона.
2. На телефоне должен стоять официальный **OxygenOS / ColorOS на базе Android 17**. Для китайской версии (`PLK110`) требуется разрешение на разблокировку от OnePlus (см. [инструкцию LineageOS Wiki](https://wiki.lineageos.org/devices/infiniti/install/)).
3. Установите [Android Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (на Windows — также драйверы OnePlus / [Google USB Driver](https://developer.android.com/studio/run/win-usb)).

## Чистая установка

1. **Разблокировка загрузчика** (пропустите, если уже разблокирован): включите **Заводская разблокировка (OEM unlocking)** и **Отладка по USB**, выполните `adb reboot bootloader`, затем `fastboot flashing unlock` и подтвердите на экране.
2. **Прошивка BlueOS Recovery:** в Fastboot (**Громкость вверх + Громкость вниз + Питание**) выполните по порядку:
   ```cmd
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash init_boot init_boot.img
   fastboot flash vbmeta vbmeta.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot reboot bootloader
   fastboot flash recovery recovery.img
   ```
   Выберите **Recovery mode** кнопками громкости и подтвердите кнопкой питания.
3. **Сброс данных и прошивка системы:**
   - В Recovery: **Factory reset → Format data / factory reset** → подтвердите.
   - Назад → **Apply update → Apply from ADB**, затем выполните:
     ```cmd
     adb sideload BlueOS-1.1-infiniti-20261219.zip
     ```
   - Индикатор на ПК обычно останавливается на **47 %** — дождитесь завершения `Step 1/2` и `Step 2/2` на экране телефона. Если Recovery спросит о доп. архивах, нажмите **No** (Google Play уже встроен).
   - Выберите **Reboot system now**. О результатах теста сообщите в [Issues](https://github.com/m89wppy/BlueOS/issues).

> **Примечание для root (KernelSU / Magisk):** на OnePlus 15 используется `init_boot.img` (или GKI `boot.img` в зависимости от метода; оба есть в релизе).

[BlueOS by m89wppy](https://github.com/m89wppy/BlueOS)
