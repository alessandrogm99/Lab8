/**
 * Name: Alessandro Greco
 * Course: CISC 190
 * Lab: 8 - Empire Today
 * Professor: Rico Cassoni
 *
 * Represents the size of a rectangular room.
 *
 * @author Alessandro Greco
 * @version 11/16/2025
 */
public class RoomSize {

    // Instance variables
    private String name;
    private double length;
    private double width;

    /**
     * Constructs a RoomSize with the given name and dimensions.
     *
     * @param inName the name of the room
     * @param inLen  the length of the room in feet
     * @param inWidth the width of the room in feet
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor. Creates a new RoomSize that is a copy of
     * the given RoomSize object.
     *
     * @param object2 the RoomSize object to copy
     */
    public RoomSize(RoomSize object2) {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /**
     * Gets the area of the room in square feet.
     *
     * @return the area (length * width)
     */
    public double getArea() {
        return length * width;
    }

    // Optional getters (non richiesti ma utili/innocui)
    /**
     * Gets the name of the room.
     *
     * @return room name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the length of the room.
     *
     * @return room length in feet
     */
    public double getLength() {
        return length;
    }

    /**
     * Gets the width of the room.
     *
     * @return room width in feet
     */
    public double getWidth() {
        return width;
    }

    /**
     * Returns a String with the room's name, length, width and area.
     *
     * @return formatted room information
     */
    public String toString() {
        String areaStr = String.format("%.2f", getArea());

        return "Room Name: " + name + "\n"
             + "Length: " + length + "\n"
             + "Width: " + width + "\n"
             + "Area: " + areaStr + "\n";
    }
}
