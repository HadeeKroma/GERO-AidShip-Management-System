
package edu.utsa.cs3443.kis702_lab4;

import edu.utsa.cs3443.kis702_lab4.model.AidShip;
import edu.utsa.cs3443.kis702_lab4.model.AidShipManager;
import edu.utsa.cs3443.kis702_lab4.model.User;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.Optional;

/**
 * Controls the main AidShip management dashboard.
 */
public class MainScreenController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private TextField searchField;

    @FXML
    private ListView<AidShip> shipListView;

    @FXML
    private RadioButton sortNameRadio;

    @FXML
    private RadioButton sortRegistrationRadio;

    private AidShipManager manager;

    /**
     * Initializes the dashboard and loads the ship data.
     */
    @FXML
    public void initialize() {

        User user = AidShipApplication.getCurrentUser();

        if (user != null) {

            welcomeLabel.setText(
                    "Welcome, " + user.getFirstName()
                            + " " + user.getLastName());
        }

        manager = new AidShipManager();

        try {

            manager.loadAidShips();

            sortNameRadio.setSelected(true);
            manager.sortByName();

            refreshList();

            showStatus(
                    manager.getAidShips().size()
                            + " aid ships loaded successfully.",
                    false);

        } catch (IOException e) {

            manager = null;

            showStatus(
                    "Unable to load aid_ships.csv. "
                            + "Check the data file.",
                    true);
        }
    }

    /**
     * Refreshes the displayed ship list.
     */
    private void refreshList() {

        if (manager != null) {

            shipListView.getItems().setAll(
                    manager.getAidShips());
        }
    }

    /**
     * Checks whether ship data is available.
     *
     * @return true if data is available
     */
    private boolean dataAvailable() {

        if (manager == null) {

            showStatus("Ship data is unavailable.", true);

            return false;
        }

        return true;
    }

    /**
     * Displays a status or error message.
     *
     * @param message message to display
     * @param error whether the message is an error
     */
    private void showStatus(String message, boolean error) {

        statusLabel.setText(message);

        if (error) {

            statusLabel.setStyle(
                    "-fx-text-fill: #b91c1c;");

        } else {

            statusLabel.setStyle(
                    "-fx-text-fill: #15803d;");
        }
    }

    /**
     * Displays all available aid ships.
     */
    @FXML
    private void handleViewAll() {

        if (!dataAvailable()) {
            return;
        }

        searchField.clear();

        refreshList();

        showStatus(
                "Displaying all "
                        + manager.getAidShips().size()
                        + " aid ships.",
                false);
    }

    /**
     * Searches for an aid ship by registration number.
     */
    @FXML
    private void handleFind() {

        if (!dataAvailable()) {
            return;
        }

        String registration =
                searchField.getText().trim();

        if (registration.isEmpty()) {

            showStatus(
                    "Enter a registration number.", true);

            return;
        }

        AidShip ship = manager.findAidShip(registration);

        if (ship == null) {

            showStatus("No matching ship found.", true);

        } else {

            shipListView.getItems().setAll(ship);

            showStatus(
                    "Ship found: " + ship.getName(), false);
        }
    }

    /**
     * Deletes a ship after receiving confirmation.
     */
    @FXML
    private void handleDelete() {

        if (!dataAvailable()) {
            return;
        }

        String registration =
                searchField.getText().trim();

        if (registration.isEmpty()) {

            AidShip selectedShip =
                    shipListView.getSelectionModel()
                            .getSelectedItem();

            if (selectedShip != null) {

                registration =
                        selectedShip.getRegistrationNumber();
            }
        }

        if (registration.isEmpty()) {

            showStatus(
                    "Enter a registration number "
                            + "or select a ship.",
                    true);

            return;
        }

        AidShip ship = manager.findAidShip(registration);

        if (ship == null) {

            showStatus("No matching ship found.", true);

            return;
        }

        Alert confirmation =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmation.setTitle("Delete Aid Ship");

        confirmation.setHeaderText(
                "Delete " + ship.getName() + "?");

        confirmation.setContentText(
                "Are you sure you want to remove this ship?");

        Optional<ButtonType> result =
                confirmation.showAndWait();

        if (result.isEmpty()
                || result.get() != ButtonType.OK) {

            showStatus("Deletion canceled.", false);

            return;
        }

        try {

            boolean deleted =
                    manager.deleteAidShip(registration);

            if (deleted) {

                refreshList();

                searchField.clear();

                showStatus(
                        "Ship deleted successfully.", false);

            } else {

                showStatus(
                        "No matching ship found.", true);
            }

        } catch (IOException e) {

            showStatus(
                    "Unable to save changes to the data file.",
                    true);
        }
    }

    /**
     * Sorts ships alphabetically by name.
     */
    @FXML
    private void handleSortByName() {

        if (!dataAvailable()) {
            return;
        }

        manager.sortByName();

        searchField.clear();

        refreshList();

        showStatus("Ships sorted by name.", false);
    }

    /**
     * Sorts ships by registration number.
     */
    @FXML
    private void handleSortByRegistration() {

        if (!dataAvailable()) {
            return;
        }

        manager.sortByRegistrationNumber();

        searchField.clear();

        refreshList();

        showStatus(
                "Ships sorted by registration number.",
                false);
    }

    /**
     * Clears the session and returns to the login screen.
     */
    @FXML
    private void handleLogout() {

        try {

            AidShipApplication.logout();

            manager = null;

            shipListView.getItems().clear();

            searchField.clear();

            welcomeLabel.setText("");

        } catch (IOException | RuntimeException e) {

            manager = null;

            shipListView.getItems().clear();

            searchField.clear();

            welcomeLabel.setText("Session ended");

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Logout Error");

            alert.setHeaderText(
                    "Unable to load the login screen.");

            alert.setContentText(
                    "Your session has ended. "
                            + "Please restart the application.");

            alert.showAndWait();

            if (shipListView.getScene().getWindow() != null) {
                shipListView.getScene().getWindow().hide();
            }
        }
    }
}
