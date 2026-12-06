FLINT TOOLS — мод для Forge 1.20.1
====================================

Что делает:
- добавляет 5 кремниевых инструментов: меч, кирку, топор, лопату, мотыгу;
  характеристики между деревом и камнем, но прочнее обоих (180 использований)
- кремниевая кирка добывает руды уровня камня (железо и выше)
- убирает крафты всех деревянных инструментов (в верстаке их собрать нельзя;
  из сундуков и у жителей они остаются)

СБОРКА
------
1. Установи JDK 17 (Temurin: adoptium.net).

2. Скачай Forge MDK 1.20.1 с files.minecraftforge.net
   (кнопка «Download Recommended Mdk»).

3. Из архива MDK скопируй в ЭТУ папку (рядом с build.gradle):
   - gradlew
   - gradlew.bat
   - папку gradle/ (в ней gradle-wrapper.jar и gradle-wrapper.properties)
   Можно и gradle.properties из MDK — не помешает.

4. Открой терминал в этой папке и запусти:
   Windows:        gradlew build
   Linux/Mac:      ./gradlew build

   Первый запуск скачивает зависимости — несколько минут.

5. Готовый мод: build/libs/flinttools-1.0.0.jar
   Кинь его в папку mods (профиль Forge 1.20.1).

Тест без сборки: gradlew runClient — запустит игру с модом из исходников.

СТРУКТУРА
---------
src/main/java/com/example/flinttools/
    FlintTools.java      — входная точка мода
    ModTiers.java        — материал «кремний» (прочность, скорость, урон)
    ModItems.java        — регистрация 5 предметов
    RecipeRemoval.java   — удаление крафтов деревянных инструментов
src/main/resources/
    META-INF/mods.toml   — метаданные мода
    data/flinttools/recipes/ — крафты кремниевых инструментов
    assets/flinttools/   — модели, текстуры, переводы

Менять характеристики — ModTiers.java (прочность, скорость, урон).
Менять урон отдельных инструментов — ModItems.java (числа в конструкторах).
