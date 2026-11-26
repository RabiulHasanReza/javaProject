package project;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import project.networking.Client;


import java.util.List;

public class BuyPlayersController {
    @FXML
    private ListView<String> marketPlayersListView;

    private MainMenu main;
    private Client client;
    private String clubName;
    private List<Player> clubP;
    public void initialize(String clubName, Client client, MainMenu main) {
        this.clubName = clubName;
        this.client = client;
        this.main = main;
        this.clubP=main.getPlayerDatabase().searchByClub(clubName);
        refreshMarketPlayers();
    }

    @FXML
    private void handleBuySelectedPlayer() {
        String selectedPlayerInfo = marketPlayersListView.getSelectionModel().getSelectedItem();

        if (selectedPlayerInfo != null) {
            try {
                Player player = Player.fromString(selectedPlayerInfo);

                client.buyPlayer(player, clubName);
               
                refreshMarketPlayers();
                showAlert("Successful Purchase", "Bought player: " + player.getName());
            } catch (Exception e) {
                System.out.println("Error buying player: " + e.getMessage());
                showAlert("Error", "An error occurred while buying the player.");
            }
        } else {
            showAlert("No Player Selected", "Please select a player to buy.");
        }
    }

    // Refresh the market players list from the client
    public void refreshMarketPlayers() {
        List<Player> marketPlayers = client.marketPlayers();
        updateMarketPlayers(marketPlayers);
    }

    // Update the ListView with the current market players
    public void updateMarketPlayers(List<Player> marketPlayers) {
        Platform.runLater(() -> {
            marketPlayersListView.getItems().clear();
            
            if (marketPlayers == null || marketPlayers.isEmpty()) {
                System.out.println("No players in the market.");
                return;
            }
            synchronized (marketPlayers){
            for (Player player : marketPlayers) {
                if(!player.getClub().equalsIgnoreCase(clubName) && player.getInMarket()){      //showing the players in market and not owned by this club
                        marketPlayersListView.getItems().add(player.toString2());
                    }     
            }
        }
            System.out.println("Market players updated. Total players: " + marketPlayersListView.getItems().size());
        });
    }
    @FXML
    private void handleBackToDashboard() throws Exception {
        main.showClubDashboard(clubName, client);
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
