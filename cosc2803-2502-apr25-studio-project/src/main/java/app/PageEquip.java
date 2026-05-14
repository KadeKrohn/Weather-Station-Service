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
public class PageEquip implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/equipment.html";

    @Override
    public void handle(Context context) throws Exception {

        JDBCConnection jdbc = new JDBCConnection();
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Dataset Summary</title>";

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
			<div class= 'dropdown' style='background-color: #2F3E20;'>
				<button class = 'dropdownButton' style='color: white;'>About</button>
				<ul class = 'dropdownLinks'>
					<li><a href="mission.html">Mission Statement</a></li>
					<li style='background-color: #2F3E20;'><a href="equipment.html">Summary of Dataset</a></li>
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

        // Add header content block + anything else :>
        html = html + """
            <div class='header'>
                <h1>Summary of Dataset</h1>
            </div>
        """;

        // Add Div for page Content
        html = html + "<div class='content'>";

        // Add HTML for the page content
        html = html + """
            <div class='breadcrumbContainer'>
                <div class='breadcrumb' style='width: 18%;'>
                    <p><a href='/'>Homepage</a>
                    > 
                    <a href='equipment.html'>Summary of Dataset</a></p>
                </div>
            </div>

            <div class = 'C1panel'>
                


                <div class = 'C1panel2'>
                    
                   
                        <div class = 'C1Form'>
                            <form action='/equipment.html' method='POST'>
                                <div class = 'C1twoFields'>
                                <select  class = 'C1Field' id="DataTable" name="DataTable"required>

                                """;
            
            ArrayList<rowData> dataTableList = jdbc.getDataTableList();

            for (rowData row : dataTableList){
                html += "<option value = '" + row.getColumn1() + "'>" + row.getColumn1() + "</option>";

            }
            
            String DataTable = context.formParam("DataTable");

            
                                        html += """
                                    

                                </select>

                                <input type="submit" value="Submit" class = 'C1Submit'>
                                </div>
                            </form>

                        </div>



                        <div class = 'C1Header1'>
                            <h3 class = 'C1HeaderText'>Summary of Datasets in 
                            """;
                            
                            if (DataTable == null){
                                html += "DateTime";
                            }
                            else {
                                html += DataTable;
                            }
                            

                                html +=    """
                            </h3>

                        </div>

                   

                </div>
                <div class='C1panel3'>
                        <div style='overflow-y: auto; max-height: 90%; overflow-x: hidden;'>
                        <table>
                        <tr>
                            <th>Attribute</th>
                            <th class = 'C1AttrCol'>Description of Attribute</th>
                            
                        </tr>

                    
                    """;
                    
                    ArrayList<rowData> data = null;

                    if (DataTable == null){
                        data = jdbc.getMetadataData("DateTime");


                    }
                    else {
                        data = jdbc.getMetadataData(DataTable);
                        
                    }
                    
                   

                    for (rowData row : data) { //open and close a new row. enter data into row
                        html = html + "<td>"  + row.getColumn2() + "</td>";
                        html = html + "<td>"  + row.getColumn3() + "</td> </tr>";
                    }


                    
            

              html = html + """
                        </table>
                        </div>
                </div>
            </div>

            """;

        // This example uses JDBC to lookup the FLAGs
        // JDBCConnection jdbc = new JDBCConnection();

        // Next we will ask this *class* for the FLAGs
       // ArrayList<String> flagNames = getFlags();

        // Add HTML for the FLAGs list
        // html = html + "<h1>All quality measurement flags in the climate database</h1>" + "<ul>";

        // Finally we can print out all of the qualtiy falgs
       /**  for (String name : flagNames) {
            html = html + "<li>" + name + "</li>";
        } */

        // // Finish the List HTML
        // html = html + "</ul>";


        // // Close Content div
        // html = html + "</div>";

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
