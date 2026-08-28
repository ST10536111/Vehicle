/**
 * IRoadAccidents.java
 *
 * Interface that defines the contract for any class that stores
 * and reports road accident information.
 */
public interface IRoadAccidents {

    // Returns the type of vehicle involved in the accident.
    String getAccidentVehicleType();

    // Returns the city where the accident occurred.
    String getCity();

    // Returns the total number of accidents recorded.
    int getAccidentTotal();
}
