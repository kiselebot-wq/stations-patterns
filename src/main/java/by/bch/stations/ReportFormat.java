package by.bch.stations;

import java.util.List;

/** Формат вывода отчёта о станциях. */
public interface ReportFormat {
    String format(List<Station> stations);
}
