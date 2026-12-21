# Отчёт по лабораторной работе №10 (№5 в методичке)

**Тема:** шаблоны проектирования на готовом коде.
**Студент:** Киселев И. Д., вариант задания 5.

## 1. Найденные шаблоны

### Singleton — `Config`

```java
private static Config instance;
private Config() { }
public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}
```

Признак: закрытый конструктор, статическое поле `instance` и статический метод `getInstance()`. Нужен, чтобы настройки отделения железной дороги были доступны из любой части программы в единственном экземпляре. Неудобство: глобальное состояние усложняет тестирование и делает класс слабо связанным с вызывающим кодом.

### Factory — `StationFactory`

```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER:
            return new Station(name, type, 4);
        case FREIGHT:
            return new Station(name, type, 8);
        case SORTING:
            return new Station(name, type, 20);
    }
}
```

Признак: метод `create(...)` по параметру `type` выбирает, какой объект построить. От вызывающего кода скрыто количество путей и детали создания `Station`; при изменении правил правится фабрика.

### Observer — `StationRegistry` и `StationListener`

```java
private final List<StationListener> listeners = new ArrayList<>();
public void subscribe(StationListener listener) { listeners.add(listener); }
for (StationListener listener : listeners) {
    listener.stationAdded(station);
}
```

Признак: список подписчиков, метод `subscribe()` и цикл оповещения. Издатель — `StationRegistry`, подписчик — `StationListener` (в `Main` подписчиком выступает лямбда, печатающая название новой станции). Реестр не знает, кто именно реагирует на событие.

### Strategy — `TariffStrategy`, `StandardTariff`, `DiscountTariff`, `TariffCalculator`

```java
public interface TariffStrategy {
    double cost(int wagons);
}
calculator.setStrategy(new DiscountTariff());
return strategy.cost(wagons);
```

Признак: интерфейс с одним методом и несколько реализаций; контекст `TariffCalculator` вызывает выбранную стратегию, не зная формулы расчёта. Чтобы добавить тариф, достаточно нового класса, реализующего `TariffStrategy`.

## 2. Диаграммы классов

Для варианта 5 построены две диаграммы в формате Mermaid:

- `docs/factory.md` — Factory (`StationFactory` → `Station`);
- `docs/strategy.md` — Strategy (`ReportPrinter` → `ReportFormat` → конкретные форматы).

## 3. Улучшение кода

В `ReportPrinter` цепочка `if/else if` по формату заменена шаблоном Strategy:

- добавлен интерфейс `ReportFormat` с методом `format(List<Station>)`;
- существующие ветки вынесены в `TextFormat`, `CsvFormat`, `HtmlFormat` без изменения их вывода;
- выбор реализации выполняется через `Map<String, ReportFormat>` в конструкторе `ReportPrinter`;
- неизвестный формат по-прежнему выбрасывает `IllegalArgumentException`.

Существующие тесты `ReportPrinterTest` остались без изменений и проходят.

## 4. Расширение программы

Для варианта 5 добавлен формат `xml`: класс `XmlFormat` формирует корневой элемент `<stations>` и элементы `<station name="..." type="..." tracks="..." />`. Новый формат зарегистрирован одной строкой `formats.put("xml", new XmlFormat())`; код уже существующих форматов не тронут. Добавлен один тест `xmlFormat()`, проверяющий точный вывод для станции «Речица».

## 5. Итог

**Что дал шаблон по сравнению с цепочкой `if`:** каждая ветка стала отдельным классом, поэтому новый формат добавляется без правки метода `print` и без риска сломать соседние форматы. Уменьшилась длина метода, исчезла дублируемая проверка формата, код стал легче читать и тестировать. Выбор реализации по `Map` работает быстрее длинной цепочки сравнений и делает поведение программы прозрачнее. Все тесты (12) проходят, в том числе прежние 11 тестов шаблона без изменений.
