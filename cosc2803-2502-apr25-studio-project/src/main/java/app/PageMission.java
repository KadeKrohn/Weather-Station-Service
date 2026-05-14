package app;

import java.util.ArrayList;

import io.javalin.http.Context;
import io.javalin.http.Handler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Example Index HTML class using Javalin
 * <p>
 * Generate a static HTML page using Javalin
 * by writing the raw HTML into a Java String object
 *
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 */
public class PageMission implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/mission.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Our Mission</title>";

        // Add some CSS (external file)
        html = html + "<link rel='stylesheet' type='text/css' href='common.css' />";
        html = html + "<link rel='icon' type='image/x-icon' href='icon.png'>";

        html = html + """
                <style>
    

    .logo img {
      width: 40px;
      height: 40px;
    }

    .nav-links a {
      margin-left: 20px;
      text-decoration: none;
      color: #333;
      font-weight: bold;
    }

    .page-title {
      text-align: center;
      margin: 20px 0;
    }

    .hero-image img {
      width: 100%;
      height: 200px;
      object-fit: cover;
    }

    .mission-grid {
      display: grid;
      grid-template-columns: 2fr 1fr;
      grid-template-rows: auto auto;
      gap: 20px;
      padding: 20px;
    }

    .mission-text {
      grid-column: 1 / 2;
    }

    .personas {
      grid-column: 2 / 3;
    }

    .persona {
      display: flex;
      align-items: center;
      margin-bottom: 15px;
    }

    .persona img {
      width: 40px;
      height: 40px;
      margin-right: 10px;
      border-radius: 4px;
    }

    .side-image {
      grid-column: 1 / 3;
    }

    .side-image img {
      width: 100%;
      height: 150px;
      object-fit: cover;
    }
    .side-by-side {
  display: flex;
  gap: 40px;
}

.column {
  flex: 1;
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
			<div class= 'dropdown' style='background-color: #2F3E20;'>
				<button class = 'dropdownButton' style='color: white;'>About</button>
				<ul class = 'dropdownLinks'>
					<li style='background-color: #2F3E20;'><a href="mission.html">Mission Statement</a></li>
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
        html = html + """
            <div class='header'>
                <h1>Our Mission</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <div class='breadcrumbContainer'>
                <div class='breadcrumb' style='width: 25%;'>
                    <p><a href='/'>Homepage</a>
                    > 
                    <a href='mission.html'>Mission Statement</a></p>
                </div>
            </div>

            <section class="hero-image">
    <img src="Scenic_Landscape.png" alt="Scenic Image">
  </section>

  <main class="mission-grid">
    <section class="mission-text">

    <div class="side-by-side">
    <div class="column">
    <h2>Our Mission</h2>
    <p>
      Our goal is to provide Australians with clear, accurate, and unbiased climate data. By making climate trends easy to understand, we aim to empower educators, students, farmers, and the general public to make informed decisions about the environment.
    </p>
    </div>

    <div class="column">
    <h2>How can this site be used</h2>
    <p>
      This site can be used by a wide range of users to support decision-making in their daily lives, from understanding fire risks in dry regions to preparing emergency responses for severe weather events. Users in rural areas may rely on long-term forecasts to optimise their farming practices, benefiting from simple, clearly presented data without the need for technical knowledge. The site may be used to assess climate safety in local area to make informed choices about staying or relocating. The site offers intuitive navigation and powerful filters to quickly extract and compare information across weather stations and metrics.
    </p>
    </div>
    </div>

    </section>

  <section class='personas'><h2>Who is this site for?</h2> """;

JDBCConnection jdbc = new JDBCConnection();
ArrayList<rowData> personas = jdbc.getPersonas();

for (rowData person : personas) {
    String name = person.getColumn1();         // Name
    String needs = person.getColumn2();        // Needs
    String imageName = name.split(" ")[0];     // Just first name for image (e.g. Michael.jpg)

    html += "<div class='persona'>";
    html += "<img src='" + imageName + ".jpg' alt='" + name + "'>";
    html += "<p><strong>" + name + "</strong><br>" + needs + "</p>";
    html += "</div>";
}

html += 
"""
</section>
    <section class="side-image">
      <img src="Scenic_Portrait.png" alt="Secondary Nature Image">
    </section>
  </main>
            """;

        // // This example uses JDBC to lookup the measurement flags
        // JDBCConnection jdbc = new JDBCConnection();

        // // Next we will ask this *class* for the FLAGs
        // ArrayList<String> flagNames = getFlags();

        // // Add HTML for the FLAG list
        // html = html + "<h1>All Equipment Flags in the Climate database (using JDBC Connection)</h1>" + "<ul>";

        // // Finally we can print out all of the FLAGs
        // for (String name : flagNames) {
        //     html = html + "<li>" + name + "</li>";
        // }

        // // Finish the List HTML
        // html = html + "</ul>";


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
