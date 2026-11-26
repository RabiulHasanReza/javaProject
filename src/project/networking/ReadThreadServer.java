package project.networking;

import project.Player;
import project.util.SocketWrapper;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ReadThreadServer implements Runnable {
    private final String clubName;
    private final SocketWrapper socketWrapper;
    private final List<Player> marketPlayers;
    private final Map<String, SocketWrapper> clientMap;
    public ReadThreadServer(String clubName, SocketWrapper socketWrapper, List<Player> marketPlayers, Map<String, SocketWrapper> clientMap) {
        this.clubName = clubName;
        this.socketWrapper = socketWrapper;
        this.marketPlayers = marketPlayers;
        this.clientMap = clientMap;

        new Thread(this).start();              //starting new tread for server 
    }

    @Override
    public void run() {
        try {
            while (true) {
                String command = (String) socketWrapper.read();
    
                if (command.equalsIgnoreCase("buy")) {
                    Player player = (Player) socketWrapper.read();
                    String buyerClub = (String) socketWrapper.read();
                    synchronized (marketPlayers) {
                           for(Player p : marketPlayers){
                                 if(p.getName().equalsIgnoreCase(player.getName())){
                                    p.setInmarket(false);            // if bought not in market place anymore
                                    p.setClub(buyerClub);              // change the club name to new owner club
                                 broadcastMarketUpdate();             // broadcasting after every change
                                 System.out.println("worked");
                                  break;
                                 }
                           }  for(Player p : marketPlayers){
                               System.out.println(p);
                           }
                    }     
                } else if (command.equalsIgnoreCase("sell")) {
                    Player player = (Player) socketWrapper.read();
                    synchronized (marketPlayers) {
                        player.setInmarket(true);                  // in market place after selling
                        marketPlayers.add(player);                   // adding the player to market players
                        broadcastMarketUpdate();
                    }
                    System.out.println("Player listed for sale: " + player.getName());
                    
                } else if (command.equalsIgnoreCase("logout")) {

                    clientMap.remove(clubName);
                    socketWrapper.closeConnection();
                    System.out.println(clubName + " logged out.");
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error in ReadThreadServer: " + e.getMessage());
        }
    }

    private void broadcastMarketUpdate() {
        synchronized (marketPlayers) {                  //synchronizing becaused used by many clients
            for (SocketWrapper clientSocket : clientMap.values()) {
                try {
                    clientSocket.write(marketPlayers);
                    System.out.println("written");
                } catch (IOException e) {
                    System.out.println("Error broadcasting market update: " + e.getMessage());
                }
            }
        }
    }
}
