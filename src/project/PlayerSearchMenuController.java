package project;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import java.util.List;
import java.util.Map;

public class PlayerSearchMenuController {
    private MainMenu main;

    @FXML
    private TextField nameInputField;
    @FXML
    private TextField clubInputField;
    @FXML
    private TextField CountryInputField;
    @FXML
    private TextField positionInputField;
    @FXML
    private TextField salaryRangeInputField;
    @FXML
    private ListView<String> resultsListView;

    public void setMain(MainMenu main) {
        this.main = main;
    }

    @FXML
    private void handleSearchByName() {

        String playerName = nameInputField.getText().trim();
        if (!playerName.isEmpty()) {
            List<Player> foundPlayers = main.getPlayerDatabase().searchByName(playerName);
            displayResults(foundPlayers);
            nameInputField.clear();
        } else {
            System.out.println("Please enter a player name.");
            showAlert("Blank", "Input a player name");
        }

    }

    @FXML
    private void handleSearchByClubAndCountry() {
        String input1 = clubInputField.getText().trim();
        String input2 = CountryInputField.getText().trim();

        if (!input1.isEmpty() && !input2.isEmpty() ) {
            List<Player> foundPlayers = main.getPlayerDatabase().searchByClubAndCountry(input1,input2);
            displayResults(foundPlayers);
            clubInputField.clear();
            CountryInputField.clear();
        } else {
            System.out.println("Please enter a club and country.");
            showAlert("Blank", "Input both the club and country");
        }
    }

    @FXML
    private void handleSearchByPosition() {
        String position = positionInputField.getText().trim();
        if (!position.isEmpty()) {
            List<Player> foundPlayers = main.getPlayerDatabase().searchByPosition(position);
            displayResults(foundPlayers);
            positionInputField.clear();
        } else {
            System.out.println("Please enter a position.");
            showAlert("Blank", "Please enter a position.");
        }
    }

    @FXML
    private void handleSearchBySalaryRange() {
        String range = salaryRangeInputField.getText().trim();
        String[] parts = range.split("-");
       long minSalary = Long.parseLong(parts[0].trim());
       long maxSalary = Long.parseLong(parts[1].trim());
        if (!range.isEmpty()) {
            List<Player> foundPlayers = main.getPlayerDatabase().searchBySalaryRange(minSalary,maxSalary);
            displayResults(foundPlayers);
            salaryRangeInputField.clear();
        } else {
            System.out.println("Please enter a salary range.");
            showAlert("Blank", "lease enter a salary range");
        }
    }

    @FXML
    private void handleCountryWisePlayerCount() {
        // Get the country-wise player count
        Map<String, Integer> countryCounts = main.getPlayerDatabase().countryWisePlayerCount();

        // Clear any previous results in the ListView
        resultsListView.getItems().clear();

        // Format and add each entry to the ListView
        for (Map.Entry<String, Integer> entry : countryCounts.entrySet()) {
            String result = entry.getKey() + ": " + entry.getValue();
            resultsListView.getItems().add(result);
        }
        
    }

    @FXML
    private void handleBack() throws Exception {
        System.out.println("Back to Main Menu clicked.");
        if (main != null) {
            main.showMainMenu();
        } else {
            System.out.println("Main reference is null!");
        }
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
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
