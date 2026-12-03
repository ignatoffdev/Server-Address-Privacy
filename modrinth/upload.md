# Загрузка на Modrinth: шпаргалка

## 1. Создание проекта (Create a project)

| Поле | Что вписать |
|---|---|
| Project type | Mod |
| Name | `Server Address Privacy` |
| URL | `server-address-privacy` |
| Summary | `Hides the server IP in the Edit Server screen behind an eye toggle. For streamers and content creators.` |
| Visibility | на ваше усмотрение (можно сначала Draft, публикация после проверки) |

## 2. Настройки проекта

- **Description**: вставить целиком `modrinth/description.md`.
- **Icon**: `src/main/resources/assets/server-address-privacy/icon.png` (128×128).
- **Categories**: `Utility` (основная), `Social` (дополнительная). Обе категории реально есть в списке Modrinth, проверено через официальный API.
- **Environments**: Client side: **Required**, Server side: **Unsupported**. В новом интерфейсе это вариант «Client-side only».
- **License**: `MIT`.
- **Links**:
  - Source code: `https://github.com/ignatoffdev/Server-Address-Privacy`
  - Issue tracker: `https://github.com/ignatoffdev/Server-Address-Privacy/issues`
  - Сайт и Discord не заполнять.
- **Gallery**: два скриншота, см. раздел 4.

## 3. Версия (Versions → Create a version)

| Поле | Что вписать |
|---|---|
| File | `build/libs/server-address-privacy-1.0.0+mc26.2-26.3.jar` (основной jar, **не** `-sources.jar`) |
| Version number | `1.0.0` |
| Version title | `1.0.0` |
| Release channel | Release |
| Loaders | Fabric |
| Game versions | `26.2`, `26.3` |
| Dependencies | Fabric API (`fabric-api`), **Required** |
| Changelog | вставить `modrinth/changelog.md` |

Modrinth может сам подставить загрузчик и версии игры из `fabric.mod.json`. Проверьте, что выбраны ровно 26.2 и 26.3.

## 4. Что сделать самому

1. Проверить мод в игре на 26.2 и 26.3 (сценарий есть в отчёте).
2. Снять два скриншота окна «Настроить сервер»:
   - режим «скрыто»: звёздочки и закрытый глаз;
   - режим «показано»: открытый глаз и адрес. Возьмите заглушку вроде `example.com` или `127.0.0.1`, **не настоящий IP**.
3. Загрузить скриншоты в Gallery, первый отметить как Featured.
4. Заполнить проект и версию по таблицам выше и отправить на модерацию.
5. После публикации вписать ссылку на Modrinth в `README.md` и `README_RU.md` вместо `<MODRINTH_LINK>`.
