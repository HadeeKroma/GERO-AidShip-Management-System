
package edu.utsa.cs3443.kis702_lab4.model;

/**
 * Represents a general ship in the fleet.
 */
public abstract class Ship implements Navigable {

    private String name;
    private String registrationNumber;
    private double tonnage;
    private int crewSize;
    private String port;

    /**
     * Constructs a ship with its identifying information.
     */
    public Ship(String name, String registrationNumber,
                double tonnage, int crewSize, String port) {

        this.name = name;
        this.registrationNumber = registrationNumber;
        setTonnage(tonnage);
        setCrewSize(crewSize);
        this.port = port;
    }

    /** @return ship name */
    public String getName() {
        return name;
    }

    /** @param name new ship name */
    public void setName(String name) {
        this.name = name;
    }

    /** @return registration number */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /** @param registrationNumber new registration number */
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    /** @return ship tonnage */
    public double getTonnage() {
        return tonnage;
    }

    /** @param tonnage new ship tonnage */
    public void setTonnage(double tonnage) {

        if (!Double.isFinite(tonnage) || tonnage < 0) {
            throw new IllegalArgumentException("Invalid tonnage.");
        }

        this.tonnage = tonnage;
    }

    /** @return crew size */
    public int getCrewSize() {
        return crewSize;
    }

    /** @param crewSize new crew size */
    public void setCrewSize(int crewSize) {

        if (crewSize < 0) {
            throw new IllegalArgumentException("Invalid crew size.");
        }

        this.crewSize = crewSize;
    }

    /** @return current port */
    public String getPort() {
        return port;
    }

    /** @param port new port */
    public void setPort(String port) {
        this.port = port;
    }

    /** @return current location */
    @Override
    public String getCurrentLocation() {
        return port;
    }

    /**
     * Updates the current location.
     *
     * @param destination destination port
     */
    @Override
    public void navigateTo(String destination) {
        this.port = destination;
    }

    /** @return formatted ship information */
    @Override
    public String toString() {

        return name
                + " | Reg: " + registrationNumber
                + " | Tonnage: " + tonnage
                + " | Crew: " + crewSize
                + " | Port: " + port;
    }
}
