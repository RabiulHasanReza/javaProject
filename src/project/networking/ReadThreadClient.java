package project.networking;

import project.util.SocketWrapper;


public class ReadThreadClient implements Runnable {
    private final SocketWrapper socketWrapper;
    private final Client client;

    public ReadThreadClient(SocketWrapper socketWrapper, Client client) {
        this.socketWrapper = socketWrapper;
        this.client = client;
        new Thread(this).start();
    }

    @Override
    public void run() {
        try {
            while (true) {
                Object data = socketWrapper.read();
                if (data != null) {
                    client.handleReceivedData(data);                     //getting the data from server
                }
            }
        } catch (Exception e) {
            System.out.println("Error in ReadThreadClient: " + e.getMessage());
        }
    }
}
