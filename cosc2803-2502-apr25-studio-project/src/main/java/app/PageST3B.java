package app;

import java.util.ArrayList;
import io.javalin.http.Context;
import io.javalin.http.Handler;

public class PageST3B implements Handler {

    public static final String URL = "/page3B.html";

    @Override
    public void handle(Context context) throws Exception {
        String html = "";

        html += """
        <html>
        <head>
            <title>Climate Metric Similarities</title>
            <link rel=\"stylesheet\" type=\"text/css\" href=\"common.css\" />
            <link rel='icon' type='image/x-icon' href='icon.png'>
            <style>
                input, select { width: 100%; margin-bottom: 10px; }
                .formContent { padding-left: 10px; }
            </style>
        </head>
        <body>
        <header>
            <h1><a id=\"logo\" href=\"/\"><b>HAK</b>Weather</a></h1>
            <nav>
                <div class=\"dropdown\">
                    <button class=\"dropdownButton\">About</button>
                    <ul class=\"dropdownLinks\">
                        <li><a href=\"mission.html\">Mission Statement</a></li>
                        <li><a href=\"equipment.html\">Summary of Dataset</a></li>
                    </ul>
                </div>
                <div class=\"dropdown\">
                    <button class=\"dropdownButton\">Climate</button>
                    <ul class=\"dropdownLinks\">
                        <li><a href=\"page2A.html\">Climate By Weather Station</a></li>
                        <li><a href=\"page2B.html\">Climate Change by Metrics</a></li>
                        <li><a href=\"page2C.html\">Threats to Data Quality</a></li>
                    </ul>
                </div>
                <div class=\"dropdown\" style=\"background-color: #2F3E20;\">
                    <button class=\"dropdownButton\" style=\"color: white;\">Similarities and Impacts</button>
                    <ul class=\"dropdownLinks\">
                        <li><a href=\"page3A.html\">Similarities in Weather Stations</a></li>
                        <li style=\"background-color: #2F3E20;\"><a href=\"page3B.html\">Similarities in Metrics</a></li>
                        <li><a href=\"page3C.html\">Impact of Metrics on Other Metrics</a></li>
                    </ul>
                </div>
            </nav>
        </header>
        <div class=\"header\">
            <h1>Climate Metric Similarities</h1>
        </div>
        <div class=\"content\">
            <div class=\"breadcrumbContainer\">
                <div class=\"breadcrumb\" style=\"width: 25%;\">
                    <p><a href=\"/\">Homepage</a> > <a href=\"page3B.html\">Climate Metric Similarities</a></p>
                </div>
            </div>
            <div class=\"pageContent\">
                <div class=\"searchForm\">
                    <div class=\"heading\"><h2>Search Form</h2></div>
                    <div class=\"formContent\">
                        <form action=\"/page3B.html\" method=\"POST\">
                            <label for=\"climateMetric\">Reference Climate Metric:</label><br>
                            <select id=\"climateMetric\" name=\"climateMetric\">
        """;
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<rowData> metrics = jdbc.getMetricList();
        for (rowData row : metrics) {
            html += "<option value=\"" + row.getColumn1() + "\">" + row.getColumn2() + "</option>";
        }
        html += """
                            </select><br><br>
                            <label for=\"numMetrics\">Number of Climate Metrics:</label><br>
                            <input type=\"number\" id=\"numMetrics\" name=\"numMetrics\"><br><br>
                            <label for=\"startDate1\">First Time Period:</label><br>
                            <input type=\"date\" id=\"startDate1\" name=\"startDate1\" min=\"1970-01-01\" max=\"2020-12-31\"> to <input type=\"date\" id=\"endDate1\" name=\"endDate1\" min=\"1970-01-01\" max=\"2020-12-31\"><br><br>
                            <label for=\"startDate2\">Second Time Period:</label><br>
                            <input type=\"date\" id=\"startDate2\" name=\"startDate2\" min=\"1970-01-01\" max=\"2020-12-31\"> to <input type=\"date\" id=\"endDate2\" name=\"endDate2\" min=\"1970-01-01\" max=\"2020-12-31\"><br><br>
                            <label for=\"timeInterval\">Time Period:</label><br>
                            <select name=\"timeInterval\" id=\"timeInterval\">
                                <option value=\"Quarter\">Quarter</option>
                                <option value=\"Year\">Year</option>
                                <option value=\"HalfDecade\">Half-Decade</option>
                            </select><br><br>
                            <input type=\"submit\" value=\"Submit\" style=\"width: 50%; margin: auto; display: block;\">
                            <br>
                            <input type=\"reset\" value=\"Clear Form\" class=\"searchFormButton\" style=\"width: 50%; margin: auto; display: block;\">
                        </form>
                    </div>
                </div>
                <div class=\"tableGroup\">
                    <div class=\"tableContainer\">
                        <div class=\"heading\"><h2>Similar Climate Metrics</h2></div>
                        <div class=\"table\">
        """;

        String metric = context.formParam("climateMetric");
        String numMetricsStr = context.formParam("numMetrics");
        String start1 = context.formParam("startDate1");
        String end1 = context.formParam("endDate1");
        String start2 = context.formParam("startDate2");
        String end2 = context.formParam("endDate2");
        String interval = context.formParam("timeInterval");

        if (metric != null && numMetricsStr != null && start1 != null && end1 != null && start2 != null && end2 != null && interval != null) {
            int numMetrics = Integer.parseInt(numMetricsStr);
            ArrayList<rowData> data = jdbc.getSimilarMetricsOverTwoPeriods(metric, numMetrics, start1, end1, start2, end2, interval);

            html += "<table><tr><th>Metric</th><th>Total (Period 1)</th><th>Total (Period 2)</th><th>% Change</th><th>Difference from " + metric + "</th></tr>";
            for (rowData row : data) {
                html += "<tr><td>" + row.getColumn1() + "</td><td>" + row.getColumn2() + "</td><td>" + row.getColumn3() + "</td><td>" + row.getColumn4() + "%</td><td>" + row.getColumn5() + "%</td></tr>";
            }
            html += "</table>";
        } else {
            html += "<h4><i>Search results will appear here</i></h4>";
        }

        html += """
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <footer>
            <div class=\"footerColumn\">
                <a href=\"/\">Homepage</a><br><br>
                <a href=\"mission.html\">Mission Statement</a><br><br>
                <a href=\"equipment.html\">Summary of Dataset</a>
            </div>
            <div class=\"footerColumn\">
                <a href=\"page2A.html\">Climate by Weather Station</a><br><br>
                <a href=\"page2B.html\">Climate by Climate Metrics</a><br><br>
                <a href=\"page2C.html\">Threats to Climate Data Quality</a>
            </div>
            <div class=\"footerColumn\">
                <a href=\"page3A.html\">Similarities of Stations</a><br><br>
                <a href=\"page3B.html\">Similarities in Metrics</a><br><br>
                <a href=\"page3C.html\">Impact of Metrics on Other Metrics</a>
            </div>
        </footer>
        </body>
        </html>
        """;

        context.html(html);
    }
}
