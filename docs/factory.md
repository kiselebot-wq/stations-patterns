# Шаблон Factory (вариант 5)

Диаграмма классов шаблона Factory на примере `StationFactory`.

```mermaid
classDiagram
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
    }

    class Factory {
        StationFactory
        +create(type, name) Station
    }

    class Product {
        Station
        -name: String
        -type: StationType
        -tracks: int
        +getName() String
        +getType() StationType
        +getTracks() int
    }

    Factory ..> Product : создаёт
    Factory ..> StationType : выбирает по
```

Роли: `StationFactory` — «Фабрика» (создаёт объект), `Station` — «Продукт» (создаваемый объект), `StationType` — параметр выбора нужного вида продукта.

Фрагмент кода (из `StationFactory.java`):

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

Признак: статический метод `create(...)` по параметру `type` выбирает, какой объект построить, и скрывает количество путей от вызывающего кода.

Зачем нужен здесь: `Main` и реестр создают станции через `StationFactory.create(...)`, не зная деталей инициализации; при изменении правил количества путей правится только фабрика.
