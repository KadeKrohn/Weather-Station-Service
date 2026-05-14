package app;

/**
 * Class representing an object for each row of an sql query. This class is based off FLAG.java.
 * Could be used for other pages as well - just pick the right constructor.
 * 
 * NOTE: THERES A BETTER METHOD TO OUTPUT DATA WITHOUT NEEDING THIS
 * in jdbc connection (ur specific method), create a html variable. this is the return value.
 * during the while loop that gets the result, add to table output + data to the html variable.
 * instead of returning an arraylist of rowData objects, return the html.
 * 
 * im ngl i cbf changing my past work so im still gonna use this tho lol
 *  
 * 
 * 
 *
 * @author Hannah Pham 11/06/2025
 * @editor
 * @editor
 */

public class rowData {
   // add more strings if there are more columns
   private String column1;
   private String column2;
   private String column3;
   private String column4;
   private String column5;
   private String column6;
   private String column7;

   public rowData() {

   }
      
   //this constructor is designed for a table with 3 columns. create another one if more/less
   public rowData(String column1) {
       this.column1 = column1;
   }

   public rowData(String column1, String column2) {
       this.column1 = column1;
       this.column2 = column2;
   }

   public rowData(String column1, String column2, String column3 ) {
       this.column1 = column1;
       this.column2 = column2;
       this.column3 = column3;
   }

   public rowData(String column1, String column2, String column3, String column4) {
       this.column1 = column1;
       this.column2 = column2;
       this.column3 = column3;
       this.column4 = column4;
   }

   public rowData(String column1, String column2, String column3, String column4, String column5) {
       this.column1 = column1;
       this.column2 = column2;
       this.column3 = column3;
       this.column4 = column4;
       this.column5 = column5;
   }

    public rowData(String column1, String column2, String column3, String column4, String column5, String column6) {
    this.column1 = column1;
    this.column2 = column2;
    this.column3 = column3;
    this.column4 = column4;
    this.column5 = column5;
    this.column6 = column6;
}

   public rowData(String column1, String column2, String column3, String column4, String column5, String column6, String column7) {
    this.column1 = column1;
    this.column2 = column2;
    this.column3 = column3;
    this.column4 = column4;
    this.column5 = column5;
    this.column6 = column6;
    this.column7 = column7;
}

//   getter methods
   public String getColumn1() {
      return column1;
   }

  public String getColumn2() {
      return column2;
   }

   public String getColumn3() {
      return column3;
   }

   public String getColumn4() {
      return column4;
   }

   public String getColumn5() {
      return column5;
   }

   public String getColumn6() {
    return column6;
}

public String getColumn7() {
    return column7;
}

   // add more getter methods for more columns

   //setter methods - not really needed cuz we set them in constructor mostly

   public void setColumn1(String column1) {
        this.column1 = column1;
   }

   public void setColumn2(String column2) {
        this.column2 = column2;
   }

   public void setColumn3(String column3) {
        this.column3 = column3;
   }
}
