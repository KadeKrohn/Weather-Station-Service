package app;

import java.util.ArrayList;

// guys what the hell is this
//import javax.xml.crypto.Data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;


/**
 * Class for Managing the JDBC Connection to a SQLLite Database.
 * Allows SQL queries to be used with the SQLLite Databse in Java.
 *
 * @author Santha Sumanasekara, 2021. email: santha.sumanasekara@rmit.edu.au
 * @author Timothy Wiley, 2023. email: timothy.wiley@rmit.edu.au
 * @author Halil Ali, 2024. email: halil.ali@rmit.edu.au
 * @editor David Eccles, 2025 email: david.eccles@rmit.edu
 */

public class JDBCConnection {

    // Name of database file (contained in database folder)
   //public static final String DATABASE_og = "jdbc:sqlite:database/climate.db"; //this is the og one given that DOESNT work
    public static final String DATABASE = "jdbc:sqlite:cosc2803-2502-apr25-studio-project/cosc2803-2502-apr25-studio-project/database/climate.db";
   
    /**
     * This creates a JDBC Object so we can keep talking to the database
     */
    public JDBCConnection() {
        System.out.println("Created JDBC Connection Object");
    }

    /**
     * Get all of the Flag Descriptions
     */
    public ArrayList<FLAG> getFlags() {
        // Create the ArrayList of FlagQuality objects to return
        // Create an array called flags
        ArrayList<FLAG> flags = new ArrayList<FLAG>();

        // Setup the variable for the JDBC connection
        Connection connection = null;

        try {
            // Connect to JDBC database
            connection = DriverManager.getConnection(DATABASE);

            // Prepare a new SQL Query & Set a timeout
            Statement statement = connection.createStatement();
            // put in a timeout incase the db is not running
            statement.setQueryTimeout(30);

            // The SQL Query to be executed 
            String query = "SELECT * FROM FlagQuality";
            
            // Put the SQL results into a result set
            ResultSet results = statement.executeQuery(query);

            // Process all of the results
            while (results.next()) {
                // Lookup the columns we need
                String flagtype     = results.getString("flag");
                String description  = results.getString("description");

                // Create an FLAG Object
                FLAG flagsObj = new FLAG(flagtype, description);

                // Add the FLAG object to the flags array
                flags.add(flagsObj);
            }

            // Close the statement because we are done with it
            statement.close();
        } catch (SQLException e) {
            // If there is an error, lets just pring the error
            System.err.println(e.getMessage());
        } finally {
            // Safety code to cleanup
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }

        // Finally we return all of the countries
        return flags;
    }

    // TODO: HANNAH'S METHODS: SUB-TASKS A ----------------------------------------------------

    //--------------------------LEVEL 1, SUBTASK A ------------------------
    public ArrayList<String> getDateRange() {
        ArrayList<String> dateRange = new ArrayList<String>();
        String minDate = "";
        String maxDate = "";
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select strftime('%d/%m/%Y', min(date)) as minDate, strftime('%d/%m/%Y', max(date)) as maxDate from DateTime";
            ResultSet results = statement.executeQuery(query);
            minDate  = results.getString("minDate");
            maxDate  = results.getString("maxDate");
            dateRange.add(minDate);
            dateRange.add(maxDate);

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return dateRange;
    }

