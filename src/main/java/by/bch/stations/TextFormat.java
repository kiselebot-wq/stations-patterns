package by.bch.stations;

import java.util.List;

/** Текстовый формат отчёта. */
public class TextFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder();
        for (Station station : stations) {
            result.append(station.getName()).append(" - ").append(station.getTracks()).append(" путей\n");
        }
        return result.toString();
    }
}
