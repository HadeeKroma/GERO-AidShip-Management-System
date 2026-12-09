
package edu.utsa.cs3443.kis702_lab4.model;

/**
 * Defines emergency support functionality for aid ships.
 */
public interface EmergencySupport {

    /**
     * Returns the type of emergency aid provided.
     *
     * @return the aid type
     */
    String getAidType();

    /**
     * Describes the emergency support provided.
     *
     * @return emergency support information
     */
    String provideEmergencySupport();
}
