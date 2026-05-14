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
 * @editor David Eccles, 2025. email: david.eccles@rmit.edu.au
 */
public class PageIndex implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Header information
        html = html + "<head>" + 
               "<title>Homepage</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='icon' type='image/x-icon' href='icon.png'>";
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
        //<img src='logo.png' class='top-image' alt='RMIT logo' height='75'>
        html = html + """
            <div class='title'>
                <h1>
                    <b>HAK</b>Weather
                </h1>
                <p>Your Go-To Source for Climate Data</p>
                <a href='page2A.html'><button>Start Searching</button></a>
            </div>
        """;

        // Add Div for main page Content
        html = html + "<div class='mainContent'>";

        // side div; contains the snapshots
        html = html + """
            <div class='contentDiv' style='width: 28%;'>
                <div class = 'homeHeading'><h2>Snapshots</h2>
                </div>

                <div style='padding: 15px;'>
                    """;

        //THIS WORKS!!!!! THANK FUCKIGN GOD
        JDBCConnection dbConnection = new JDBCConnection();
        ArrayList<String> dateRange = dbConnection.getDateRange();
        html = html + "<p><b>The year range (first and last year) for available data:</b> <br>" + dateRange.get(0) + " to " + dateRange.get(1)+ ".</p>";


        html = html + """
                    <br>
                    """;

        ArrayList<String> data = dbConnection.getLowestTemp();
        html = html + "<p><b>The weather station that recorded the lowest recorded temperature:</b><br>" + data.get(1) + ", which recorded " + data.get(0) + " degrees celsius.</p>";

        html = html + """
                    <br>
        """;

        ArrayList<String> data2 = dbConnection.getHighestRainfall();
        html = html + "<p><b>The weather station with the highest recorded rainfall:</b><br>" + data2.get(1) + ", which recorded a rainfall of " + data2.get(0) + "mm.</p>";

        

        html = html + """
                </div>
            </div>

            <div class='contentDiv' style='width: 70%; margin-left: 2%;'>
                <div class='homeHeading'><h2>Highlighted Topics</h2>
                </div>

                <div class='htGridParent'>
                    <div class='htGridChild'>
                        <h3>Threats to Climate Data Quality</h3>
                        <p style='padding: 0px;'>Discover the threats to climate data quality through the quality flags in our database.</p>
                        <a href="page2C.html"><button>Click to explore</button></a>
                    </div>

                    <div class='htGridChild' style='padding-left: 0px;'>
                        <h3>Climate Change by Climate Metrics</h3>
                        <p style='padding: 0px;'>See how various metrics have changed over a specified date range, in specified stations.</p>
                        <a href="page2B.html"><button>Click to explore</button></a>
                    </div>

                    <div class='htGridChild'>
                        <h3>Similarities in Weather Stations</h3>
                        <p style='padding: 0px;'>View which stations have similar rates of change over time, based on a specific metric.</p>
                        <a href="page3A.html"><button>Click to explore</button></a>
                    </div>

                    <div class='htGridChild' style='padding-left: 0px;'>
                        <h3>Impact of Metrics on Other Metrics</h3>
                        <p style='padding: 0px;'>Identify which metrics are correlated and have similar rates of change over time.</p>
                        <a href="page3C.html"><button>Click to explore</button></a>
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