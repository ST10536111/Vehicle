/**
 * RunApplication.java
 *
 * Contains the main method. Creates a RoadAccidentReport object
 * and calls printAccidentReport() to test the application.
 */
public class RunApplication {

    public static void main(String[] args) {

        // Create a RoadAccidentReport object using the sample
        // values provided in the assignment.
        RoadAccidentReport report = new RoadAccidentReport("Car", "Johannesburg", 50);

        // Call the report method to display the accident information.
        report.printAccidentReport();
    }
}
