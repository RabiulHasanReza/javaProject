package project;

import java.util.Optional;

import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

public class MainMenuController {

    @FXML
    private Button searchPlayersButton;
    private MainMenu main;

    public void setMain(MainMenu main) {
        this.main = main;
    }

    @FXML
    private Button clubSearchButton;

    @FXML
    private Button addPlayerButton;
    @FXML
    private Button LoginAsClub;

    @FXML
    private Button exitButton;

    @FXML
    private void handleSearchPlayers() throws Exception {
   
       main.showPlayerSearchMenu();
   
    }
    

    @FXML
    private void handleClubSearch() throws Exception{
        main.clubRelatedSearchMenu();
    }

    @FXML
    private void handleAddPlayer() throws Exception {
       main.showAddPlayer();
    }

    @FXML
    private void handleLoginAsClub() {
    try {
        // Create a choice dialog for "Log in" or "Sign in"
        Alert choiceAlert = new Alert(Alert.AlertType.CONFIRMATION);
        choiceAlert.setTitle("Log in or Sign in");
        choiceAlert.setHeaderText("Choose an option");
        choiceAlert.setContentText("Do you want to Log in or Sign in?");

        ButtonType loginButton = new ButtonType("Log in");
        ButtonType signInButton = new ButtonType("Sign in");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

        choiceAlert.getButtonTypes().setAll(loginButton, signInButton, cancelButton);

        
        Optional<ButtonType> result = choiceAlert.showAndWait();

        if (result.isPresent() && result.get() == loginButton) {
            main.showClubLogin(); // Load the Log in scene
        } else if (result.isPresent() && result.get() == signInButton) {
            main.showClubSignIn(); // Load the Sign in scene
        } else {
            System.out.println("User cancelled the operation.");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    @FXML
    private void handleExit() {
        System.out.println("Exiting the program.");
        main.getPlayerDatabase().writeToFile("C:\\Users\\Rabiul Hasan Reza\\OneDrive\\Desktop\\javaTermProject\\src\\project\\cricketers.txt");
        System.exit(0);
    }
}
