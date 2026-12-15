package by.bch.stations;

import java.util.List;

/** CSV-формат отчёта. */
public class CsvFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder();
        result.append("name;type;tracks\n");
        for (Station station : stations) {
            result.append(station.getName()).append(";").append(station.getType()).append(";")
                    .append(station.getTracks()).append("\n");
        }
        return result.toString();
    }
}
