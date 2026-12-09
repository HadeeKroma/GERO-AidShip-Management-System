
package edu.utsa.cs3443.kis702_lab4.model;

/**
 * Defines navigation functionality for ships.
 */
public interface Navigable {

    /**
     * Returns the current location of the ship.
     *
     * @return current location
     */
    String getCurrentLocation();

    /**
     * Updates the ship's destination.
     *
     * @param destination the new destination
     */
    void navigateTo(String destination);
}
