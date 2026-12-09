
package edu.utsa.cs3443.kis702_lab4.model;

/**
 * Represents a person in the management system.
 */
public class Person {

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    /**
     * Constructs a person with personal information.
     */
    public Person(String firstName, String lastName,
                  String email, String phoneNumber) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    /** @return first name */
    public String getFirstName() {
        return firstName;
    }

    /** @param firstName new first name */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /** @return last name */
    public String getLastName() {
        return lastName;
    }

    /** @param lastName new last name */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /** @return email address */
    public String getEmail() {
        return email;
    }

    /** @param email new email address */
    public void setEmail(String email) {
        this.email = email;
    }

    /** @return phone number */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /** @param phoneNumber new phone number */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /** @return formatted personal information */
    @Override
    public String toString() {

        return firstName + " " + lastName
                + " | Email: " + email
                + " | Phone: " + phoneNumber;
    }
}
