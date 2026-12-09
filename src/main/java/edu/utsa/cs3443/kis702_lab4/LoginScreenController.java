
package edu.utsa.cs3443.kis702_lab4;

import edu.utsa.cs3443.kis702_lab4.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

/**
 * Handles login screen events and authentication.
 */
public class LoginScreenController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    /**
     * Initializes the login screen.
     */
    @FXML
    public void initialize() {

        errorLabel.setText("");
    }

    /**
     * Validates login credentials and opens the dashboard.
     */
    @FXML
    private void handleLogin() {

        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        errorLabel.setText("");

        if (username.isEmpty() || password.isBlank()) {

            errorLabel.setText(
                    "Please enter your username and password.");

            return;
        }

        User user;

        try {

            user = User.authenticate(username, password);

        } catch (IOException e) {

            errorLabel.setText(
                    "Unable to read user data. Check users.csv.");

            return;
        }

        if (user == null) {

            errorLabel.setText(
                    "Incorrect username or password.");

            passwordField.clear();

            return;
        }

        try {

            AidShipApplication.setCurrentUser(user);
            AidShipApplication.showMainScreen();

            passwordField.clear();

        } catch (IOException | RuntimeException e) {

            AidShipApplication.setCurrentUser(null);

            errorLabel.setText(
                    "Unable to open the dashboard.");

            e.printStackTrace();
        }
    }
}
