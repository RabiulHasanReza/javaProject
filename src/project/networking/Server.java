package project.networking;

import project.Player;
import project.util.SocketWrapper;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Server {
    private ServerSocket serverSocket;
    private  Map<String, SocketWrapper> clientMap = new HashMap<>();              // for the clubs who join 
    private List<Player> marketPlayers = Collections.synchronizedList(new ArrayList<>());  // for player in market places

    public Server() {
        try {
            serverSocket = new ServerSocket(44444);
            System.out.println("Server started on port 44444.");

            while (true) {
                Socket clientSocket = serverSocket.accept();          //accepting all the clients
                System.out.println("New client connected.");
                serve(clientSocket);
            }
        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
        }
    }

    private void serve(Socket clientSocket) {
        try {
            SocketWrapper socketWrapper = new SocketWrapper(clientSocket);
            String clubName = (String) socketWrapper.read();
            System.out.println("Club joined: " + clubName);
            clientMap.put(clubName, socketWrapper);

            socketWrapper.write(marketPlayers);
            new ReadThreadServer(clubName, socketWrapper, marketPlayers, clientMap);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error handling client: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Server();
    }
}
