package by.bch.stations;

import java.util.List;

/** XML-формат отчёта: элементы station с атрибутами name, type, tracks. */
public class XmlFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder();
        result.append("<stations>\n");
        for (Station station : stations) {
            result.append("<station name=\"").append(station.getName())
                    .append("\" type=\"").append(station.getType())
                    .append("\" tracks=\"").append(station.getTracks())
                    .append("\" />\n");
        }
        result.append("</stations>\n");
        return result.toString();
    }
}
