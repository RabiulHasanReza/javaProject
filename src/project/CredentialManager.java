package project;
import java.io.*;
import java.util.HashMap;
import java.util.Map;


public class CredentialManager {
    private static final String CREDENTIAL_FILE = "C:\\Users\\Rabiul Hasan Reza\\OneDrive\\Desktop\\javaTermProject\\src\\project\\credentials.txt";

    // Load credentials from the file
    public static Map<String, String> loadCredentials() {
        Map<String, String> credentials = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIAL_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    credentials.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading credentials file: " + e.getMessage());
        }
        return credentials;
    }

    // Save a new credential to the file
    public static boolean saveCredential(String username, String password) {
        Map<String, String> credentials = loadCredentials();

        if (credentials.containsKey(username)) {
            return false; // Username already exists
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CREDENTIAL_FILE, true))) {
            writer.write(username + ":" + password);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to credentials file: " + e.getMessage());
        }

        return true;
    }
}
