# Установка BlueOS 1.0 на Xiaomi 12 Pro

[English](INSTALL-Xiaomi12Pro.md) | **Русский**

Инструкция для BlueOS 1.0 под **Xiaomi 12 Pro (`zeus`, модели 2201122G / 2201122C, Snapdragon 8 Gen 1)** из [релиза BlueOS 1.0 для Xiaomi 12 Pro](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-zeus). Google Play уже встроен.

> **Архив > 2 ГБ разделён на две части:** из-за лимита GitHub Releases (2 ГиБ на файл) `BlueOS-1.0-zeus-20261204.zip` разбит на `.001` и `.002`. Скачайте обе части в одну папку и склейте без распаковки:
> - **Windows (CMD):** `copy /b BlueOS-1.0-zeus-20261204.zip.001+BlueOS-1.0-zeus-20261204.zip.002 BlueOS-1.0-zeus-20261204.zip`
> - **Linux / macOS:** `cat BlueOS-1.0-zeus-20261204.zip.001 BlueOS-1.0-zeus-20261204.zip.002 > BlueOS-1.0-zeus-20261204.zip`
> - **7-Zip:** выберите `.001` → *Файл → Объединить файлы...*
>
> После объединения сверьте SHA-256 файла `BlueOS-1.0-zeus-20261204.zip` с `SHA256SUMS`.

## Прочитайте до начала
- **Без гарантий.** Прошивку вы ставите на свой риск. О багах BlueOS пишите сюда в Issues, а не в LineageOS.
- **Все данные сотрутся** при разблокировке загрузчика и форматировании. Заранее сохраните фото, переписки и коды 2FA.
- **Не блокируйте загрузчик**, пока стоит BlueOS — телефон перестанет загружаться.
- **Файлов игры в прошивке нет.** Персонажа, голоса и Лобби можно добавить прямо на телефоне: «Обои и стиль» → «Персонаж» → «Добавить файлы персонажа» ([ASSETS.ru.md](../ASSETS.ru.md)).

## Что скачать
| Файл | Зачем |
| --- | --- |
| `BlueOS-1.0-zeus-20261204.zip.001` + `.002` | сама прошивка (склеить в один `.zip`, не распаковывать) |
| `boot.img`, `dtbo.img`, `vendor_boot.img`, `recovery.img` | базовые образы и recovery BlueOS для первой установки |
| `SHA256SUMS` | контрольные суммы для проверки файлов |

## Подготовка
- На телефоне должна стоять заводская HyperOS на **Android 15** (требование LineageOS для `zeus`). Подробнее — в [справке LineageOS](https://wiki.lineageos.org/devices/zeus/install/).
- Разблокируйте загрузчик и установите [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` и `fastboot`).

## Чистая установка
1. Войдите в Fastboot (питание + громкость вниз), подключите USB и выполните `fastboot getvar product`. Продолжайте, только если ответ `zeus`.
2. Прошейте базовые образы и recovery:
   ```sh
   fastboot flash boot boot.img
   fastboot flash dtbo dtbo.img
   fastboot flash vendor_boot vendor_boot.img
   fastboot flash recovery recovery.img
   ```
3. Перезагрузитесь в Recovery: `fastboot reboot recovery` (или зажмите питание + громкость вверх до логотипа MI).
4. В Recovery выберите **Factory reset → Format data / factory reset** и подтвердите.
5. Выберите **Apply update → Apply from ADB** и выполните на компьютере:
   ```sh
   adb sideload BlueOS-1.0-zeus-20261204.zip
   ```
   Остановка на 47% или сообщение «failed to read command» — это нормально, если на телефоне написано, что установка завершена.
6. Выберите **Reboot system now**. Первая загрузка займёт несколько минут.

## Обновления
Новые версии BlueOS для `zeus` ставятся без сброса данных: recovery BlueOS → **Apply update → Apply from ADB** → `adb sideload <новый zip>`.

## Возврат на сток
Прошейте официальную fastboot-прошивку HyperOS для `zeus` и вашего региона через Mi Flash Tool. Блокировать загрузчик можно только после возврата на стоковую HyperOS.
