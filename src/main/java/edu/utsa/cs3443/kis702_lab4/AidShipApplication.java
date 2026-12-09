
package edu.utsa.cs3443.kis702_lab4;

import edu.utsa.cs3443.kis702_lab4.model.User;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * Launches the AidShip application and manages
 * navigation between the login and main screens.
 */
public class AidShipApplication extends Application {

    private static Stage stage;
    private static User currentUser;

    /**
     * Starts the JavaFX application.
     *
     * @param primaryStage the primary application stage
     */
    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;
        stage.setTitle("GERO AidShip Management System");

        try {

            showLoginScreen();
            stage.show();

        } catch (IOException | RuntimeException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Application Error");
            alert.setHeaderText("Unable to launch application");
            alert.setContentText(
                    "Check the login screen and resource files.");
            alert.showAndWait();

            e.printStackTrace();
        }
    }

    /**
     * Displays the login screen.
     *
     * @throws IOException if loading fails
     */
    public static void showLoginScreen() throws IOException {

        switchScreen("login-screen.fxml");
    }

    /**
     * Displays the dashboard for authenticated users.
     *
     * @throws IOException if loading fails
     */
    public static void showMainScreen() throws IOException {

        if (currentUser == null) {
            showLoginScreen();
            return;
        }

        switchScreen("main-screen.fxml");
    }

    /**
     * Loads and displays an FXML screen.
     *
     * @param fileName the FXML filename
     * @throws IOException if loading fails
     */
    private static void switchScreen(String fileName)
            throws IOException {

        URL resource = AidShipApplication.class.getResource(
                "layouts/" + fileName);

        if (resource == null) {
            throw new IOException(
                    "Missing resource: " + fileName);
        }

        FXMLLoader loader = new FXMLLoader(resource);
        Scene scene = new Scene(loader.load());

        stage.setScene(scene);
        stage.sizeToScene();
        stage.centerOnScreen();
    }

    /** @return currently logged-in user */
    public static User getCurrentUser() {
        return currentUser;
    }

    /** @param user the currently logged-in user */
    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    /**
     * Clears the session and returns to the login screen.
     *
     * @throws IOException if loading fails
     */
    public static void logout() throws IOException {

        currentUser = null;
        showLoginScreen();
    }

    /**
     * Launches the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        launch(args);
    }
}
