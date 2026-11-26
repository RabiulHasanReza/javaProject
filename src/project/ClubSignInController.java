package project;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ClubSignInController {
    private MainMenu main;

    @FXML
    private TextField clubNameField;

    @FXML
    private TextField clubPasswordField;

    public void setMain(MainMenu main) {
        this.main = main;
    }

    @FXML
private void handleSignIn() {
    String clubName = clubNameField.getText().trim();
    String clubPassword = clubPasswordField.getText().trim();

    if (clubName.isEmpty() || clubPassword.isEmpty()) {
        System.out.println("Please enter both Club Name and Password.");
        return;
    }

    boolean isSaved = CredentialManager.saveCredential(clubName, clubPassword);
    if (isSaved) {
        System.out.println("Club " + clubName + " signed in successfully!");
        CredentialManager.saveCredential(clubName,clubPassword);
        // Return to the main menu after signing in
        try {
            main.showMainMenu();
        } catch (Exception e) {
            e.printStackTrace();
        }
    } else {
        System.out.println("Error: Club name already exists. Please choose a different name.");
    }
}


    @FXML
    private void handleBack() {
        // Navigate back to the main menu
        try {
            main.showMainMenu();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
