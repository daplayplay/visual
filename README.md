# Visuals Mod (Fabric 1.21.11)

Клиентский мод **Visuals** для **Minecraft 1.21.11** (Fabric Loader, Fabric API, Java 21).

## Открытие меню
Нажмите **Right Shift** в игре (клавишу можно переназначить в настройках управления).

## Категории
- **General** — глобальное включение, плавность анимаций, сохранение конфига.
- **View Model** — позиция (`X/Y/Z`), вращение, масштаб правой/левой руки и положение щита.
- **Sky** — кастомное небо, пресеты (`GRADIENT`, `RGB`, `SUNSET`, `NIGHT`, `NEBULA`), звёзды, метеоры, настройки по измерениям.
- **Glint** — настройка цвета, режима (`STATIC`/`RAINBOW`/`GRADIENT`), скорости и прозрачности зачарованного блеска.
- **Particles** — выбор стиля (`HEART`, `STAR`, `SPARK`, `CRITICAL`, `TOTEM`), размера и количества.
- **World** — визуальное время суток, туман, погода, цвет воды и листвы.
- **HUD** — кастомный прицел (`CROSS`, `DOT`, `CIRCLE`, `DIAMOND`), прозрачность интерфейса.
- **Colors** — встроенный `ColorEditorScreen` с HEX, выбором режима, скоростью и live-превью.
- **Profiles** — сохранение, загрузка и удаление профилей в `config/visuals_profiles/`.

## Сборка
```bash
gradle build
```
Готовый JAR появится в `build/libs/`. Также настроен GitHub Actions (`.github/workflows/build.yml`).

## Установка
1. Установите **Fabric Loader** и **Fabric API** для Minecraft 1.21.11.
2. Поместите собранный JAR в папку `.minecraft/mods/`.
3. На сервер устанавливать не требуется (client-only).
