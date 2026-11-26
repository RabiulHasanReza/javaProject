package project;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class ClubSearchMenuController {
    private MainMenu main;
    public void setMain(MainMenu main) {
        this.main = main;
    }
    @FXML
private TextField clubInputField;
   @FXML
    private ListView<String> resultsListView;

@FXML
private void handleMaxSalary() {
    try {
        String clubName = clubInputField.getText().trim();
        List<Player> players = main.getPlayerDatabase().maximumSalary(clubName);

        displayResults(players); 
  
    } catch (IllegalArgumentException e) {
        showAlert("Error", e.getMessage());
        clubInputField.clear();
    }
}

@FXML
private void handleMaxAge() {
    try {
        String clubName = clubInputField.getText().trim();
        List<Player> players = main.getPlayerDatabase().maximumAge(clubName);

        displayResults(players); 
    
    } catch (IllegalArgumentException e) {
        showAlert("Error", e.getMessage());
        clubInputField.clear();
    }
}

@FXML
private void handleMaxHeight() {
    try {
        String clubName = clubInputField.getText().trim();
        List<Player> players = main.getPlayerDatabase().maximumHeight(clubName);

        displayResults(players); 
    } catch (IllegalArgumentException e) {
        showAlert("Error", e.getMessage());
        clubInputField.clear();
    }
}

@FXML
private void handleTotalSalary() {
    try {
        String clubName = clubInputField.getText().trim();
        long totalSalary = main.getPlayerDatabase().totalYearlySalary(clubName);
        resultsListView.getItems().clear();
        resultsListView.getItems().add("Total Yearly Salary for " + clubName + ": " + totalSalary);
        
    }  catch (IllegalArgumentException e) {
        showAlert("Error", e.getMessage());
        clubInputField.clear();
    }
   
}

@FXML
private void handleBack() throws Exception {
    main.showMainMenu();
}

private void displayResults(List<Player> players) {
    resultsListView.getItems().clear(); // Clear previous results
    if (players.isEmpty()) {
        resultsListView.getItems().add("No players found.");
    } else {
        for (Player player : players) {
            resultsListView.getItems().add(player.toString());
        }
    }
}
private void showAlert(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}

}
