package app;

import java.util.ArrayList;
import java.util.HashMap;
import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageST2B implements Handler {

    public static final String URL = "/page2B.html";

    @Override
    public void handle(Context context) throws Exception {
        String html = "<html>";

        html += "<head>" +
                "<title>Climate by Station</title>" +
                "<link rel=\"stylesheet\" type=\"text/css\" href=\"common.css\" />" +
                "<link rel='icon' type='image/x-icon' href='icon.png'>" +
                "</head>";

        html += "<body>";

        html += "<header>" +
                "<h1><a id=\"logo\" href=\"/\"><b>HAK</b>Weather</a></h1>" +
                "<nav>" +
                "<div class=\"dropdown\">" +
                "<button class=\"dropdownButton\">About</button>" +
                "<ul class=\"dropdownLinks\">" +
                "<li><a href=\"mission.html\">Mission Statement</a></li>" +
                "<li><a href=\"equipment.html\">Summary of Dataset</a></li>" +
                "</ul></div>" +
                "<div class=\"dropdown\" style=\"background-color: #2F3E20;\">" +
                "<button class=\"dropdownButton\" style=\"color: white;\">Climate</button>" +
                "<ul class=\"dropdownLinks\">" +
                "<li><a href=\"page2A.html\">Climate By Weather Station</a></li>" +
                "<li style=\"background-color:#2F3E20;\"><a href=\"page2B.html\">Climate Change by Metrics</a></li>" +
                "<li><a href=\"page2C.html\">Threats to Data Quality</a></li>" +
                "</ul></div>" +
                "<div class=\"dropdown\">" +
                "<button class=\"dropdownButton\">Similarities and Impacts</button>" +
                "<ul class=\"dropdownLinks\">" +
                "<li><a href=\"page3A.html\">Similarities in Weather Stations</a></li>" +
                "<li><a href=\"page3B.html\">Similarities in Metrics</a></li>" +
                "<li><a href=\"page3C.html\">Impact of Metrics on Other Metrics</a></li>" +
                "</ul></div>" +
                "</nav></header>";

        html += "<div class=\"header\"><h1>Climate Change by Climate Metrics</h1></div>";
        html += "<div class=\"content\">";
        html += "<div class=\"breadcrumbContainer\"><div class=\"breadcrumb\" style=\"width: 25%;\"><p><a href=\"/\">Homepage</a> > <a href=\"page2B.html\">Climate Change by Climate Metrics</a></p></div></div>";

        html += "<div class=\"pageContent\">";

        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<rowData> metricOptions = jdbc.getMetricList();

        // Group metrics based on plain language categories
        HashMap<String, ArrayList<rowData>> groupedMetrics = new HashMap<>();
        groupedMetrics.put("Temperature Metrics", new ArrayList<>());
        groupedMetrics.put("Humidity Metrics", new ArrayList<>());
        groupedMetrics.put("Cloud & Sunlight Metrics", new ArrayList<>());
        groupedMetrics.put("Rainfall & Precipitation Metrics", new ArrayList<>());
        groupedMetrics.put("Other", new ArrayList<>());

        for (rowData row : metricOptions) {
            String label = row.getColumn2().toLowerCase();
            if (label.contains("temp")) {
                groupedMetrics.get("Temperature Metrics").add(row);
            } else if (label.contains("humid")) {
                groupedMetrics.get("Humidity Metrics").add(row);
            } else if (label.contains("cloud") || label.contains("sun")) {
                groupedMetrics.get("Cloud & Sunlight Metrics").add(row);
            } else if (label.contains("rain") || label.contains("precip")) {
                groupedMetrics.get("Rainfall & Precipitation Metrics").add(row);
            } else {
                groupedMetrics.get("Other").add(row);
            }
        }

        html += "<div class=\"searchForm\">" +
                "<div class=\"heading\"><h2>Search Form</h2></div>" +
                "<div class=\"formContent\">" +
                "<form action='/page2B.html' method='POST'>" +
                "<label for=\"metric\">Climate Metric:</label><br>" +
                "<select id=\"metric\" name=\"metric\">";

        for (String group : groupedMetrics.keySet()) {
            html += "<optgroup label='" + group + "'>";
            for (rowData row : groupedMetrics.get(group)) {
                html += "<option value='" + row.getColumn1() + "'>" + row.getColumn2() + "</option>";
            }
            html += "</optgroup>";
        }

        html += "</select><br><br>" +
                "<label for=\"startID\">Station ID range:</label><br><input type=\"number\" id=\"startID\" name=\"startID\" required> to <input type=\"number\" id=\"endID\" name=\"endID\" required><br><br>" +
                "<label for=\"startDate\">Date range:</label><br><input type=\"date\" id=\"startDate\" name=\"startDate\" required min=\"1970-01-01\" max=\"2020-12-31\"> to <input type=\"date\" id=\"endDate\" name=\"endDate\" required min=\"1970-01-01\" max=\"2020-12-31\"><br><br>" +
                "<label for=\"stateTer\">State:</label><br><select id=\"stateTer\" name=\"stateTer\">" +
                "<option value=\"VIC\">Victoria</option><option value=\"N.S.W.\">New South Wales</option><option value=\"N.T.\">Northern Territory</option><option value=\"QLD\">Queensland</option><option value=\"W.A.\">Western Australia</option><option value=\"S.A.\">South Australia</option><option value=\"TAS\">Tasmania</option><option value=\"A.A.T.\">Australian Antarctic Territory</option><option value=\"A.E.T.\">Australian External Territories</option>" +
                "</select><br><br>" +
                "<input type=\"submit\" value=\"Submit\" style=\"width: 50%; margin: auto; display: block;\">" +
                "<br><input type=\"reset\" value=\"Clear Form\" class=\"searchFormButton\" style=\"width: 50%; margin: auto; display: block;\"><br><br></form></div></div>";

        html += "<div class='tableGroup'><div class='tableContainer'><div class='heading'><h2>Climate Metrics</h2></div><div class='table'>";

        String metric = context.formParam("metric");
        String state = context.formParam("stateTer");
        String startID = context.formParam("startID");
        String endID = context.formParam("endID");
        String startDate = context.formParam("startDate");
        String endDate = context.formParam("endDate");

        if (metric != null && state != null && startID != null && endID != null && startDate != null && endDate != null) {
            ArrayList<rowData> metricRows = jdbc.getDataByMetric(state, metric, startID, endID, startDate, endDate, "avg desc");
            ArrayList<rowData> stateRows = jdbc.getStateData(state, metric, "avg desc");

            html += "<table><tr><th>Station ID</th><th>Date</th><th>" + metric + "</th></tr>";
            for (rowData row : metricRows) {
                html += "<tr><td>" + row.getColumn1() + "</td><td>" + row.getColumn2() + "</td><td>" + row.getColumn3() + "</td></tr>";
            }
            html += "</table>";

            html += "</div></div><div class='tableContainer'><div class='heading'><h2>Metric by State</h2></div><div class='table'>";
            html += "<table><tr><th>State</th><th>Metric</th><th>Average Value</th></tr>";

            for (rowData row : stateRows) {
                html += "<tr><td>" + row.getColumn1() + "</td><td>" + row.getColumn2() + "</td><td>" + row.getColumn3() + "</td></tr>";
            }
            html += "</table>";
        } else {
            html += "<h4><i>Search results will appear here</i></h4>";
        }

        html += "</div></div></div></div>";
        html += "</div>";
        html += "<footer><div class=\"footerColumn\"><a href=\"/\">Homepage</a><br><br><a href=\"mission.html\">Mission Statement</a><br><br><a href=\"equipment.html\">Summary of Dataset</a></div>" +
                "<div class=\"footerColumn\"><a href=\"page2A.html\">Climate by Weather Station</a><br><br><a href=\"page2B.html\">Climate by Climate Metrics</a><br><br><a href=\"page2C.html\">Threats to Climate Data Quality</a></div>" +
                "<div class=\"footerColumn\"><a href=\"page3A.html\">Similarities of Stations</a><br><br><a href=\"page3B.html\">Similarities in Metrics</a><br><br><a href=\"page3C.html\">Impact of Metrics on Other Metrics</a></div></footer>";

        html += "</body></html>";

        context.html(html);
    }
}
