/**
 * Name: Alessandro Greco
 * Course: CISC 190
 * Lab: 8 - Empire Today
 * Professor: Rico Cassoni
 *
 * Uses aggregation with a RoomSize object to calculate
 * the carpet cost for a room.
 *
 * This class makes a safe copy of the RoomSize object
 * passed into the constructor (copy constructor) so that
 * the internal state cannot be changed from outside.
 *
 * @author Alessandro Greco
 * @version 11/16/2025
 */
public class CarpetCost {

    // Instance variables (aggregation)
    private RoomSize size;      // RoomSize of the room
    private double costPerSqFt; // cost of carpet per square foot

    /**
     * Constructs a CarpetCost object for the given room and cost per square foot.
     * A safe copy of the RoomSize object is made using the RoomSize copy constructor.
     *
     * @param area the RoomSize of the room
     * @param cost the cost of carpet per square foot
     */
    public CarpetCost(RoomSize area, double cost) {
        // SAFE COPY per l'aggregazione
        size = new RoomSize(area);
        costPerSqFt = cost;
    }

    /**
     * Gets the total cost of the carpet for this room.
     * The total cost is the room area (length * width) times
     * the cost per square foot.
     *
     * @return the total carpet cost for this room
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Gets a copy of the RoomSize associated with this CarpetCost.
     *
     * @return a new RoomSize object copied from the internal one
     */
    public RoomSize getSize() {
        return new RoomSize(size); // ancora safe copy
    }

    /**
     * Gets the cost per square foot for the carpet.
     *
     * @return cost per square foot
     */
    public double getCostPerSqFt() {
        return costPerSqFt;
    }

    /**
     * Returns formatted information about the room and the carpet cost.
     * Uses RoomSize.toString() to display name, length, width, and area,
     * then displays the cost per square foot and the total carpet cost.
     * Both monetary values are formatted with 2 decimal places.
     *
     * @return formatted String describing the room and carpet cost
     */
    public String toString() {
        String costPerSqFtStr = String.format("$%.2f", costPerSqFt);
        String totalCostStr = String.format("$%,.2f", getCost());

        // Usa toString() di RoomSize e poi aggiungi i costi
        return size.toString()
             + "The cost per sq ft is: " + costPerSqFtStr + "\n"
             + "The total cost is: " + totalCostStr + "\n";
    }
}
