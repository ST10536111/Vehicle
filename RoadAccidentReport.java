/**
 * RoadAccidentReport.java
 *
 * Subclass of RoadAccidents. Demonstrates inheritance by extending
 * the abstract parent class, and adds the ability to print a
 * formatted accident report to the console.
 *
 * Class hierarchy:
 *   IRoadAccidents
 *         ^
 *         |
 *   RoadAccidents
 *         ^
 *         |
 *   RoadAccidentReport
 */
public class RoadAccidentReport extends RoadAccidents {

    // Constructor - passes the values straight up to the parent
    // class (RoadAccidents) constructor.
    public RoadAccidentReport(String vehicleType, String city, int accidentTotal) {
        super(vehicleType, city, accidentTotal);
    }

    // Prints the accident information to the console, using the
    // inherited getter methods from RoadAccidents.
    public void printAccidentReport() {
        System.out.println("VEHICLE ACCIDENT REPORT");
        System.out.println("------------------------");
        System.out.println("Vehicle Type: " + getAccidentVehicleType());
        System.out.println("City: " + getCity());
        System.out.println("Total Accidents: " + getAccidentTotal());
    }
}
