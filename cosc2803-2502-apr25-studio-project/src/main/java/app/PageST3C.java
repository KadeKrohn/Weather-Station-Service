package app;

import java.util.ArrayList;
import java.util.Collections;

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
public class PageST3C implements Handler {
    JDBCConnection jdbc = new JDBCConnection();

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page3C.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Impacts of Metrics on Other Metrics</title>";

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

			<div class= 'dropdown' style='background-color: #2F3E20;'>
				<button class = 'dropdownButton' style='color: white;'>Similarities and Impacts</button>
				<ul class = 'dropdownLinks'>
					<li><a href="page3A.html">Similarities in Weather Stations</a></li>
					<li><a href="page3B.html">Similarities in Metrics</a></li>
					<li style='background-color: #2F3E20;'><a href="page3C.html">Impact of Metrics on Other Metrics</a></li>
				</ul>
			</div>
			<div style ='display: inline-block;'></div>
		</nav>
        </header>
        """;

        // Add header content block
        html = html + """
            <div class='header'>
                <h1>Impact of Metrics on Other Metrics</h1>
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
                    <a href='page3C.html'>Impact of Metrics on Other Metrics</a></p>
                </div>
            </div>

             <div class='pageContent'>
                <div class='C3searchForm'>
                        <div class='heading'><h2>Search Form</h2></div>
                        <div class='formContent'>
                            <form action='/page3C.html' method='POST'>
                               
                                 <br> <label for="startDateRange">Period Range (years):</label> <br>
                                    <div class='C3twoFields' >
                                        <input type="number" min="1970" max="2020" id="startDateRange" name="startDateRange" style='width: 50%;' required>

                                        <p style='padding-left: 5px; padding-right: 5px;'>to</p>

                                        <input type="number" min="1970" max="2020" id="endDateRange" name="endDateRange" style='width: 50%;' required> 
                                    </div>

                                
                                <br><br>
                                    <label for="C3PeriodRange" >Time Interval to Display:</label> <br>
                                <div>
                                    <select  id="C3PeriodRange" name="C3PeriodRange" class = 'C3InputField' required>
                                    """;

                                    ArrayList<rowData> timeIntervals = jdbc.getTimeIntervals();
                                  
                                    for(rowData row : timeIntervals){
                                        html += "<option value = '" + row.getColumn1() + "'>" + row.getColumn1() + "</option>";


                                    }
                                    
                                   
                                   
                                   
                                   html += """
                                  

                                    </select>
                                </div>

                                <br>
                                

                                <label for="climateMetric">Climate Metric:</label> <br>
                                <div>
                                     <select  id="climateMetric" name="climateMetric" class = 'C3InputField' required>
                                """;
                                    

                                    
                                    ArrayList<rowData> metrics = jdbc.getMetricList();

                                    for (rowData row : metrics){
                                        html = html + "<option value = '" + row.getColumn1() + "'>" + row.getColumn2() + "</option>";


                                    }
                                    
                                    
                                       html +=  """
                                    </select>

                                </div>
                                
                               
                                    
                                <br>
                                    <label for="C3Station" >Weather Station:</label> <br>
                                <div>
                                    <select  id="C3Station" name="C3Station" class = 'C3InputField' required>
                                    """;
                                            
                                    ArrayList<rowData> rows = jdbc.getLocations();

                                    for (rowData row : rows){
                                        html = html + "<option value = '" + row.getColumn2() + "'>" + row.getColumn1() + "</option>";

                                    }

                                        html +=    """

                                    </select>
                                </div>








                               

                             

                              
                                
                            </div>
                                
                            <input type="submit" value="Submit" style="width: 50%; margin: auto; display: block;">
                                <br>
                            <input type="reset" value="Clear Form" class="searchFormButton" style="width: 50%; margin: auto; display: block;">
                            <br><br>
                            </form>
                        
                    </div>



                    <div class='C3qualityTable'>
                        <div class='heading'><h2>
                        
                        """;





                        String startDateRange = null;
                        String endDateRange = null;
                        String metric = null;
                        String station = null;
                        String C3PeriodRange = null;
                        
                        ArrayList<rowData> tableData = new ArrayList<>();

                       

                        ArrayList<Integer> time = new ArrayList<>();
                        
                        
                                    

                        try {
                            
                            
                            

                            startDateRange = context.formParam("startDateRange");
                            endDateRange = context.formParam("endDateRange");
                            metric = context.formParam("climateMetric");
                            station = context.formParam("C3Station");
                            try {C3PeriodRange = context.formParam("C3PeriodRange");} catch (Exception e){}


                            time = jdbc.getIntervalInput(C3PeriodRange, startDateRange, endDateRange);
                            
                            
                           
                            tableData = jdbc.getC3TableData(C3PeriodRange, startDateRange, endDateRange, station, metric, time);
                            sortList(tableData);


                        }
                        catch(Exception ex){

                            

                        }

                        try {
                            
                            
                            if (startDateRange == null || endDateRange == null || startDateRange.equals("") || endDateRange.equals("")) {
                                html += "XXXX (XXXX - XXXX)";
                            }
                            else if (metric == null || station == null || metric.equals("") || station.equals("")) {
                                html += "XXXX (XXXX - XXXX)";
                            }
                            else {
                                html += jdbc.SiteToName(station)  + " (" + startDateRange + " - " + endDateRange + ")";
                            }


                        }
                        catch (Exception e)
                        {
                            
                           html += "XXXX (XXXX - XXXX)";
                        }


                         html +=  """
                        </h2></div>
                        <div class='formContent'>
                        <div class='C3qualityTable' style='overflow-y: auto; max-height: 400px; overflow-x: hidden;'>
                      