    public ArrayList<String> getLowestTemp() {
        ArrayList<String> data = new ArrayList<String>();
        String lowestTemp = "";
        String station = "";
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select min(o.mintemp), l.name from observation o join location l on l.site=o.location";
            ResultSet results = statement.executeQuery(query);

            lowestTemp  = results.getString("min(o.mintemp)");
            station  = results.getString("name");
            data.add(lowestTemp);
            data.add(station);

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

    public ArrayList<String> getHighestRainfall() {
        ArrayList<String> data = new ArrayList<String>();
        String rainfall = "";
        String station = "";
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select max(o.precip), l.name from observation o join location l on l.site=o.location";
            ResultSet results = statement.executeQuery(query);

            rainfall  = results.getString("max(o.precip)");
            station  = results.getString("name");
            data.add(rainfall);
            data.add(station);

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

    //--------------------------LEVEL 2, SUBTASK A ------------------------
    // updated change for usability testing - now only creates 1 table with data combined
    //uses diff technique to create table output - html directly made here instead of in extra method
    public String getDataByStation(String location, String metric, String startLat, String endLat, String sortClimate) {
        rowData metricData = getMetricAndMeasure(metric); 
        
        String measurement = "";
        if (metricData.getColumn3() != null) {
            measurement = metricData.getColumn3();
            measurement = measurement.substring(1, measurement.length()-1);
        }
        
        String html = "<table>";
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            //for some reason i cant get this to work when using """ lol so it's in a single line!
            String query = "select l.name, l.region, l.site, l.lat, round(avg(o."+ metric +"),4) as avg from observation o join location l on l.site = o.Location join datetime dt on o.dmy = dt.date where state='" + location + "' and lat between " + startLat + " and " + endLat +" and o."+metric+" is not null group by l.name order by " + sortClimate;

            ResultSet results = statement.executeQuery(query);
            if (results.next() == false) {
                html = html + "<h4><i>Search returned no results</i></h4>";
            }
            else {
                html = html + """
                    <tr>
                        <th>Station Name</th>
                        <th style='width: 20%;'>Region</th>
                        <th>Site Number</th>
                        <th style='width: 14%;'>Station Latitude</th>
                    """;
                html = html + "<th style='width: 20%;'>Average " + metricData.getColumn2() + "</th></tr>";

                while (results.next()) {
                    String column1 = results.getString("name");
                    String column2 = results.getString("region");
                    String column3 = results.getString("site");
                    String column4 = results.getString("lat");
                    String column5 = results.getString("avg");

                    html = html + "<tr> <td>"  + column1 + "</td>";
                    html = html + "<td>"  + column2 + "</td>";
                    html = html + "<td>"  + column3 + "</td> ";
                    html = html + "<td>"  + column4 + "</td>";
                    html = html + "<td>"  + column5 + " "+measurement + "</td> </tr>";
                }
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return html;
    }

    //usability testing feedback: add measurements in and make heading dynamic
    public rowData getMetricAndMeasure(String metric) {
        rowData data = new rowData();

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

           
            String query = "select field, plainlanguagefield, fieldunits from metadata where field = '"+metric+"'";

            ResultSet results = statement.executeQuery(query);

            String column1 = results.getString("field");
            String column2 = results.getString("plainlanguagefield");
            String column3 = results.getString("fieldunits");

            data.setColumn1(column1);
            data.setColumn2(column2);
            data.setColumn3(column3);
            
            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

    //--------------------------LEVEL 3, SUBTASK A ------------------------

    //this gets just the reference station ONLY
    public ArrayList<rowData> getReferenceStationData(String startDate1, String endDate1, String startDate2, String endDate2, String timeInterval, String refStation, String metric) {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);
            
            //very messy query i apologise in advance 🙏🏼🙏🏼
            String query = "";
            query = query + "select l.name as station, round(avg(o." + metric + "),2) as avg1, round(avg(o1." + metric + "),2) as avg2, ";
            query = query + "round((avg(o1." + metric + ")-avg(o."+ metric +"))/avg(o1."+ metric +")*100,2) as change, '0.00%' as difference from observation o ";
            query = query + "join datetime dt on o.dmy = dt.date ";
            query = query + "join location l on l.site = o.location ";
            query = query + "join observation o1 on l.site = o1.location ";
            query = query + "where l.name = '" + refStation +"' and o.dmy between '" + startDate1 +"' and '" + endDate1 + "'  ";
            query = query + "and o1.dmy between '" + startDate2 + "' and '"+ endDate2 +"' ";
            query = query + "and o."+ metric + " is not null and o1." +metric + " is not null ";
            query = query + "group by dt." + timeInterval;
            ResultSet results = statement.executeQuery(query);

            rowData metricData = getMetricAndMeasure(metric); 
            String measurement = "";
            if (metricData.getColumn3() != null) {
                measurement = metricData.getColumn3();
                measurement = measurement.substring(1, measurement.length()-1);
            }

            String column1 = results.getString("station");
            String column2 = results.getString("avg1");
            column2 = column2 + " " + measurement;
            String column3 = results.getString("avg2");
            column3 = column3 + " " + measurement;
            String column4 = results.getString("change");
            String column5 = results.getString("difference");

            rowData obj = new rowData(column1, column2, column3, column4, column5);
            data.add(obj);

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

    //this gets ALL OTHER station data that is SIMILAR to reference station
    //'change' parameter is the REFERENCE station's change. this is used to calculate the difference
    public ArrayList<rowData> getOtherStationData(String startDate1, String endDate1, String startDate2, String endDate2, String timeInterval, int numStations, String metric, String stateTer, double change, String refStationName) {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

        //blank assignment - this is changed later on
        String query="";

        //these two if-else statements have basically the exact same query, except 'difference' is calculated differnetly
        //if change is bigger than 0, subtract it from the station's change
        if (change > 0) {
        query =
            "select l.name as station, round(avg(o."+metric+"),2) as avg1, round(avg(o1."+metric+"),2) as avg2, (avg(o1."+metric+")-avg(o."+metric+"))/avg(o1."+metric+")*100 as change,"
            +" abs((avg(o1."+metric+")-avg(o."+metric+"))/avg(o1."+metric+")*100-"+ change +")"  
            +" as difference from observation o" 
            +" join datetime dt on o.dmy = dt.date"
            +" join location l on l.site = o.location"
            +" join observation o1 on l.site = o1.location"
            +" join datetime dt1 on o1.dmy = dt1.date"
            +" where l.state = '"+stateTer+"' and o.dmy between '"+startDate1+"' and '"+endDate1+"'"
            +" and l.name not like '" + refStationName + "'"  
            +" and o1.dmy between '"+startDate2+"' and '"+endDate2+"'"
            +" and o1."+metric+" is not null and o."+metric+" is not null"
            +" group by l.site, dt." + timeInterval
            +" order by difference asc"
            +" limit " + numStations;
        }

    //if change is less than 0, add the absolute value. also added =0 cuz i dont think it matters if u add 0 lol
    else if (change <= 0) {
        query =
            "select l.name as station, round(avg(o."+metric+"),2) as avg1, round(avg(o1."+metric+"),2) as avg2, (avg(o1."+metric+")-avg(o."+metric+"))/avg(o1."+metric+")*100 as change,"
            +" abs((avg(o1."+metric+")-avg(o."+metric+"))/avg(o1."+metric+")*100 + abs("+ change +"))"  
            +" as difference from observation o" 
            +" join datetime dt on o.dmy = dt.date"
            +" join location l on l.site = o.location"
            +" join observation o1 on l.site = o1.location"
            +" join datetime dt1 on o1.dmy = dt1.date"
            +" where l.state = '"+stateTer+"' and o.dmy between '"+startDate1+"' and '"+endDate1+"'"
            +" and l.name not like '" + refStationName + "'"  
            +" and o1.dmy between '"+startDate2+"' and '"+endDate2+"'"
            +" and o1."+metric+" is not null and o."+metric+" is not null"
            +" group by l.site, dt." + timeInterval
            +" order by difference asc"
            +" limit " + numStations;
        }

        rowData metricData = getMetricAndMeasure(metric); 
        String measurement = "";
        if (metricData.getColumn3() != null) {
            measurement = metricData.getColumn3();
            measurement = measurement.substring(1, measurement.length()-1);
        }

            ResultSet results = statement.executeQuery(query);
            while (results.next()) {
                String column1 = results.getString("station");
                String column2 = results.getString("avg1") + " " + measurement;
                String column3 = results.getString("avg2") + " " + measurement;

                //round the doubles to 2 dec places
                double column4 = results.getDouble("change");
                String column4Result = String.format("%.2f", column4);

                double column5 = results.getDouble("difference");
                String column5Result = String.format("%.2f", column5);

                //add negative or positive symbol depending on if refChange (change) is bigger or smaller than column4 
                //this actually also sorts the difference column too?? somehow?? idk but ill take it
                if (change < column4) {
                    column5Result = "+" + column5Result;
                }
                else if (change > column4) {
                    column5Result = "-" + column5Result;
                }

                rowData obj = new rowData(column1, column2, column3, column4Result, column5Result);
                data.add(obj);
            }
            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

    // TODO: KADE'S METHODS: SUB-TASKS B ---------------------------------------------------------

    // level 1

    public ArrayList<rowData> getPersonas() {
    ArrayList<rowData> data = new ArrayList<>();
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT Name, Age, Ethnicity, Background, Needs, Goals, Experience FROM Personas";
        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            String name = results.getString("Name");
            String age = results.getString("Age");
            String ethnicity = results.getString("Ethnicity");
            String background = results.getString("Background");
            String needs = results.getString("Needs");
            String goals = results.getString("Goals");
            String experience = results.getString("Experience");

            // You can use all 7 if needed. Here we use name + needs as a starting point.
            rowData obj = new rowData(name, needs, age, ethnicity, background, goals, experience);
            data.add(obj);
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println("getPersonas error: " + e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return data;
}




    // level 2

    // Method for detailed metric rows by station/date
public ArrayList<rowData> getDataByMetric(String state, String metric, String startID, String endID, String startDate, String endDate, String sort) {
    ArrayList<rowData> data = new ArrayList<>();
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT l.site AS siteID, dt.date AS date, ROUND(o." + metric + ", 2) AS value " +
                       "FROM observation o " +
                       "JOIN location l ON o.location = l.site " +
                       "JOIN datetime dt ON o.dmy = dt.date " +
                       "WHERE l.state = '" + state + "' " +
                       "AND l.site BETWEEN " + startID + " AND " + endID + " " +
                       "AND dt.date BETWEEN '" + startDate + "' AND '" + endDate + "' " +
                       "AND o." + metric + " IS NOT NULL " +
                       "ORDER BY o." + metric + " DESC " +
                       "LIMIT 100";

        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            String column1 = results.getString("siteID");
            String column2 = results.getString("date");
            String column3 = results.getString("value");
            rowData row = new rowData(column1, column2, column3);
            data.add(row);
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return data;
}

// Method for metric average by state
// Method for metric average by state
public ArrayList<rowData> getStateData(String state, String metric, String sort) {
    ArrayList<rowData> data = new ArrayList<>();
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT l.state AS stateName, '" + metric + "' AS metricLabel, ROUND(AVG(o." + metric + "), 2) AS avgValue " +
                       "FROM observation o " +
                       "JOIN location l ON o.location = l.site " +
                       "WHERE l.state = '" + state + "' " +
                       "AND o." + metric + " IS NOT NULL " +
                       "GROUP BY l.state " +
                       "ORDER BY avgValue DESC";

        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            String column1 = results.getString("stateName");      // e.g., "VIC"
            String column2 = results.getString("metricLabel");    // e.g., "Rainfall"
            String column3 = results.getString("avgValue");       // e.g., "15.2"
            rowData row = new rowData(column1, column2, column3);
            data.add(row);
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println(e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return data;
}

// Add this in JDBCConnection.java
public ArrayList<rowData> getAllMetricsWithLabels() {
    ArrayList<rowData> metrics = new ArrayList<>();
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        String query = "SELECT Field, attrDescription FROM metadata " +
                       "WHERE fromTable = 'Observation' " +
                       "AND Field NOT LIKE '%Qual%' AND Field NOT LIKE '%Days%' " +
                       "AND Field NOT LIKE 'Location' AND Field NOT LIKE 'DMY' " +
                       "ORDER BY Field ASC";

        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            String field = results.getString("Field");
            String label = results.getString("attrDescription");

            // Trim and clean label if needed
            label = label.replaceAll("^\\*+\\s*", "").trim();
            metrics.add(new rowData(field, label));
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println("getAllMetricsWithLabels: " + e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return metrics;
}




    // level 3
   public ArrayList<rowData> getSimilarMetricsOverTwoPeriods(String referenceMetric, int numMetrics,
                                                           String startDate1, String endDate1,
                                                           String startDate2, String endDate2,
                                                           String timeInterval) {
    ArrayList<rowData> data = new ArrayList<>();
    Connection connection = null;

    try {
        connection = DriverManager.getConnection(DATABASE);
        Statement statement = connection.createStatement();
        statement.setQueryTimeout(30);

        // First: Calculate the % change of the reference metric
        String refMetricLower = referenceMetric.toLowerCase();  // ensure case matches DB
        String refQuery = String.format(
            "SELECT " +
            "ROUND(AVG(CASE WHEN o.dmy BETWEEN '%s' AND '%s' THEN o.%s END), 2) AS avg1, " +
            "ROUND(AVG(CASE WHEN o.dmy BETWEEN '%s' AND '%s' THEN o.%s END), 2) AS avg2 " +
            "FROM observation o " +
            "WHERE o.%s IS NOT NULL;",
            startDate1, endDate1, refMetricLower,
            startDate2, endDate2, refMetricLower,
            refMetricLower
        );

        ResultSet refResult = statement.executeQuery(refQuery);
        if (!refResult.next()) {
            System.err.println("Reference metric data not found.");
            return data;
        }

        double avg1 = refResult.getDouble("avg1");
        double avg2 = refResult.getDouble("avg2");
        double refChange = (avg2 - avg1) / avg1 * 100;

        // Now get all metrics from the metadata table for Observation table
        ArrayList<String> metricList = new ArrayList<>();
        ResultSet metrics = statement.executeQuery(
            "SELECT Field FROM MetaData WHERE fromTable = 'Observation' AND Field NOT LIKE '%Qual%' AND Field NOT LIKE '%Days%' AND Field NOT LIKE '%Num%' AND Field NOT LIKE '%Measure%' AND Field NOT LIKE '%okta%' COLLATE NOCASE;"
        );
        while (metrics.next()) {
            String field = metrics.getString("Field").toLowerCase();
            if (!field.equals(refMetricLower)) {
                metricList.add(field);
            }
        }

        // Build metric similarity list
        for (String metric : metricList) {
            String metricQuery = String.format(
                "SELECT " +
                "ROUND(AVG(CASE WHEN o.dmy BETWEEN '%s' AND '%s' THEN o.%s END), 2) AS avg1, " +
                "ROUND(AVG(CASE WHEN o.dmy BETWEEN '%s' AND '%s' THEN o.%s END), 2) AS avg2 " +
                "FROM observation o " +
                "WHERE o.%s IS NOT NULL;",
                startDate1, endDate1, metric,
                startDate2, endDate2, metric,
                metric
            );

            ResultSet result = statement.executeQuery(metricQuery);
            if (result.next()) {
                double mAvg1 = result.getDouble("avg1");
                double mAvg2 = result.getDouble("avg2");

                if (mAvg1 != 0) {
                    double change = (mAvg2 - mAvg1) / mAvg1 * 100;
                    double diff = Math.abs(change - refChange);

                    data.add(new rowData(metric, String.format("%.2f", mAvg1), String.format("%.2f", mAvg2),
                            String.format("%.2f", change), String.format("%.2f", diff)));
                }
            }
        }

        // Sort by similarity (difference from reference)
        data.sort((a, b) -> {
            double diff1 = Double.parseDouble(a.getColumn5());
            double diff2 = Double.parseDouble(b.getColumn5());
            return Double.compare(diff1, diff2);
        });

        // Trim to required number
        if (data.size() > numMetrics) {
            data = new ArrayList<>(data.subList(0, numMetrics));
        }

        statement.close();
    } catch (SQLException e) {
        System.err.println("getSimilarMetricsOverTwoPeriods error: " + e.getMessage());
    } finally {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    return data;
}






    // TODO: ALEX'S METHODS: SUB-TASKS C ----------------------------------------------------------
    




    //1C work

    //obtain all data table names and put them into a dropdown:
      public ArrayList<rowData> getDataTableList() {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select distinct fromtable from metadata order by fromtable;" ;
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("fromtable");

                rowData obj = new rowData(column1);
                data.add(obj);
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }
    



    //Access all metadata table information

    public ArrayList<rowData> getMetadataData(String DataTable) {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select * from metadata where fromtable like '" + DataTable + "';" ;
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column2 = results.getString("Field");
                String column3 = results.getString("Description");
                String column1 = results.getString("fromTable");

                rowData obj = new rowData(column1, column2, column3);
                data.add(obj);
            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }


    //TODO: 2C work

    //get the list of weather stations and the id's that corrispond to them
    public ArrayList<rowData> getLocations() {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select * from location order by name;";
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("name");
                String column2 = results.getString("site");
                

                rowData obj = new rowData(column1, column2);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }


    //Get the list or metrics that the user can select and search with
       public ArrayList<rowData> getMetricList() {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = """
                    select field, plainlanguagefield, fieldunits from metadata 
                        where fromTable like '%observation%' 
                        and field not like 'location' 
                        and field not like 'DMY' 
                        and field not like '%qual%' 
                        and field not like '%raindaysmea%'
                        and field not like '%evaydays%'
                        and field not like '%mintempdays%' 
                        and field not like '%maxtempdays%';

                """;



            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("field");
                String column2 = results.getString("plainlanguagefield");
                String column3 = results.getString("fieldunits");
                

                rowData obj = new rowData(column1, column2, column3);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }
    

    // get the quality counts from method get2CThreatsToClimateData
    public ArrayList<rowData> get2CQualityCount(String station1, String station2, String dateRange1, String dateRange2, String metric) {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            try {
                if(Integer.parseInt(station1) < Integer.parseInt(station2)){
                    

                }
                else if (Integer.parseInt(station1) > Integer.parseInt(station2)){
                    String hold = station1;
                    station1 = station2;
                    station2 = hold;


                }   
             }
             catch (Exception e) {
                station1 = "0";
                station2 = "0";


             }
            

            String query = "WITH Data AS";
            query += "( SELECT l.site, l.name, o.dmy, o." + metric + ", coalesce( o." + metric + "Qual, 'X') as " + metric + "Qual FROM location AS l  JOIN observation AS o ON o.location = l.site  JOIN DateTime AS d ON o.dmy = d.date WHERE (l.site BETWEEN CAST(" +station1 + " as INTEGER) AND CAST(" + station2 + "  as INTEGER))   AND (o.dmy BETWEEN '" + dateRange1 + "' AND '" + dateRange2 + "')  AND o." + metric + " is not null   )";
            query += "SELECT f.flag, COUNT(d." + metric + "Qual) AS flag_count FROM Data d JOIN flagquality f ON d." + metric + "Qual like f.flag GROUP BY f.flag ORDER BY f.flag;";
            
          

            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("flag");
                String column2 = results.getString("flag_count");
                

                rowData obj = new rowData(column1, column2);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }




    //Get the total quality counts from the method get2CThreatsToClimateData but sorted by state
        public ArrayList<rowData> get2CQualityCount(String station1, String station2, String dateRange1, String dateRange2, String metric, String state) {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            try {
                if(Integer.parseInt(station1) < Integer.parseInt(station2)){
                    

                }
                else if (Integer.parseInt(station1) > Integer.parseInt(station2)){
                    String hold = station1;
                    station1 = station2;
                    station2 = hold;


                }   
             }
             catch (Exception e) {
                station1 = "0";
                station2 = "0";


             }
         


            String query = "WITH Data AS";
            query += "( SELECT l.site, l.name, o.dmy, o." + metric + ", coalesce( o." + metric + "Qual, 'X') as " + metric + "Qual FROM location AS l  JOIN observation AS o ON o.location = l.site  JOIN DateTime AS d ON o.dmy = d.date WHERE (l.site BETWEEN CAST(" + station1 + " as INTEGER) AND CAST(" + station2 + "  as INTEGER))   AND (o.dmy BETWEEN '" + dateRange1 + "' AND '" + dateRange2 + "') AND (l.state like '"+ state + "') AND o." + metric + " is not null   )";
            query += "SELECT f.flag, COUNT(d." + metric + "Qual) AS flag_count FROM Data d JOIN flagquality f ON d." + metric + "Qual like f.flag GROUP BY f.flag ORDER BY f.flag;";
            
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("flag");
                String column2 = results.getString("flag_count");
                

                rowData obj = new rowData(column1, column2);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

     public ArrayList<rowData> get2CThreatsToClimateData(String station1, String station2, String dateRange1, String dateRange2, String metric, String C2SortMethod, String C2ChooseAscDesc) {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            
            try {
                if(Integer.parseInt(station1) < Integer.parseInt(station2)){
                    

                }
                else if (Integer.parseInt(station1) > Integer.parseInt(station2)){
                    String hold = station1;
                    station1 = station2;
                    station2 = hold;


                }   
             }
             catch (Exception e) {
                station1 = "0";
                station2 = "0";


             }
      

            String query = "SELECT CAST(l.site as INTEGER) as site, l.name, l.state as state, o.dmy, o." + metric + ", coalesce( o." + metric + "Qual, 'X') as " + metric + "Qual FROM location AS l  JOIN observation AS o ON o.location = l.site  JOIN DateTime AS d ON o.dmy = d.date WHERE (l.site BETWEEN CAST(" +station1 + " as INTEGER) AND CAST(" + station2 + "  as INTEGER) )   AND (o.dmy BETWEEN '" + dateRange1 + "' AND '" + dateRange2 + "')  AND o." + metric + " is not null Order By " + C2SortMethod + " " + C2ChooseAscDesc + ";";
            
            
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("site");
                String column2 = results.getString("dmy");
                String column3 = results.getString(metric);
                String column4 = results.getString(metric + "qual");
                String column5 = results.getString("name");
                String column6 = results.getString("state");
                

                rowData obj = new rowData(column1, column2, column3, column4, column5, column6);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }


    //select distinct state from location order by state;

      public ArrayList<rowData> getStateList() {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            
        
           

            String query = "select * from states order by state;";
            
            
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("state");
                String column2 = results.getString("plainLabel");
              

                rowData obj = new rowData(column1, column2);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }

     public String convertState(String state) {
        String convertedString = null;
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select * from states where state like '" + state +  "';";
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                
                String Result = results.getString("plainLabel");
                

                convertedString = Result;

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return convertedString;
    }
    



    //TODO: 3C work

        //get time interval list

        
      public ArrayList<rowData> getTimeIntervals() {
        ArrayList<rowData> data = new ArrayList<rowData>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            
        
           

            String query = "select * from metadata where fromtable like 'datetime' and field not like 'date' and field not like 'DayofWeek' and field not like 'HalfYear' and field not like 'Quarter' and field not like 'Month' and field not like 'MonthNum' and field not like 'week' order by field;";
            
            
            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("field");
              

                rowData obj = new rowData(column1);
                data.add(obj);

            }

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }


        
      public ArrayList<Integer> getIntervalInput(String Interval, String StartYear, String EndYear) {
        ArrayList<Integer> data = new ArrayList<Integer>();
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            
        
           

            String query = "select DISTINCT /*interval*/ "+ Interval +" from datetime where year between /*year1 */ '" + StartYear + "' and /*year2 */ '" + EndYear + "';";
            
            
            ResultSet results = statement.executeQuery(query);

            
                while (results.next()){
                    int col1 = Integer.parseInt(results.getString(Interval));

                    data.add(col1);
                  

                }

                if (data.size() >= 2){
                        data.add( 1, (data.get(1) -  1));

                }
               
                

             
            

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }



       public ArrayList<rowData> getC3TableData(String Interval, String StartYear, String EndYear, String locationName, String metric, ArrayList<Integer> times) {
          ArrayList<Integer> time = times;
        
        
        Connection connection = null;

        ArrayList<rowData> data = new ArrayList<>();

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            
        
           
        if (time.size() == 0){

        }
        else {

        
            String query = """
            With data as (
                select l.name, o.location, d.year,
                coalesce(count(o.precip),'0')  as precipitation,
                coalesce(count(o.raindaysnum),'0') as NumberOfRainyDays, 
                coalesce(count(o.evap),'0') as Evaporation,
                
                round(coalesce(avg(o.maxtemp),'0'), 2) as MaximumTemperature,
                round(coalesce(avg(o.mintemp),'0'), 2) as MinimumTemperature,
                
                coalesce(count(o.Humid00),'0') as HumidityAt00,
                coalesce(count(o.Humid03),'0') as HumidityAt03,
                coalesce(count(o.Humid06),'0') as HumidityAt06,
                coalesce(count(o.Humid09),'0') as HumidityAt09,
                coalesce(count(o.Humid12),'0') as HumidityAt12,
                coalesce(count(o.Humid15),'0') as HumidityAt15,
                coalesce(count(o.Humid18),'0') as HumidityAt18,
                coalesce(count(o.Humid21),'0') as HumidityAt21,
                coalesce(count(o.Sunshine),'0') as Sunshine,
                coalesce(count(Okta00),'0') as CloudCount00,
                coalesce(count(Okta03),'0') as CloudCount03,
                coalesce(count(Okta06),'0') as CloudCount06,
                coalesce(count(Okta09),'0') as CloudCount09,
                coalesce(count(Okta12),'0') as CloudCount12,
                coalesce(count(Okta15),'0') as CloudCount15,
                coalesce(count(Okta18),'0') as CloudCount18,
                coalesce(count(Okta21),'0') as CloudCount21
            
                from observation as o 
                join location as l on  (o.location = l.site) and (l.site like '""";

            query += locationName;


		   query += """
		   ')
                join datetime as d on o.dmy = d.date
                
                where """;
                
                
                
               query += " (d." + Interval + " between '" + time.get(0) + "' and '" +  time.get(1) + "')";
           



           


		   query += """
                group by l.name 
                order by l.name
                ),
        
        data01 as (
            select l.name, o.location, d.year,
                coalesce(count(o.precip),'0')  as precipitation,
                coalesce(count(o.raindaysnum),'0') as NumberOfRainyDays, 
                coalesce(count(o.evap),'0') as Evaporation,
                
                round(coalesce(avg(o.maxtemp),'0'), 2) as MaximumTemperature,
                round(coalesce(avg(o.mintemp),'0'), 2) as MinimumTemperature,
                
                coalesce(count(o.Humid00),'0') as HumidityAt00,
                coalesce(count(o.Humid03),'0') as HumidityAt03,
                coalesce(count(o.Humid06),'0') as HumidityAt06,
                coalesce(count(o.Humid09),'0') as HumidityAt09,
                coalesce(count(o.Humid12),'0') as HumidityAt12,
                coalesce(count(o.Humid15),'0') as HumidityAt15,
                coalesce(count(o.Humid18),'0') as HumidityAt18,
                coalesce(count(o.Humid21),'0') as HumidityAt21,
                coalesce(count(o.Sunshine),'0') as Sunshine,
                coalesce(count(Okta00),'0') as CloudCount00,
                coalesce(count(Okta03),'0') as CloudCount03,
                coalesce(count(Okta06),'0') as CloudCount06,
                coalesce(count(Okta09),'0') as CloudCount09,
                coalesce(count(Okta12),'0') as CloudCount12,
                coalesce(count(Okta15),'0') as CloudCount15,
                coalesce(count(Okta18),'0') as CloudCount18,
                coalesce(count(Okta21),'0') as CloudCount21
            
                from observation as o 
                join location as l on  (o.location = l.site) and (l.site like '""";

                query += locationName;

		   query += """
		   ')
                join datetime as d on o.dmy = d.date
                
                where

                """;
                    
                
                
                query += " (d." + Interval + " between '" + time.get(2) + "' and '" +  time.get(3) + "')";
                      
                
                query +=  """
                group by l.name 
                order by l.name
                ),
            
            union1 as (

                SELECT 'Name' as metric, name as value1 FROM data 
                UNION ALL SELECT 'Location', location FROM data
                UNION ALL SELECT 'Year', year FROM data
                UNION ALL SELECT 'Precipitation', precipitation FROM data
                UNION ALL SELECT 'NumberOfRainyDays', NumberOfRainyDays FROM data
                UNION ALL SELECT 'Evaporation', Evaporation FROM data
                UNION ALL SELECT 'MaximumTemperature', MaximumTemperature FROM data
                UNION ALL SELECT 'MinimumTemperature', MinimumTemperature FROM data
                UNION ALL SELECT 'HumidityAt00', HumidityAt00 FROM data
                UNION ALL SELECT 'HumidityAt03', HumidityAt03 FROM data
                UNION ALL SELECT 'HumidityAt06', HumidityAt06 FROM data
                UNION ALL SELECT 'HumidityAt09', HumidityAt09 FROM data
                UNION ALL SELECT 'HumidityAt12', HumidityAt12 FROM data
                UNION ALL SELECT 'HumidityAt15', HumidityAt15 FROM data
                UNION ALL SELECT 'HumidityAt18', HumidityAt18 FROM data
                UNION ALL SELECT 'HumidityAt21', HumidityAt21 FROM data
                UNION ALL SELECT 'Sunshine', Sunshine FROM data
                UNION ALL SELECT 'CloudCount00', CloudCount00 FROM data
                UNION ALL SELECT 'CloudCount03', CloudCount03 FROM data
                UNION ALL SELECT 'CloudCount06', CloudCount06 FROM data
                UNION ALL SELECT 'CloudCount09', CloudCount09 FROM data
                UNION ALL SELECT 'CloudCount12', CloudCount12 FROM data
                UNION ALL SELECT 'CloudCount15', CloudCount15 FROM data
                UNION ALL SELECT 'CloudCount18', CloudCount18 FROM data
                UNION ALL SELECT 'CloudCount21', CloudCount21 FROM data
                ),
                

            union2 as (

                SELECT 'Name' as metric, name as value2 FROM data01
                UNION ALL SELECT 'Location', location FROM data01
                UNION ALL SELECT 'Year', year FROM data01
                UNION ALL SELECT 'Precipitation', precipitation FROM data01
                UNION ALL SELECT 'NumberOfRainyDays', NumberOfRainyDays FROM data01
                UNION ALL SELECT 'Evaporation', Evaporation FROM data01
                UNION ALL SELECT 'MaximumTemperature', MaximumTemperature FROM data01
                UNION ALL SELECT 'MinimumTemperature', MinimumTemperature FROM data01
                UNION ALL SELECT 'HumidityAt00', HumidityAt00 FROM data01
                UNION ALL SELECT 'HumidityAt03', HumidityAt03 FROM data01
                UNION ALL SELECT 'HumidityAt06', HumidityAt06 FROM data01
                UNION ALL SELECT 'HumidityAt09', HumidityAt09 FROM data01
                UNION ALL SELECT 'HumidityAt12', HumidityAt12 FROM data01
                UNION ALL SELECT 'HumidityAt15', HumidityAt15 FROM data01
                UNION ALL SELECT 'HumidityAt18', HumidityAt18 FROM data01
                UNION ALL SELECT 'HumidityAt21', HumidityAt21 FROM data01
                UNION ALL SELECT 'Sunshine', Sunshine FROM data01
                UNION ALL SELECT 'CloudCount00', CloudCount00 FROM data01
                UNION ALL SELECT 'CloudCount03', CloudCount03 FROM data01
                UNION ALL SELECT 'CloudCount06', CloudCount06 FROM data01
                UNION ALL SELECT 'CloudCount09', CloudCount09 FROM data01
                UNION ALL SELECT 'CloudCount12', CloudCount12 FROM data01
                UNION ALL SELECT 'CloudCount15', CloudCount15 FROM data01
                UNION ALL SELECT 'CloudCount18', CloudCount18 FROM data01
                UNION ALL SELECT 'CloudCount21', CloudCount21 FROM data01
                )
        Select one.metric, one.value1, two.value2 from union1 as one
            join union2 as two on one.metric = two.metric

;
            
            
            
            
            
            
            """;
            


            ResultSet results = statement.executeQuery(query);

            while (results.next()) {
                String column1 = results.getString("metric");
                String column2 = results.getString("value1");
                String column3 = results.getString("value2");
                String column4 = null;
                

                if ( (Character.isDigit(column2.charAt(0))) ){


                    double value1 = Double.parseDouble(column2);
                    double value2 = Double.parseDouble(column3);


                    double change = 0.0;

                    if (value1 == 0.0) {
                            if (value2 == 0.0) {
                                change = 0.0;  // No change
                            } else {
                                change = 100.0;  // Full change from 0 to something
                            }
                    } 
                    else {
                            change = ((value2 - value1) / value1) * 100.0;
                    }
                   

           

                    change = Math.round(change * 100.0) / 100.0;

                    column4 = Double.toString(change);


                    




                }
                else {
                    
                    column4 = "bingus";
                    
                }


                if ((column2.equals("0") ) || (column3.equals("0"))){
                    continue;


                }

                

                rowData obj = new rowData(column1, column2, column3, column4);
                data.add(obj);

            }
            if (data.size() >= 3){
                 data.remove(0);
                data.remove(0);
                data.remove(0);


               


            }
           
            
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).getColumn1() != null && data.get(i).getColumn1().equals(convertMetric(metric) )) {
                    Collections.swap(data, 0, i);
             
                    break; 
                }
            }

            statement.close();
        }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
           
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }


    public String SiteToName(String site) {
        String data = null;


      
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            String query = "select name from location where site like '" + site + "';";
            ResultSet results = statement.executeQuery(query);

            data  = results.getString("name");
        
     

            statement.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }


 public ArrayList<rowData> averageOfSelectedMetric(String Interval, String StartYear, String EndYear, String locationName, String metric, ArrayList<Integer> times) {
          ArrayList<Integer> time = times;
        
        
        Connection connection = null;

        ArrayList<rowData> data = new ArrayList<>();

        try {
            connection = DriverManager.getConnection(DATABASE);
            Statement statement = connection.createStatement();
            statement.setQueryTimeout(30);

            
        
           
        if (time.size() == 0){

        }
        else {
            String query1 = """
                    With data as (
                        select l.name, o.location, d.year,
                        coalesce(avg(""";

                        query1 +="o." + metric;
                        
                       query1 += """
                        ),'0')  as """;

                        query1 += " " + convertMetric(metric);
                        
                       query1 += """
                        
                        

                        from observation as o
                        join location as l on  (o.location = l.site) and (l.site like '""";

                                query1 += locationName;


                            query1 += """
                            ')
                            join datetime as d on o.dmy = d.date

                            where
                            """;
                
                
                            
                            query1 += " (d." + Interval + " between '" + time.get(0) + "' and '" +  time.get(1) + "')";
                        



                        


                        query1 += """
                  
                                
                            group by l.name
                            order by l.name
                            ),

                    data01 as (
                        select l.name, o.location, d.year,
                        coalesce(avg(""";

                        query1 +="o." + metric;
                        
                       query1 += """
                        ),'0')  as """;

                        query1 += " " + convertMetric(metric);
                        
                       query1 += """
                        
                        
                        from observation as o
                        join location as l on  (o.location = l.site) and (l.site like '""";

                query1 += locationName;

		   query1 += """
		 ')
                            join datetime as d on o.dmy = d.date

                            where
                """;
                    
                
                
                query1 += " (d." + Interval + " between '" + time.get(2) + "' and '" +  time.get(3) + "')";
                      
                
                query1 +=  """
                  
                                
                            group by l.name
                            order by l.name
                                    ),

                                union1 as (

                                    SELECT 'Name' as metric, name as value1 FROM data
                                    UNION ALL SELECT 'Location', location FROM data
                                    UNION ALL SELECT 'Year', year FROM data
                                    UNION ALL SELECT '""";
                                    
                                    query1 += convertMetric(metric);
                                    
                                    query1 += """
                                    ', """;
                                    
                                    query1 += convertMetric(metric);
                                    
                                    query1 += """
                                     FROM data
                                    ),


                                union2 as (

                                    SELECT 'Name' as metric, name as value2 FROM data01
                                    UNION ALL SELECT 'Location', location FROM data01
                                    UNION ALL SELECT 'Year', year FROM data01
                                    UNION ALL SELECT '""";
                                    
                                    query1 += convertMetric(metric);
                                    
                                    query1 += """
                                    ', """;
                                    
                                    query1 += convertMetric(metric);
                                    
                                    query1 += """
                                     FROM data01
                                
                                    )
                            Select one.metric, one.value1, two.value2 from union1 as one
                                join union2 as two on one.metric = two.metric

                    ;
                    """;
        
    

            System.out.println(query1);
            ResultSet results = statement.executeQuery(query1);

            while (results.next()) {
                String column1 = results.getString("metric");
                String column2 = results.getString("value1");
                String column3 = results.getString("value2");
                String column4 = null;
                

                if ( (Character.isDigit(column2.charAt(0))) ){


                    double value1 = Double.parseDouble(column2);
                    double value2 = Double.parseDouble(column3);


                    double change = 0.0;

                    if (value1 == 0.0) {
                            if (value2 == 0.0) {
                                change = 0.0;  // No change
                            } else {
                                change = 100.0;  // Full change from 0 to something
                            }
                    } 
                    else {
                            change = ((value2 - value1) / value1) * 100.0;
                    }
                   

           

                    change = Math.round(change * 100.0) / 100.0;

                    column4 = Double.toString(change);


                    




                }
                else {
                    
                    column4 = "bingus";
                    
                }


                if ((column2.equals("0") ) || (column3.equals("0"))){
                    continue;


                }

                

                rowData obj = new rowData(column1, column2, column3, column4);
                data.add(obj);

            }
            if (data.size() >= 3){
                 data.remove(0);
                data.remove(0);
                data.remove(0);


               


            }
           
            
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).getColumn1() != null && data.get(i).getColumn1().equals(convertMetric(metric) )) {
                    Collections.swap(data, 0, i);
             
                    break; 
                }
            }

            statement.close();
        }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
           
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                System.err.println(e.getMessage());
            }
        }
        return data;
    }














    public String convertMetric(String metric){
        
        metric = metric.toLowerCase();

        if (metric.equals("precip")){return "precipitation";}
        if (metric.equals("raindaysnum")){return "NumberOfRainyDays";}
        if (metric.equals("evap")){return "Evaporation";}

        if (metric.equals("maxtemp")){return "MaximumTemperature";}
        if (metric.equals("mintemp")){return "MinimumTemperature";}

        if (metric.equals("humid00")){return "HumidityAt00";}
        if (metric.equals("humid03")){return "HumidityAt03";}
        if (metric.equals("humid06")){return "HumidityAt06";}   
        if (metric.equals("humid09")){return "HumidityAt09";}
        if (metric.equals("humid12")){return "HumidityAt12";}
        if (metric.equals("humid15")){return "HumidityAt15";}
        if (metric.equals("humid18")){return "HumidityAt18";}
        if (metric.equals("humid21")){return "HumidityAt21";}

        if (metric.equals("sunshine")){return "Sunshine";}

        if (metric.equals("okta00")){return "CloudCount00";}
        if (metric.equals("okta03")){return "CloudCount03";}
        if (metric.equals("okta06")){return "CloudCount06";}
        if (metric.equals("okta09")){return "CloudCount09";}
        if (metric.equals("okta12")){return "CloudCount12";}
        if (metric.equals("okta15")){return "CloudCount15";}
        if (metric.equals("okta18")){return "CloudCount18";}
        if (metric.equals("okta21")){return "CloudCount21";}




        return null;
    }



    public double AverageField(ArrayList<rowData> tableData){
        double average1 = 0.0;
        double average2 = 0.0;
        
        if (tableData.size() > 0){
           average1 =  Double.parseDouble(tableData.getFirst().getColumn2() );
           average2 =  Double.parseDouble(tableData.getFirst().getColumn3() );


        }
   
        

        double result = 0.0;
        
        if (average1 == 0.0 || average1 == 0){
            if (average2 == 0.0 || average2 == 0){
                return 0.0;
            }
            else {
                return 100.0;

            }
        }
        else{
            result = ( (average2 - average1) / average1 ) * 100;





        }


        return (Math.round(result * 100) / 100);
    }





    //
}