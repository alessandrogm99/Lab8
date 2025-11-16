/**
 * Extra Credit - FuelGauge
 * Author: Alessandro Greco
 */
public class FuelGauge {

    private final int MAX_FUEL = 15;
    private int fuelLevel;

    /**
     * Construct FuelGauge with starting fuel.
     */
    public FuelGauge(int startFuel) {
        if(startFuel < 0)
            fuelLevel = 0;
        else if(startFuel > MAX_FUEL)
            fuelLevel = MAX_FUEL;
        else
            fuelLevel = startFuel;
    }

    /**
     * Copy constructor
     */
    public FuelGauge(FuelGauge other) {
        this.fuelLevel = other.fuelLevel;
    }

    /**
     * Add one gallon of fuel (up to MAX_FUEL)
     */
    public void addFuel() {
        if(fuelLevel < MAX_FUEL)
            fuelLevel++;
    }

    /**
     * Burn one gallon of fuel (down to 0)
     */
    public void useFuel() {
        if(fuelLevel > 0)
            fuelLevel--;
    }

    /**
     * Get current fuel level.
     */
    public int getFuelLevel() {
        return fuelLevel;
    }
}
