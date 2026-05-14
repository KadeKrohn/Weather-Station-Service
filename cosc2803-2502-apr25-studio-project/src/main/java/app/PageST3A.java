package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.ResultSet;
// import java.sql.SQLException;
// import java.sql.Statement;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageST3A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Similarities in Stations</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='icon' type='image/x-icon' href='icon.png'>";

        html = html + """
               <style>
                    input {
                        width: 100%;
                    }

                    select {
                        width: 100%;
                    }

                    .twoFields {
                        width: 100%; 
                    }

                    .formContent {
                        padding-left: 10px;
                    }
               </style>
        """;
        html = html + "</head>";

        // Add the body
        html = html + "<body>";

        // Add the topnav
        // This uses a Java v15+ Text Block
        html = html + """
        <header>
        <h1><a id=logo href="/" id='logo'><b>HAK</b>Weather</a></h1>

		<nav>
			<div class= 'dropdown'>
				<button class = 'dropdownButton'>About</button>
				<ul class = 'dropdownLinks'>
					<li><a href="mission.html">Mission Statement</a></li>
					<li><a href="equipment.html">Summary of Dataset</a></li>
				</ul>
			</div>
	
			<div class= 'dropdown'>
				<button class = 'dropdownButton'>Climate</button>
				<ul class = 'dropdownLinks'>
					<li><a href="page2A.html">Climate By Weather Station</a></li>
					<li><a href="page2B.html">Climate Change by Metrics</a></li>
					<li><a href="page2C.html">Threats to Data Quality</a></li>
				</ul>
			</div>

			<div class= 'dropdown' style='background-color: #2F3E20;'>
				<button class = 'dropdownButton' style='color: white;'>Similarities and Impacts</button>
				<ul class = 'dropdownLinks'>
					<li style='background-color: #2F3E20;'><a href="page3A.html">Similarities in Weather Stations</a></li>
					<li><a href="page3B.html">Similarities in Metrics</a></li>
					<li><a href="page3C.html">Impact of Metrics on Other Metrics</a></li>
				</ul>
			</div>
			<div style ='display: inline-block;'></div>
		</nav>
        </header>
        """;


        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Similarities Between Weather Stations</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <div class='breadcrumbContainer'>
                <div class='breadcrumb' style='width: 23%;'>
                    <p><a href='/'>Homepage</a>
                    > 
                    <a href='page3A.html'>Similarities between Stations</a></p>
                </div>
            </div>

            <div class='pageContent'>

                <div class='searchForm' style='width: 23%;'>
                    <div class='heading'><h2>Search Form</h2></div>
                    <div class='formContent'>
                        <form action='/page3A.html' method='POST'>
                            <label for="startDateRange1">Date Range (1st Interval):</label> <br>
                            <div class='twoFields' style='width: 100%;'>
                                <input type="date" id="startDateRange1" name="startDateRange1" min='1970-01-01' max='2020-12-31' style='width: 50%;' required> 

                                <p style='padding-left: 5px; padding-right: 5px;'>to</p>

                                <input type="date" id="endDateRange1" name="endDateRange1" min='1970-01-01' max='2020-12-31' style='width: 50%;' required> 
                            </div>

                            <br><br>

                            <label for="startDateRange2">Date Range (2nd Interval):</label> <br>
                            <div class='twoFields' style='width: 100%;'>
                                <input type="date" id="startDateRange2" name="startDateRange2" min='1970-01-01' max='2020-12-31' style='width: 50%;' required> 

                                <p style='padding-left: 5px; padding-right: 5px;'>to</p>

                                <input type="date" id="endDateRange2" name="endDateRange2" min='1970-01-01' max='2020-12-31' style='width: 50%;' required> 
                            </div>

                            <br><br>

                            <label for="timeInterval">Time Interval to Display:</label> <br> 
                            <select name='timeInterval' id='timeInterval' required>
                                <option value='Quarter'>Quarter</option>
                                <option value='HalfYear'>Half-Year</option>
                                <option value='Year'>Year</option>
                                <option value='HalfDecade'>Half-Decade</option>
                                <option value='Decade'>Decade</option>
                            </select>
                            
                            <br><br>

                            <label for="refStation">Reference Station Name:</label> <br>
                            <select id="refStation" name="refStation" required>

                            """;
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<rowData> rows = jdbc.getLocations();

            for (rowData row : rows){
                html = html + "<option value = '" + row.getColumn1() + "'>" + row.getColumn1() + "</option>";
            }
        html = html +   """
                            </select>
                             
                            
                            <br><br>

                            <label for="numStations">Number of Stations to Search:</label> <br>
                            <input type="number" id="numStations" name="numStations" required> 

                            <br><br>
                    
                            <label for="climateMetric">Climate Metric:</label> <br>
                            <select id="climateMetric" name="climateMetric" required>
                            """;

        ArrayList<rowData> metrics = jdbc.getMetricList();

        for (rowData row : metrics){
                html = html + "<option value = '" + row.getColumn1() + "'>" + row.getColumn2() + "</option>";
            }

        html = html +   """
                            </select>
                            
                            <br><br>

                            <label for="stateTer">State or Territory:</label> <br>
                            <select id="stateTer" name="stateTer">
                                <option value="VIC">Victoria</option>
                                <option value="N.S.W.">New South Wales</option>
                                <option value="N.T.">Northern Territory</option>
                                <option value="QLD">Queensland</option>
                                <option value="W.A.">Western Australia</option>
                                <option value="S.A.">South Australia</option>
                                <option value="TAS">Tasmania</option>
                                <option value="A.A.T.">Australian Antarctic Territory</option>
                                <option value="A.E.T.">Australian External Territories</option>
                            </select> 

                        </div>
                            
                            <input type="submit" value="Submit" style="width: 50%; margin: auto; display: block;">
                            <br>
                            <input type="reset" value="Clear Form" class="searchFormButton" style="width: 50%; margin: auto; display: block;">
                        <form>
                    <br><br>
                </div>

                <div class='tableGroup'>

                    <div class='tableContainer' style='max-width: 100%;'>
                        <div class='heading'><h2>Weather Stations with Similar Measurements</h2></div>
                        
                        <div class='table'>     
                        """;

                        //removed the sort because it's not expressly mentioned in the 3a requirements
                        //AND the table is already sorted in what is closest in similarity to refStation
                        // <label for="sort">Sort Table by:</label> <br>
                        //     <select>
                        //         <option>Station Name (Ascending)</option>
                        //         <option>Station Name (Descending)</option>
                        //         <option>Metric (Ascending)</option>
                        //         <option>Metric (Descending)</option>
                        //         <option>Change (Ascending)</option>
                        //         <option>Change (Descending)</option>
                        //         <option>Difference (Ascending)</option>
                        //         <option>Difference (Descending)</option>
                        //     </select>

        String startDate1 = context.formParam("startDateRange1");
        String endDate1 = context.formParam("endDateRange1");
        String startDate2 = context.formParam("startDateRange2");
        String endDate2 = context.formParam("endDateRange2");
        String timeInterval = context.formParam("timeInterval");
        String refStation = context.formParam("refStation");
        String numStationsStr = context.formParam("numStations");
        String metric = context.formParam("climateMetric");
        String stateTer = context.formParam("stateTer");
        
        if (startDate1 == null) { 
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h4><i>Search results will appear here</i></h4>";
        } else {
            //random assignment. this gets fixed in the if statement
            int numStations = 3;
            if (numStationsStr != null) {
                numStations = Integer.parseInt(numStationsStr);
            }
            html = html + outputStationData(startDate1, endDate1, startDate2, endDate2, timeInterval, refStation, numStations, metric, stateTer);
        }


        html = html + """
                        </div>
                    </div>


                </div>

            </div>
        """;

        // Close Content div
        html = html + "</div>";

        // Footer
        html = html + """
            <footer>
		        <div class='footerColumn'>
			        <a href="/">Homepage</a><br><br>
			        <a href="mission.html">Mission Statement</a><br><br>
			        <a href="equipment.html">Summary of Dataset</a>
		        </div>

		        <div class='footerColumn'>
			        <a href="page2A.html">Climate by Weather Station</a><br><br>
			        <a href="page2B.html">Climate by Climate Metrics</a><br><br>
			        <a href="page2C.html">Threats to Climate Data Quality</a>
		        </div>

		        <div class='footerColumn'>
			        <a href="page3A.html">Similarities of Stations</a><br><br>
			        <a href="page3B.html">Similarities in Metrics</a><br><br>
			        <a href="page3C.html">Impact of Metrics on Other Metrics</a>
		        </div>
	        </footer>
        """;

        // Finish the HTML webpage
        html = html + "</body>" + "</html>";
        

        // DO NOT MODIFY THIS
        // Makes Javalin render the webpage
        context.html(html);
    }
    
    //calls two methods from jdbc connection: one to get reference station data, other to get other station data
    public String outputStationData(String startDate1, String endDate1, String startDate2, String endDate2, String timeInterval, String refStation, int numStations, String metric, String stateTer) {
        String html = "<table>";
    
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<rowData> refStatData = jdbc.getReferenceStationData(startDate1, endDate1, startDate2, endDate2, timeInterval, refStation, metric);
        double change = 0;
        
        String refStationName = "";
        if (refStatData.get(0).getColumn1() == null) {
            html = html + "<h4><i>Reference station has no data. Please try a differnet search.</i></h4>";
        }
        else {
            refStationName = refStatData.get(0).getColumn1();
            change = Double.parseDouble(refStatData.get(0).getColumn4());
            //get the change (column4) from this arraylist. add it as a parameter here
            ArrayList<rowData> otherStatData = jdbc.getOtherStationData(startDate1, endDate1, startDate2, endDate2, timeInterval, numStations, metric, stateTer, change, refStationName);

            //get the metric name for the columns
            rowData metricData = jdbc.getMetricAndMeasure(metric); 

            html = html + "<tr><th>Weather Station</th><th>" + metricData.getColumn2() + " ("+ timeInterval +" 1)</th><th>" + metricData.getColumn2() + " ("+timeInterval +" 2)</th>"; 
            html = html + "<th>Change (%)</th><th>Difference (%)</th></tr>";

            // html for refStation
            html = html + "<tr> <td><b>"  + refStatData.get(0).getColumn1() + "</b></td>";
            html = html + "<td><b>"  + refStatData.get(0).getColumn2() + "</b></td>";
            html = html + "<td><b>"  + refStatData.get(0).getColumn3() + "</b></td>";
            html = html + "<td><b><p>"  + refStatData.get(0).getColumn4() + "%<p></b></td>";
            html = html + "<td><b>"  + refStatData.get(0).getColumn5() + "(reference)</b></td> </tr>";

            //html for other stations (row below)
            if (otherStatData.isEmpty()) {
                html = html + "<h4><i>Search parameters did not find suitable similar stations</i></h4>";
            } 
            else {
                for (rowData row : otherStatData) {
                html = html + "<tr> <td>"  + row.getColumn1() + "</td>";
                html = html + "<td>"  + row.getColumn2() + "</td>";
                html = html + "<td>"  + row.getColumn3() + "</td>";
                html = html + "<td><p>"  + row.getColumn4() + "%</p></td>";
                html = html + "<td><p>"  + row.getColumn5() + "%</p></td> </tr>";
                }
            }
        }

        html = html + "</table>";
    
        return html;
    }

}