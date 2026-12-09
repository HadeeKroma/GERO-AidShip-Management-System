
package edu.utsa.cs3443.kis702_lab4.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Represents an authorized user of the AidShip system.
 */
public class User extends Person {

    private String username;
    private String password;

    private static final String FILE_PATH =
            "data/users.csv";

    /**
     * Constructs an authorized user.
     */
    public User(String firstName, String lastName,
                String email, String phoneNumber,
                String username, String password) {

        super(firstName, lastName, email, phoneNumber);

        this.username = username;
        this.password = password;
    }

    /** @return username */
    public String getUsername() {
        return username;
    }

    /** @param username new username */
    public void setUsername(String username) {
        this.username = username;
    }

    /** @return password */
    public String getPassword() {
        return password;
    }

    /** @param password new password */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Loads all authorized users from users.csv.
     *
     * @return list of authorized users
     * @throws IOException if reading fails
     */
    public static ArrayList<User> loadUsers()
            throws IOException {

        ArrayList<User> users = new ArrayList<>();

        try (BufferedReader reader =
                     Files.newBufferedReader(Path.of(FILE_PATH))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 6) {

                    throw new IOException(
                            "Invalid user data on line "
                                    + lineNumber);
                }

                for (String value : data) {

                    if (value.isBlank()) {

                        throw new IOException(
                                "Missing user information on line "
                                        + lineNumber);
                    }
                }

                String firstName = data[0].trim();
                String lastName = data[1].trim();
                String email = data[2].trim();
                String phoneNumber = data[3].trim();
                String username = data[4].trim();
                String password = data[5];

                User user = new User(
                        firstName,
                        lastName,
                        email,
                        phoneNumber,
                        username,
                        password
                );

                users.add(user);
            }
        }

        return users;
    }

    /**
     * Authenticates a user by username and password.
     *
     * @param username entered username
     * @param password entered password
     * @return matching user or null if credentials are invalid
     * @throws IOException if reading fails
     */
    public static User authenticate(String username,
                                    String password)
            throws IOException {

        ArrayList<User> users = loadUsers();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                return user;
            }
        }

        return null;
    }

    /** @return formatted user information */
    @Override
    public String toString() {

        return super.toString() + " | User: " + username;
    }
}
