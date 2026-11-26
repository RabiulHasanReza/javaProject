package project;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class AddPlayerController {
    private MainMenu main;
    private PlayerDatabase playerDatabase;

    public void setMain(MainMenu main) {
        this.main = main;
    }
    public void setPlayerDatabase(PlayerDatabase playerDatabase) {
        this.playerDatabase = playerDatabase;
    }
    

    @FXML
    private TextField nameField;

    @FXML
    private TextField clubField;

    @FXML
    private TextField countryField;

    @FXML
    private TextField ageField;

    @FXML
    private TextField heightField;

    @FXML
    private TextField positionField;

    @FXML
    private TextField salaryField;

    @FXML
    private TextField jerseyNumberField; // New field for jersey number

    @FXML
    private void handleAddPlayer() {
        try {
            // Gather input data
            String name = nameField.getText().trim();
            String club = clubField.getText().trim();
            String country = countryField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            double height = Double.parseDouble(heightField.getText().trim());
            String position = positionField.getText().trim();
            long weeklySalary = Long.parseLong(salaryField.getText().trim());

            // Check for optional jersey number
            Integer jerseyNumber = null; // Default value for optional field
            if (!jerseyNumberField.getText().trim().isEmpty()) {
                jerseyNumber = Integer.parseInt(jerseyNumberField.getText().trim());
            }

            // Validate input
            if (name.isEmpty() || club.isEmpty() || country.isEmpty() || position.isEmpty()) {
                showAlert("Error", "All fields except Jersey Number must be filled!");
                return;
            }

            if (age <= 0 || height <= 0 || weeklySalary <= 0) {
                showAlert("Error", "Age, height, and salary must be positive!");
                return;
            }

            // Create and add new player
            Player newPlayer = new Player(name, country, age, height, club, position, jerseyNumber, weeklySalary);
             
            if(!playerDatabase.addPlayer(newPlayer)){
                showAlert("Error", "Player with same name already in the list!");
            }
            else// Confirm success
            showAlert("Success", "Player added successfully!");

            // Clear fields
            nameField.clear();
            clubField.clear();
            countryField.clear();
            ageField.clear();
            heightField.clear();
            positionField.clear();
            salaryField.clear();
            jerseyNumberField.clear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid number format for age, height, salary, or jersey number!");
        }
    }

    @FXML
    private void handleBack() throws Exception {
        main.showMainMenu();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
