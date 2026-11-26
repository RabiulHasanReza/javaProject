package project;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import project.networking.Client;
import javafx.application.Platform;

import java.util.List;

public class SellPlayersController {
    @FXML
    private ListView<String> clubPlayersListView;

    private MainMenu main;
    private Client client;
    private String clubName;

    public void initialize(String clubName, Client client, MainMenu main) {
        this.clubName = clubName;
        this.client = client;
        this.main = main;

        loadClubPlayers();
    }

    private void loadClubPlayers() {
        Platform.runLater(() -> {
            clubPlayersListView.getItems().clear();
            List<Player> clubPlayers = main.getPlayerDatabase().searchByClub(clubName);
            for (Player player : clubPlayers) {
                if(!player.getInMarket())           //selling player and removing it form list of sell
                clubPlayersListView.getItems().add(player.toString2());
            }
        });
    }

    @FXML
    private void handleSellSelectedPlayer() {
        String selectedPlayerInfo = clubPlayersListView.getSelectionModel().getSelectedItem();
        if (selectedPlayerInfo != null) {
            Player player = Player.fromString(selectedPlayerInfo);
            try {
                // Sell player via client 
                client.sellPlayer(player);
                // Refresh the list of club players
                loadClubPlayers();
            } catch (Exception e) {
                System.out.println("Error selling player: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleBackToDashboard() throws Exception {
        main.showClubDashboard(clubName, client);
    }
}
