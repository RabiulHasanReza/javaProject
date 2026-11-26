package project;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import project.networking.Client;

import java.util.List;

public class ClubDashboardController {
    @FXML
    private Label clubNameLabel;

    @FXML
    private ListView<String> playersListView;

    @FXML
    private ImageView clubImageView;

    private MainMenu main;
    private String clubName;
    private Client client;

    public void setMain(MainMenu main) {
        this.main = main;
    }

    public void initialize(String clubName, Client client) {
        this.clubName = clubName;
        this.client = client;
        clubNameLabel.setText("Welcome " + clubName);
        loadClubImage();
        loadPlayers();
    }

    private void changeInPlayer() {                     // changing the players club after being sold
        List<Player> marketPlayers = client.marketPlayers();
        for (Player p : marketPlayers) {
            System.out.println(p.toString());
        }
        for (Player player : main.getPlayerDatabase().searchByClub(clubName)) {
            for (Player p : marketPlayers) {
                if (player.getName().equalsIgnoreCase(p.getName())) {
                    main.getPlayerDatabase().updatePlayer(player, p.getClub());
                }
            }
        }
    }

    private void loadPlayers() {
       
        changeInPlayer();
        PlayerDatabase db = main.getPlayerDatabase();
        playersListView.getItems().clear();
        for (Player player : db.searchByClub(clubName)) {
            playersListView.getItems().add(player.toString());
        }
    }

    private void loadClubImage() {         // different logos for different clubs
        String imagePath = switch (clubName.toLowerCase()) {
            case "mumbai indians" -> "file:media/mumbai.png"; 
            case "rajasthan royals" -> "file:media/rajasthan.png";
            case "royal challengers bangalore" -> "file:media/bangalore.png";
            case "punjab kings" -> "file:media/punjab.png";
            case "gujarat titans" -> "file:media/gujrat.png";
            case "chennai super kings" -> "file:media/chennai.png";
            case "delhi capitals" -> "file:media/delhi.png";
            case "kolkata knight riders" -> "file:media/kolkata.png";
            case "lucknow super giants" -> "file:media/lucknow.png";
            case "sunrisers hyderabad" -> "file:media/hydrabad.png";
            default -> "file:media/default.png";  // if a new club without logo
        };

        try {
            Image clubImage = new Image(imagePath);
            clubImageView.setImage(clubImage);
        } catch (Exception e) {
            System.out.println("Error loading club image: " + e.getMessage());
        }
    }

    @FXML
    private void handleBuyPlayers() throws Exception {
        main.showBuyPlayersMenu(clubName, client);
    }

    @FXML
    private void handleSellPlayers() throws Exception {
        
        main.showSellPlayersMenu(clubName, client);
    }

    @FXML
    private void handleLogout() throws Exception {
        
        client.logout();
        main.showClubLogin();
    }
}
