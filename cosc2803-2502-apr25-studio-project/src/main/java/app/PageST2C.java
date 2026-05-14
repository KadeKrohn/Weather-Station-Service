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
public class PageST2C implements Handler {

    // URL of this page relative to http://localhost:7001/
    public static final String URL = "/page2C.html";

    @Override
    public void handle(Context context) throws Exception {
        // Create a simple HTML webpage in a String
        String html = "<html>";

        // Add some Head information
        html = html + "<head>" + 
               "<title>Threats to Climate Data Quality</title>";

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
	
			<div class= 'dropdown' style='background-color: #2F3E20;'>
				<button class = 'dropdownButton' style='color: white;'>Climate</button>
				<ul class = 'dropdownLinks'>
					<li><a href="page2A.html">Climate By Weather Station</a></li>
					<li><a href="page2B.html">Climate Change by Metrics</a></li>
					<li style='background-color: #2F3E20;'><a href="page2C.html">Threats to Data Quality</a></li>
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
                <h1>Threats to Climate Data Quality</h1>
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
                    <a href='page2C.html'>Threats to Climate Data Quality</a></p>
                </div>
            </div>

            <div class='pageContent'>
                <div class='C2searchForm'>
                        <div class='heading'><h2>Search Form</h2></div>
                        <div class='C2formContent'>
                            <form action='/page2C.html' method='POST'>
                               
                                <br> <label for="station1">Reference Stations:</label> <br>
                                    <div class='C2twoFields'>

                                    """;
                                   html = html + """
                                           
                                           
                                    <select  class = 'left-field' id="station1" name="station1"required>
                                       



                                        """;
                                                
                                    JDBCConnection jdbc = new JDBCConnection();
                                    ArrayList<rowData> rows = jdbc.getLocations();

                                    for (rowData row : rows){
                                        html = html + "<option value = '" + row.getColumn2() + "'>" + row.getColumn1() + " | " + row.getColumn2() + "</option>";


                                    }

                                              
                                    html = html + """ 
                                    </select>
                                     """;


                                   html = html + """

                                   <p style='padding-left: 5px; padding-right: 5px;'>to</p> 
                                     """;


                                   html = html + """
                                    <select  class = 'right-field' id="station2" name="station2"required>

                                    """;
                                    for (rowData row : rows){
                                        html = html + "<option value = '" + row.getColumn2() + "'>" + row.getColumn1() + " | " + row.getColumn2() +  "</option>";


                                    }
                                           
                                        html = html + """
                                        
                                    </select>
                                    """;


                                   html = html + """
                                </div>
                                <br><br>

                                <label for="startDateRange">Date Range:</label> <br>
                                    <div class='C2twoFields'>
                                        <input type="date"  min='1970-01-01' max='2020-12-31' id="startDateRange" name="startDateRange" style='width: 50%;' required> 

                                        <p style='padding-left: 5px; padding-right: 5px;'>to</p>

                                        <input type="date"  min='1970-01-01' max='2020-12-31' id="endDateRange" name="endDateRange" style='width: 50%;' required> 
                                    </div>
                                
                                <br><br>
                                

                                
                                <label for="climateMetric">Climate Metric:</label> <br>
                                <div class = 'C2InputField'>
                                """;


                                   html = html + """
                                    <select  id="climateMetric" name="climateMetric" style = 'width: 100%;'>

                                    """;
                                    ArrayList<rowData> metrics = jdbc.getMetricList();

                                    for (rowData row : metrics){
                                        html = html + "<option value = '" + row.getColumn1() + "'>" + row.getColumn2() + "</option>";


                                    }
                                           
                                        html = html + """
                                        
                                    </select>
                                </div>

                                      <br><br>
                                    """;


                                    //Sort data summary by state

                                     html = html + """
                                     

                                     <label for = "selectState">State:</label> <br>
                                     <div class = 'C2InputField'>
                                    <select  id="selectState" name="selectState" style = 'width: 100%;'>
                                        <option value = 'all'>All States</option>

                                    """;
                                    ArrayList<rowData> states = jdbc.getStateList();

                                    for (rowData row : states){
                                        html = html + "<option value = '" + row.getColumn1() + "'>" + row.getColumn2() + "</option>";


                                    }
                                           
                                        html = html + """
                                        
                                    </select>
                                    </div>
                                    """;
                                    


                                   html = html + """

                                 

                           
                                <br><br>

                                   <label for="C2SortMethod">Sorting Method: </label> <br> <br>
                                    <div class='C2twoFields'>

                                        <select id = "C2SortMethod" name = "C2SortMethod" class = 'left-field'>
                                            <option value = 'l.site'>Station ID</option>
                                            <option value = 'l.name'>Station Name</option>
                                            <option value = 'l.state'>State</option>
                                            <option value = 'o.dmy'>Date</option>
                                            <option value = 'metric'>Metric Total</option>
                                            
                                        </select>

                                         <p style='padding-left: 5px; padding-right: 5px;'> </p>
                                        
                                        <select id = "C2ChooseAscDesc" name = "C2ChooseAscDesc" class = 'right-field'>
                                            <option value = 'asc'>Ascending</option>
                                            <option value = 'desc'>Descending</option>
                                        
                                        </select>

                                        
                                    </div>
                                
                            </div>
                                
                            <input type="submit" value="Submit" style="width: 50%; margin: auto; display: block;">
                                <br>
                            <input type="reset" value="Clear Form" class="searchFormButton" style="width: 50%; margin: auto; display: block;">
                            <br><br>
                            </form>
                        
                    </div>
                    """;

                    String station1 = context.formParam("station1");
                    String station2 = context.formParam("station2");
                    String dateRange1 = context.formParam("startDateRange");
                    String dateRange2 = context.formParam("endDateRange");
                    String metric = context.formParam("climateMetric");
                    String C2SortMethod = context.formParam("C2SortMethod");
                    String C2ChooseAscDesc = context.formParam("C2ChooseAscDesc");

                 
                        if ( (C2SortMethod == null) || (C2SortMethod.equals(" ") ) || (C2SortMethod.equals("") ) ){
                       

                        }
                        else if (C2SortMethod.equals("metric")){
                            C2SortMethod = metric;
                        }
                 

                    
                    
                    
                    ArrayList<rowData> tableData = jdbc.get2CThreatsToClimateData(station1, station2, dateRange1, dateRange2, metric,  C2SortMethod, C2ChooseAscDesc);

                    html += """
                    <div class='C2OutputPanel2'>
                        <div class='heading'><h2> """;
                        try{
                            if(tableData.get(0).getColumn1() == null){
                                html += "Please Input Search Criteria";
                            }
                            else {
                                Boolean found = false;
                                for (rowData row : metrics){
                                    if (row.getColumn1().equals(metric)){
                                        String convertedSortMethod = convertSortMethod(C2SortMethod, metric);


                                         html += "Quality of " + row.getColumn2() + " sorted by " + convertedSortMethod;
                                         found = true;
                                         continue;

                                    }

                                }
                                if (!found){
                                    html += "Please Input Search Criteria";

                                }

                            }
                        }
                        catch(Exception e) {
                            html += "Please Input Search Criteria";
                        }

                        
                    html += """
                        </h2></div>
                        <div class='C2formContent'>
                        <div class='C2OutputPanel' style='overflow-y: auto; max-height: 400px; overflow-x: hidden;'>
                  
                        <table class = 'C2qualityTable'>
                        <tr>
                            <th>Weather Station</th>
                            <th>State</th>
                            <th class = 'C2DateCol'>Date (YY/MM/DD)</th>


                            """;
                        try{
                            if(tableData.get(0).getColumn1() == null){
                                html +=  "<th class = 'C2HumidityCol'>Metric</th>";
                                html += "<th class = 'C2QualityCol'>Metric Quality</th>";
                            }
                            else {
                                Boolean found = false;
                                for (rowData row : metrics){
                                    if (row.getColumn1().equals(metric)){
                                         html += "<th class = 'C2HumidityCol'>" + row.getColumn2() + " " + row.getColumn3() + "</th>";
                                         html += "<th class = 'C2QualityCol'>" + row.getColumn2() + " Quality </th>";
                                         found = true;
                                         continue;

                                    }

                                }
                                if (!found){
                                    html +=  "<th class = 'C2HumidityCol'>Metric</th>";
                                    html += "<th class = 'C2QualityCol'>Metric Quality</th>";

                                }

                            }
                        }
                        catch(Exception e) {
                            html +=  "<th class = 'C2HumidityCol'>Metric</th>";
                            html += "<th class = 'C2QualityCol'>Metric Quality</th>";
                        }

                        
                    html += """
                            
                        </tr>
                        """;
                        try{
                            if(tableData.get(0).getColumn1() == null){
                               
                                html += "</table>";
                                 html += "No Data";
                            }
                            else{

                        
                                for (rowData row : tableData){
                                    html += "<tr><td>" + row.getColumn1() +  " | " + row.getColumn5()  + "</td><td>" + row.getColumn6() +  "</td><td>" + row.getColumn2() + "</td><td>" + row.getColumn3() + "</td><td>" + row.getColumn4() + "</td></tr>";
                                    
                                }
                                html += "</table>";
                             }

                        }
                        catch(Exception e) {
                            
                            html += "</table>";
                            html += "No Data";
                        }




                         String selectState = context.formParam("selectState");

                        ArrayList<rowData> flagCounts = null;

                        if ( (selectState == null) || (selectState.equals(" ") ) || (selectState.equals("") ) ){
                             
                        }
                        else if (selectState.equals("all")){
                            flagCounts = jdbc.get2CQualityCount(station1, station2, dateRange1, dateRange2, metric); //get input

                        
                        }
                        else {
                            flagCounts = jdbc.get2CQualityCount(station1, station2, dateRange1, dateRange2, metric, selectState); //get input
                            
                     
                        }

                        
                        html += """
                        
        
                        
                        </div>

                        </div> 
                    </div>

                     <div class='C2SummaryPanel' >
                        <div class='heading'><h2>
                        """;
                            
                        if ( (selectState == null) || (selectState.equals(" ") ) || (selectState.equals("") ) || (selectState.equals("all"))){
                              html += "Data Summary";
                        }
                        else {
                            String plainState = jdbc.convertState(selectState);
                            html += "Summary of Area: <br>" +  plainState;

                        }

                        html +=   """
                       </h2></div>
                        <div class='C2formContent'>
                        <div class='C2summaryTable' style='overflow-y: auto; max-height: 400px; overflow-x: hidden;'>

                        <table class = 'C2summaryTable'>
                        <tr>
                            <th class = 'C2FlagColumn'>Flags <br> </th>
                            <th class = 'C2TotalCol'>Total Instances <br> </th>
                        </tr>

                        """;

                       
                        ArrayList<FLAG> flags = jdbc.getFlags();
                         //if state = all, set array list normally
                        //if state = specific, have extre method(state) method

                          


                   

                    

                        try{
                            if(tableData.get(0).getColumn1() == null){
                                
                                html += "</table>";
                                html += "No Data";
                            }
                            else{

                        
                                for (FLAG flag : flags){
                                    html += "<tr><td>" + flag.getFlag() +  " | " +  flag.getDescription() + " </td><td>";

                                    boolean found = false;
                                    for (rowData row : flagCounts){
                                        if (row.getColumn1().equals(flag.getFlag())) {
                                            html += row.getColumn2();
                                            found = true;
                                            break;
                                        }
                                        

                                    }
                                    if (!found){
                                        html += "0";
                                    }
                                    
                                    html += "</td> </tr>";
                                }
                                html += "</table>";
                             }
                        }
                        catch(Exception e) {
                            
                            html += "</table>";
                            html += "No Data";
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

    public static String convertSortMethod(String sortMethod, String metric){
        String result = null;

        if (sortMethod.equals("l.site")){
            result = "Station ID Number";

        }

        else if (sortMethod.equals("l.name")){
            result = "Station Name";

        }
        
        else if (sortMethod.equals("l.state")){
            result = "State";

        }
        
        else if (sortMethod.equals("o.dmy")){
            result = "Date";

        }

        
        else if (sortMethod.equals("l.name")){
            result = "Station Name";

        }
        
        else if (sortMethod.equals(metric)){
            result = metric;

        }


        return result;
    }

}