                        <table class = 'C3Table'>

                        
                                    
                             <tr>
                            <th>Metric Name</th>
                            <th>Total 1 (""";
                            
                   
                            
                    

                     
                        
                         if (time.size() > 0){
                            
                         
                                html += time.get(0) + " - " + time.get(1) + ")";
                               
                            
                             

                         }
                         else {
                            html += "XXXX - XXXX)";
                         }

                            
                            html += """
                                    
                            </th>
                            <th>Total 2 (""";
                  

                         if (time.size() > 0){
                             html += time.get(2) + " - " + time.get(3)+ ")";

                         }
                         else {
                            html += "XXXX - XXXX)";
                         }

                            
                            html += """
                            </th>
                            <th>Change (%)</th>
                            <th>Trend</th>
                            </tr>
                        """;

                      
                        
            try{
                        /*NULL CASE 1 */ 
                       if ((startDateRange == null )|| (endDateRange == null) || (startDateRange.equals("") ) || (endDateRange.equals("") ) || tableData.size() == 0) {
                            html += """
                                   
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                                    """;


                        }
                       
                        /*USER INPUT HERE */else {

                            boolean positive = false;
                            String append = null;

                           if (Double.parseDouble(tableData.get(0).getColumn4() )  > 0 ){
                                positive = true;
                           }
                           else {
                                positive = false;
                           }
                           
                            
                            html += " <tr class = 'c3Selected'><th>" + tableData.get(0).getColumn1() + "</th><th>" + tableData.get(0).getColumn2() +"</th><th>" + tableData.get(0).getColumn3() +"</th><th>" + tableData.get(0).getColumn4() +  "</th><th>Selected</th></tr>";


                            for (rowData row : tableData){
                                double valCheck = Double.parseDouble(row.getColumn4() );

                                if (row.getColumn1().equals(tableData.get(0).getColumn1())){
                                    continue;
                                }
                                else{
                                    if (valCheck > 0.1) {
                                        if (positive) {
                                            append = "Positive Correlation";
                                        } else {
                                            append = "Negative Correlation";
                                        }
                                    } else if (valCheck < -0.1) {
                                        if (positive) {
                                            append = "Negative Correlation";
                                        } else {
                                            append = "Positive Correlation";
                                        }
                                    } else {
                                        append = "Neutral Correlation";
                                    }


                                     html += " <tr><th>" + row.getColumn1() + "</th><th>" + row.getColumn2() +"</th><th>" + row.getColumn3() + "</th><th>" + row.getColumn4() +  "</th><th>" + append + "</th></tr>" ;


                                }



                            }

                                    
                                  






                        }
                }
            catch (Exception ex){
               
                 html += """
                                     
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                        <tr>
                            <th>XX</th>
                           <th>XX</th>
                           <th>XX</th>
                            <th>XX</th>
                            <th>XX</th>
                        </tr>
                                    """;


            }
                                
                               html +=  """
                       
                        

                        </table>
                        
                        </div>
                        
                        </div> """;
                                


                               html += """
                        <div class = 'C3AverageText'>
                        <p>
                        """;

                      
                        ArrayList<rowData> tableData2 = new ArrayList<>();
                        tableData2 = jdbc.averageOfSelectedMetric(C3PeriodRange, startDateRange, endDateRange, station, metric, time);

                        if (startDateRange == null || endDateRange == null || startDateRange.equals("") || endDateRange.equals("")) {
                            html += "Average: ";
                        }
                        else if (metric == null || station == null || metric.equals("") || station.equals("")) {
                            html += "Average: ";
                        }
                        else {
                            html += "Average " + plainTimeInterval(C3PeriodRange) + " Maximum Temperature: ";
                            if (jdbc.AverageField(tableData2) < 0){
                                html += jdbc.AverageField(tableData2)+ "%";


                            }
                            else {
                                html += "+ " + jdbc.AverageField(tableData2) + "%";


                            }
                             
                        }
                               html +=  """
                        </p>
                        </div>


                        """; 
                                
                         html += """ 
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



    public static void sortList(ArrayList<rowData> List){
       if (List.size() < 2) {
            return;
        }

        double firstValue = Double.parseDouble(List.get(0).getColumn4());

        for (int i = 1; i < List.size() - 1; i++) {
            int closestIndex = i;
            double closestDiff = Math.abs(Double.parseDouble(List.get(i).getColumn4()) - firstValue);

            for (int j = i + 1; j < List.size(); j++) {
                double currentValue = Double.parseDouble(List.get(j).getColumn4());
                double currentDiff = Math.abs(currentValue - firstValue);

                if (currentDiff < closestDiff) {
                    closestDiff = currentDiff;
                    closestIndex = j;
                }
            }

            // Swap the closest value to position i
            if (closestIndex != i) {
                Collections.swap(List, i, closestIndex);
            }
        }


       return;

    }



    public static String plainTimeInterval(String TimeInterval){
       String result = null;
        if (TimeInterval.equals("Decade")){return "10 Yearly";}
        if (TimeInterval.equals("HalfDecade")){return "5 Yearly";}
        if (TimeInterval.equals("Year")){return "Yearly";}
     


        return result;
    }

}
