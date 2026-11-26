package project;

import java.util.Map;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import project.networking.Client;

public class ClubLoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    private MainMenu main;
    private Client client;

    public void setMain(MainMenu main) {
        this.main = main;
    }

    @FXML
    private void handleLogin() {
        String clubName = usernameField.getText().trim();
        String clubPassword = passwordField.getText().trim();

        if (clubName.isEmpty() || clubPassword.isEmpty()) {
            System.out.println("Please enter both Club Name and Password.");
            return;
        }

        Map<String, String> credentials = CredentialManager.loadCredentials();
        if (credentials.containsKey(clubName) && credentials.get(clubName).equals(clubPassword)) {
            System.out.println("Login successful for club: " + clubName);
            try {
                client = new Client("localhost", 44444, clubName, main);
                main.showClubDashboard(clubName, client); // Pass client to the next screen
            } catch (Exception e) {
                errorLabel.setText("Error connecting to server.");
                e.printStackTrace();
            }
        } else {
            showAlert("Password", "Wrong password or user name");
        }
    }

    @FXML
    private void handleBack() throws Exception {
        main.showMainMenu();
    }

    private void showAlert(String title, String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }

}
