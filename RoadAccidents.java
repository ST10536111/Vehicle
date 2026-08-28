/**
 * RoadAccidents.java
 *
 * Abstract class that implements IRoadAccidents.
 * Holds the core accident data and provides getters for it.
 * Being abstract, it cannot be instantiated directly — it is meant
 * to be extended by a more specific class (e.g. RoadAccidentReport).
 */
public abstract class RoadAccidents implements IRoadAccidents {

    // Encapsulated fields - private so they can only be accessed
    // through the getter methods below.
    private String vehicleType;
    private String city;
    private int accidentTotal;

    // Constructor - assigns the incoming values to the fields.
    public RoadAccidents(String vehicleType, String city, int accidentTotal) {
        this.vehicleType = vehicleType;
        this.city = city;
        this.accidentTotal = accidentTotal;
    }

    // Getter methods - these satisfy the methods declared in IRoadAccidents.
    @Override
    public String getAccidentVehicleType() {
        return vehicleType;
    }

    @Override
    public String getCity() {
        return city;
    }

    @Override
    public int getAccidentTotal() {
        return accidentTotal;
    }
}
