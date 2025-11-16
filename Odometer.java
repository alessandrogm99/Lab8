/**
 * Extra Credit - Odometer
 * Author: Alessandro Greco
 */
public class Odometer {

    private int mileage;
    private FuelGauge gauge;

    /**
     * Constructor with starting mileage and a FuelGauge
     */
    public Odometer(int startMileage, FuelGauge fg) {
        this.mileage = startMileage;
        this.gauge = new FuelGauge(fg); // safe copy
    }

    /**
     * Copy constructor
     */
    public Odometer(Odometer other) {
        this.mileage = other.mileage;
        this.gauge = new FuelGauge(other.gauge);
    }

    /**
     * Add one mile.
     * Rolls over at 999,999.
     * Every 24 miles burns 1 gallon.
     */
    public void incrementMileage() {
        mileage++;

        if(mileage > 999999)
            mileage = 0;

        // Burn fuel every 24 miles
        if(mileage % 24 == 0) {
            gauge.useFuel();
        }
    }

    public int getMileage() {
        return mileage;
    }

    public int getFuelLevel() {
        return gauge.getFuelLevel();
    }
}
