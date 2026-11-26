package project;
import java.io.File;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import project.networking.Client;

public class MainMenu extends Application {

    private Stage stage;
    private PlayerDatabase playerDatabase; // PlayerDatabase is added

    public MainMenu() {
        // load database form file
        playerDatabase = new PlayerDatabase();
        playerDatabase.loadPlayersFromFile(
                "C:\\Users\\Rabiul Hasan Reza\\OneDrive\\Desktop\\javaTermProject\\src\\project\\cricketers.txt");
    }

    public Stage getStage() {
        return stage;
    }

    public PlayerDatabase getPlayerDatabase() { // pass the same database to all other classes using this
        return this.playerDatabase;
    }

    @Override // because I extended Application so I need a start
    public void start(Stage primaryStage) throws Exception {
        stage = primaryStage;
        playAudio();
        showMainMenu();
    }

    // Method to display the main menu
    public void showMainMenu() throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("MainMenu.fxml"));
        Parent root = loader.load();

        // Load the controller and pass the main reference
        MainMenuController controller = loader.getController();
        controller.setMain(this);

        // Set the primary stage
        stage.setTitle("Player Database - Main Menu");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }

    // Method to display the add player scene
    public void showAddPlayer() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AddPlayer.fxml"));
            Parent root = loader.load();

            AddPlayerController controller = loader.getController();
            controller.setMain(this);
            controller.setPlayerDatabase(playerDatabase); // Pass the same PlayerDatabase for every class to use

            stage.setScene(new Scene(root, 800, 600));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to display the player search menu
    public void showPlayerSearchMenu() throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("PlayerSearchMenu.fxml"));
        Parent root = loader.load();
        PlayerSearchMenuController controller = loader.getController();
        controller.setMain(this);
        stage.setTitle("Player Search Menu");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
     // Method to display the player search by club
    public void clubRelatedSearchMenu() throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("ClubRelatedSearch.fxml"));
        Parent root = loader.load();
        ClubSearchMenuController controller = loader.getController();
        controller.setMain(this); // pass the main class for use same data
        stage.setTitle("Club related Search Menu");
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
   //login menu
    public void showClubLogin() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ClubLogin.fxml"));
        Parent root = loader.load();

        ClubLoginController controller = loader.getController();
        controller.setMain(this);

        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
   //sing in menu
    public void showClubSignIn() throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ClubSignIn.fxml"));
        Parent root = loader.load();

        ClubSignInController controller = loader.getController();
        controller.setMain(this);

        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
   // club dashboard
    public void showClubDashboard(String clubName, Client client) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ClubDashboard.fxml"));
        Parent root = loader.load();

        ClubDashboardController controller = loader.getController();
        controller.setMain(this);
        controller.initialize(clubName, client);

        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
   //for buying player
    public void showBuyPlayersMenu(String clubName, Client client) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("BuyPlayer.fxml"));
        Parent root = loader.load();
        BuyPlayersController controller = loader.getController();
        controller.initialize(clubName, client, this);

        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
   // for selling player
    public void showSellPlayersMenu(String clubName, Client client) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SellPlayer.fxml"));
        Parent root = loader.load();
        SellPlayersController controller = loader.getController();
        controller.initialize(clubName, client, this);

        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }
   // playing a audio
    private void playAudio() {
        try {

            File audioFile = new File("media\\ipl.mp3");

            String audioPath = audioFile.toURI().toString();
            Media media = new Media(audioPath);
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();
            mediaPlayer.setVolume(0.7);
        } catch (Exception e) {
            System.out.println("Error playing audio: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
