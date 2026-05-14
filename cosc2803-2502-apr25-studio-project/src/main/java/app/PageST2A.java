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
 * @author/editor Hannah Pham, 2025. 
 */
public class PageST2A implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2A.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Climate by Station</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='icon' type='image/x-icon' href='icon.png'>";

        html = html + """
               <style>
                    input {
                        width: 90%;
                    }

                    .formContent {
                        padding-left: 30px;
                    }

                    select {
                        width: 90%;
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
	
			<div class= 'dropdown' style='background-color:#2F3E20;'>
				<button class = 'dropdownButton' style='color: white;'>Climate</button>
				<ul class = 'dropdownLinks'>
					<li style='background-color: #2F3E20;'><a href="page2A.html">Climate By Weather Station</a></li>
					<li><a href="page2B.html">Climate Change by Metrics</a></li>
					<li><a href="page2C.html">Threats to Data Quality</a></li>
				</ul>
			</div>

			<div class= 'dropdown'>
				<button class = 'dropdownButton'>Similarities and Impacts</button>
				<ul class = 'dropdownLinks'>
					<li><a href="page3A.html">Similarities in Weather Stations</a></li>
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
            <div class='header'><h1>Climate by Weather Station</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <div class='breadcrumbContainer'>
                <div class='breadcrumb' style='width: 21%;'>
                    <p><a href='/'>Homepage</a>
                    > 
                    <a href='page2A.html'>Climate by Weather Station</a></p>
                </div>
            </div>

            <div class='pageContent'>

                <div class='searchForm'>
                    <div class='heading'><h2>Search Form</h2></div>
                    <div class='formContent'>
                        <form action='/page2A.html' method='POST'>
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
                            
                            <br><br>

                            <label for="metric">Climate Metric:</label> <br>
                            <select id="metric" name="metric" required>
                                    """;
        //get metrics 
        JDBCConnection jdbc = new JDBCConnection();
        ArrayList<rowData> metrics = jdbc.getMetricList();

            for (rowData row : metrics){
                    html = html + "<option value = '" + row.getColumn1() + "'>" + row.getColumn2() + "</option>";
                }

        html = html + """
                            </select>
                            

                            <br><br>

                            <label for="startLatitude">Latitude Range:</label> <br>
                                <div class='twoFields'>
                                <input type="number" id="startLatitude" name="startLatitude"  min="-90" max="90"  step='0.000001'required> 

                                <p style='padding-left: 5px; padding-right: 5px;'>to</p>

                                <input type="number" id="endLatitude" name="endLatitude" step='0.000001' min="-90" max="90" required> 
                            </div>
                            
                            <br><br>

                            <label for="sortClimate">Sort Climate Table by:</label> <br> 
                            <select name='sortClimate' id='sortClimate' required>
                                <option value='name Asc'>Station Name (Ascending)</option>
                                <option value='name Desc'>Station Name (Descending)</option>
                                <option value='region asc'>Region (Ascending)</option>
                                <option value='region desc'>Region (Descending)</option>
                                <option value='site asc'>Site Number (Ascending)</option>
                                <option value='site desc'>Site Number (Descending)</option>
                                <option value='lat asc'>Latitude (Ascending)</option>
                                <option value='lat desc'>Latitude (Descending)</option>
                                <option value='avg asc'>Metric (Ascending)</option>
                                <option value='avg desc'>Metric (Descending)</option>
                            </select>
                            
                        </div>
                            
                        <input type="submit" value="Submit" style="width: 50%; margin: auto; display: block;">
                            <br>
                        <input type="reset" value="Clear Form" class="searchFormButton" style="width: 50%; margin: auto; display: block;">
                        <br><br>
                        </form>
                    
                </div>

                <div class='tableGroup'>

                    <div class='tableContainer'>
                        <div class='heading'><h2>Climate by Weather Station</h2></div>
                            <div class='table'>
                                    
        """;

        //get form data
        String stateTer = context.formParam("stateTer");
        String metric = context.formParam("metric");
        String startLat = context.formParam("startLatitude");
        String endLat = context.formParam("endLatitude");
        String sortClimate = context.formParam("sortClimate");

        if (stateTer == null || stateTer == "") { 
            // If NULL, nothing to show, therefore we make some "no results" HTML
            html = html + "<h4><i>Search results will appear here</i></h4>";
        } else {
            html = html + jdbc.getDataByStation(stateTer, metric, startLat, endLat, sortClimate);
            
        }


        html = html + """
                            </table>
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

    
}