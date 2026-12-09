
package edu.utsa.cs3443.kis702_lab4.model;

/**
 * Represents a ship that provides humanitarian aid.
 */
public class AidShip extends Ship implements EmergencySupport {

    private String aidType;
    private int aidCapacity;
    private boolean hasHelipad;

    /**
     * Constructs an aid ship with all its information.
     */
    public AidShip(String name, String registrationNumber,
                   double tonnage, int crewSize, String port,
                   String aidType, int aidCapacity,
                   boolean hasHelipad) {

        super(name, registrationNumber, tonnage,
                crewSize, port);

        this.aidType = aidType;
        setAidCapacity(aidCapacity);
        this.hasHelipad = hasHelipad;
    }

    /** @return type of aid provided */
    @Override
    public String getAidType() {
        return aidType;
    }

    /** @param aidType new aid type */
    public void setAidType(String aidType) {
        this.aidType = aidType;
    }

    /** @return aid capacity */
    public int getAidCapacity() {
        return aidCapacity;
    }

    /** @param aidCapacity new aid capacity */
    public void setAidCapacity(int aidCapacity) {

        if (aidCapacity < 0) {
            throw new IllegalArgumentException(
                    "Aid capacity cannot be negative.");
        }

        this.aidCapacity = aidCapacity;
    }

    /** @return whether the ship has a helipad */
    public boolean getHasHelipad() {
        return hasHelipad;
    }

    /** @param hasHelipad helipad availability */
    public void setHasHelipad(boolean hasHelipad) {
        this.hasHelipad = hasHelipad;
    }

    /** @return emergency support description */
    @Override
    public String provideEmergencySupport() {
        return getName() + " provides " + aidType + " aid.";
    }

    /**
     * Converts the ship's information into CSV format.
     *
     * @return CSV representation of the ship
     */
    public String toCSV() {

        return getName() + ","
                + getRegistrationNumber() + ","
                + getTonnage() + ","
                + getCrewSize() + ","
                + getPort() + ","
                + aidType + ","
                + aidCapacity + ","
                + hasHelipad;
    }

    /** @return formatted aid ship information */
    @Override
    public String toString() {

        return super.toString()
                + " | Aid: " + aidType
                + " | Capacity: " + aidCapacity
                + " | Helipad: "
                + (hasHelipad ? "Yes" : "No");
    }
}
