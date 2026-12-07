# Установка BlueOS 1.0 на Redmi Note 8 / 8T

[English](INSTALL-RedmiNote8.md) | **Русский**

Инструкция для унифицированной сборки BlueOS 1.0 под **Xiaomi Redmi Note 8 (`ginkgo`)** и **Xiaomi Redmi Note 8T (`willow`, с NFC)** из [релиза BlueOS 1.0 для Redmi Note 8 / 8T](https://github.com/m89wppy/BlueOS/releases/tag/v1.0-ginkgo). Google Play уже встроен.

## Прочитайте до начала
- **Без гарантий.** Прошивку вы ставите на свой риск. О багах BlueOS пишите сюда в Issues, а не в LineageOS.
- **Все данные сотрутся** при разблокировке загрузчика и форматировании. Заранее сохраните фото, переписки и коды 2FA.
- **Не блокируйте загрузчик**, пока стоит BlueOS — телефон перестанет загружаться.
- **Файлов игры в прошивке нет.** Персонажа, голоса и Лобби можно добавить прямо на телефоне: «Обои и стиль» → «Персонаж» → «Добавить файлы персонажа» ([ASSETS.ru.md](../ASSETS.ru.md)).

## Что скачать
| Файл | Зачем |
| --- | --- |
| `BlueOS-1.0-ginkgo-20261203.zip` | сама прошивка (не распаковывать) |
| `recovery.img` | recovery BlueOS |
| `dtbo.img`, `vbmeta.img` | отдельные копии (также прошиваются автоматически при sideload) |
| `SHA256SUMS` | контрольные суммы для проверки файлов |

Проверка: Windows PowerShell `Get-FileHash .\BlueOS-1.0-ginkgo-20261203.zip`, Linux/macOS `sha256sum -c SHA256SUMS`.

## Подготовка
- На телефоне должна стоять последняя заводская прошивка MIUI на **Android 11** именно для вашей модели (`willow` для Redmi Note 8T, `ginkgo` для Redmi Note 8) и региона. Подробнее — в [справке LineageOS](https://wiki.lineageos.org/devices/ginkgo/install/variant2/).
- Разблокируйте загрузчик и установите [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools) (`adb` и `fastboot`).

## Чистая установка
1. Войдите в Fastboot (питание + громкость вниз), подключите USB и выполните `fastboot getvar product`. Продолжайте, только если ответ `ginkgo` или `willow`.
2. Прошейте recovery BlueOS:
   ```sh
   fastboot flash recovery recovery.img
   ```
3. Сразу загрузитесь в Recovery: зажмите питание + громкость вверх, после логотипа MI отпустите питание и держите громкость вверх до экрана Recovery.
4. В Recovery выберите **Factory reset → Format data / factory reset** и подтвердите.
5. Выберите **Apply update → Apply from ADB** и выполните на компьютере:
   ```sh
   adb sideload BlueOS-1.0-ginkgo-20261203.zip
   ```
   Остановка на 47% или сообщение «failed to read command» — это нормально, если на телефоне написано, что установка завершена.
6. Выберите **Reboot system now**. Первая загрузка займёт несколько минут.

## Обновления
Новые версии BlueOS для `ginkgo` / `willow` ставятся без сброса данных: recovery BlueOS → **Apply update → Apply from ADB** → `adb sideload <новый zip>`.

## Возврат на сток
Прошейте официальную fastboot-прошивку MIUI для вашей модели (`ginkgo` или `willow`) и региона через Mi Flash Tool. Блокировать загрузчик можно только после возврата на стоковую MIUI.
