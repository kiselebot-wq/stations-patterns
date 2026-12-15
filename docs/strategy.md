# Шаблон Strategy (вариант 5)

Диаграмма классов шаблона Strategy на примере `ReportPrinter`.

```mermaid
classDiagram
    class Context {
        ReportPrinter
        -formats: Map~String, ReportFormat~
        +print(stations, format) String
    }

    class Strategy {
        <<interface>>
        ReportFormat
        +format(stations) String
    }

    class TextFormat
    class CsvFormat
    class HtmlFormat
    class XmlFormat

    Context o-- Strategy : использует по ключу
    Strategy <|.. TextFormat
    Strategy <|.. CsvFormat
    Strategy <|.. HtmlFormat
    Strategy <|.. XmlFormat
```

Роли: `ReportPrinter` — «Контекст», `ReportFormat` — «Стратегия», `TextFormat`, `CsvFormat`, `HtmlFormat`, `XmlFormat` — «Конкретные стратегии». Выбор стратегии выполняется по таблице `Map<String, ReportFormat>`.

Фрагмент кода (из `ReportPrinter.java`):

```java
ReportFormat reportFormat = formats.get(format);
if (reportFormat == null) {
    throw new IllegalArgumentException("Неизвестный формат: " + format);
}
return reportFormat.format(stations);
```

Признак: интерфейс с одним методом `format(List<Station>)` и несколько реализаций; вызывающий код не содержит цепочки `if`.

Зачем нужен здесь: новый формат добавляется отдельным классом и одной строкой в таблице форматов, не меняя `print`.
