package project.networking;

import project.Player;
import project.util.SocketWrapper;
import project.MainMenu;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class Client {
     private SocketWrapper socketWrapper;
    private List<Player> marketUpdateCallback = new ArrayList<>();
    
    private MainMenu main;

    public Client(String serverAddress, int serverPort, String clubName,MainMenu main) {
        try {
            this.main=main;
            this.socketWrapper = new SocketWrapper(serverAddress, serverPort);
            socketWrapper.write(clubName);
            System.out.println("Connected to server as: " + clubName);

            new ReadThreadClient(socketWrapper, this);
            

        } catch (IOException e) {
            throw new RuntimeException("Error connecting to server: " + e.getMessage());
        }
    }

    public synchronized List<Player> marketPlayers(){
        return marketUpdateCallback;
    }

    public void buyPlayer(Player player, String buyerClub) {
        try {
            socketWrapper.write("buy");            //comand to server for buy
            socketWrapper.write(player);             //sending the player to buy
            socketWrapper.write(buyerClub);
            main.getPlayerDatabase().setMarket(player,false);       // not in market anymore because it is bought
            main.getPlayerDatabase().updatePlayer(player,buyerClub);  // update the club name of the newly bought player
    
          
        } catch (IOException e) {
            System.out.println("Error buying player: " + e.getMessage());
        }
    }
    
    
    public void sellPlayer(Player player) {
        try {
            socketWrapper.write("sell");  //comand to server for sell
            socketWrapper.write(player);    //sending the player to sell
            main.getPlayerDatabase().setMarket(player,true);    // in market after selling
        } catch (IOException e) {
            System.out.println("Error selling player: " + e.getMessage());
        }
    }
    

    public void handleReceivedData(Object data) {
        if (data instanceof List<?>) {
            try {
                @SuppressWarnings("unchecked")
                List<Player> playerList = (List<Player>) data;                    //collecting data sendback from server
                marketUpdateCallback.clear();
                marketUpdateCallback.addAll(playerList);
                
            //    for(Player p : marketUpdateCallback){
            //          System.out.println(p.getName());
            //    }
            } catch (ClassCastException e) {
                System.out.println("Error: Received data is not a valid player list.");
            }
        } else {
            System.out.println("Unknown data type received: " + data);
        }
    }
    public void logout() {
        try {
            socketWrapper.write("logout");
            socketWrapper.closeConnection();
        } catch (IOException e) {
            System.out.println("Error logging out: " + e.getMessage());
        }
    }
}