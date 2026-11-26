package project;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PlayerDatabase {

    private List<Player> players;

    public PlayerDatabase() {
        this.players = new ArrayList<>();
    }

    public void loadPlayersFromFile(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String name = data[0];
                String country = data[1];
                int age = Integer.parseInt(data[2]);
                double height = Double.parseDouble(data[3]);
                String club = data[4];
                String position = data[5];
                Integer jerseyNumber = null;

                // Check if jersey number is present
                if (data.length > 6 && !data[6].isEmpty()) {
                    jerseyNumber = Integer.parseInt(data[6]);
                }

                long weeklySalary = Long.parseLong(data[data.length - 1]);

                Player player = new Player(name, country, age, height, club, position, jerseyNumber, weeklySalary);
                players.add(player);
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
         } //catch (NumberFormatException e) {
        //     System.out.println("Error parsing number in the input file: " + e.getMessage());
        // }
    }

    public boolean addPlayer(Player player) {
        // Check if a player with the same name and club already exists
        for (Player existingPlayer : players) {
            if (existingPlayer.getName().equalsIgnoreCase(player.getName())) {
                return false; // Player already exists
            }
        }
    
        // If no match found, add the new player
        players.add(player);
        return true;
    }
    
    public void updatePlayer(Player updatedPlayer,String clubname) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(updatedPlayer.getName())) {
                p.setClub(clubname);
            }
        }
        //System.out.println("Player not found in database: " + updatedPlayer);
    }
    public void setMarket(Player updatedPlayer,boolean t) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(updatedPlayer.getName())) {
                p.setInmarket(t);
            }
        }
        //System.out.println("Player not found in database: " + updatedPlayer);
    }
    

    public List<Player> searchByName(String name) {
        List<Player> foundPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                foundPlayers.add(p);
            }
        }
        return foundPlayers;
    }

    public List<Player> searchByClubAndCountry(String club, String country) {
        List<Player> results = new ArrayList<>();
        for (Player player : players) {
            if (player.getCountry().equalsIgnoreCase(country) &&
                    (club.equalsIgnoreCase("ANY") || player.getClub().equalsIgnoreCase(club))) {
                results.add(player);
            }
        }
        return results;
    }
    public List<Player> searchByClub(String clubName) {
        List<Player> result = new ArrayList<>();
        for (Player player : players) {
            if (clubName == null) {
                if (player.getClub() == null) {
                    result.add(player);
                }
            } else {
                if (clubName.equalsIgnoreCase(player.getClub())) {
                    result.add(player);
                }
            }
        }
        return result;
    }
    

    public List<Player> searchByPosition(String position) {
        List<Player> foundPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p.getPosition().equalsIgnoreCase(position)) {
                foundPlayers.add(p);
            }
        }
        return foundPlayers;
    }

    public List<Player> searchBySalaryRange(long minSalary, long maxSalary) {
        List<Player> foundPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p.getWeeklySalary() >= minSalary && p.getWeeklySalary() <= maxSalary) {
                foundPlayers.add(p);
            }
        }
        return foundPlayers;
    }

    public Map<String, Integer> countryWisePlayerCount() {

        Map<String, Integer> cwpc = new HashMap<>();

        for (Player player : players) {
            String country = player.getCountry();

            // Increment the count for the country
            cwpc.put(country, cwpc.getOrDefault(country, 0) + 1);
        }
        return cwpc;

    }

    public void searching() {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("\nPlayer Searching Options:");
            System.out.println("(1) By Player Name");
            System.out.println("(2) By Club and Country");
            System.out.println("(3) By Position");
            System.out.println("(4) By Salary Range");
            System.out.println("(5) Country-wise Player Count");
            System.out.println("(6) Back to Main Menu");
            System.out.print("Enter your choice: ");
            int n;
            n = s.nextInt();
            s.nextLine();
            if (n == 1) {
                System.out.println("Enter a name to search Player");
                String name = s.nextLine();
                List<Player> players = searchByName(name);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("No such player with this name");
                }

            } else if (n == 2) {
                System.out.print("Enter a country : ");
                String country = s.nextLine();
                System.out.print("Enter a club : ");
                String club = s.nextLine();
                List<Player> players = searchByClubAndCountry(club, country);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("No such player with this country and club");
                }
            } else if (n == 3) {
                System.out.println("Enter the position");
                String position = s.nextLine();
                List<Player> players = searchByPosition(position);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("No such player with this position");
                }
            }

            else if (n == 4) {
                System.out.println("give the lower bound of salary");
                long lb = s.nextLong();
                System.out.println("give the upper bound of salary");
                long hb = s.nextLong();
                s.nextLine();
                System.out.println("player with salary in this range :");
                List<Player> players = searchBySalaryRange(lb, hb);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("No such player with this weekly salary range");
                }

            }

            else if (n == 5) {
                System.out.println("Country-wise player count:");
                Map<String, Integer> players = countryWisePlayerCount();

                for (Map.Entry<String, Integer> entry : players.entrySet()) {
                    System.out.println("Country: " + entry.getKey() + ": Player Count: " + entry.getValue());
                }
            }

            else if (n == 6) {
                System.out.println("going back to main menu");
                return;
            }

            else {
                System.out.println("Invalid option. Please select a valid menu option.");
                continue;
            }

        }
    }
    private boolean doesClubExist(String clubName) {
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                return true;
            }
        }
        return false;
    }

    public List<Player> maximumSalary(String clubName) {
        List<Player> maxSalaryPlayers = new ArrayList<>();
        long maxSalary = 0;

        if (!doesClubExist(clubName)) {
            throw new IllegalArgumentException("Club '" + clubName + "' does not exist.");
        }

        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (player.getWeeklySalary() > maxSalary) {
                    maxSalary = player.getWeeklySalary();
                }
            }
        }
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (player.getWeeklySalary() == maxSalary) {
                    maxSalaryPlayers.add(player);
                }
            }
        }

        return maxSalaryPlayers;
    }

    public List<Player> maximumAge(String clubName) {
        List<Player> maxAgePlayers = new ArrayList<>();
        int maxAge = 0;
        if (!doesClubExist(clubName)) {
            throw new IllegalArgumentException("Club '" + clubName + "' does not exist.");
        }
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (player.getAge() > maxAge) {
                    maxAge = player.getAge();
                }
            }
        }
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (player.getAge() == maxAge) {
                    maxAgePlayers.add(player);
                }
            }
        }
        return maxAgePlayers;
    }

    public List<Player> maximumHeight(String clubName) {
        List<Player> maxHeightPlayers = new ArrayList<>();
        double maxHeight = 0.00;
        if (!doesClubExist(clubName)) {
            throw new IllegalArgumentException("Club '" + clubName + "' does not exist.");
        }
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (player.getHeight() > maxHeight) {
                    maxHeight = player.getHeight();
                }
            }
        }
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                if (player.getHeight() == maxHeight) {
                    maxHeightPlayers.add(player);
                }
            }
        }
        return maxHeightPlayers;
    }

    public long totalYearlySalary(String clubName) {
        long totalSalary = 0;
        if (!doesClubExist(clubName)) {
            throw new IllegalArgumentException("Club '" + clubName + "' does not exist.");
        }
        for (Player player : players) {
            if (player.getClub().equalsIgnoreCase(clubName)) {
                totalSalary += player.getWeeklySalary() * 52;
            }
        }
        return totalSalary;
    }

    public void clubSearching() {
        Scanner s = new Scanner(System.in);

        while (true) {
            

            System.out.println("\nClub Searching Options:");
            System.out.println("(1) Player(s) with the maximum salary of a club");
            System.out.println("(2) Player(s) with the maximum age of a club");
            System.out.println("(3) Player(s) with the maximum height of a club");
            System.out.println("(4) Total yearly salary of a club");
            System.out.println("(5) Back to Main Menu");

            int n = s.nextInt();
            s.nextLine();
            

            if (n == 1) {
                System.out.println("enter a club name");
                String clubName = s.nextLine();
                List<Player> players = maximumSalary(clubName);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("no such club found");
                }
            } else if (n == 2) {
                System.out.println("enter a club name");
                String clubName = s.nextLine();
                List<Player> players = maximumAge(clubName);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("no such club found");
                }
            } else if (n == 3) {
                System.out.println("enter a club name");
                String clubName = s.nextLine();
                List<Player> players = maximumHeight(clubName);
                if (!players.isEmpty()) {
                    for (Player p : players) {
                        System.out.println(p);
                    }
                } else {
                    System.out.println("no such club found");
                }

            } else if (n == 4) {
                System.out.println("enter a club name");
                String clubName = s.nextLine();
                long totalSalary = totalYearlySalary(clubName);
                if (totalSalary != 0) {
                    System.out.printf("Total yearly salary of the club: %d\n", totalSalary);
                } else {
                    System.out.println("no such club found");
                }
            } else if (n == 5) {
                System.out.println("going back to main menu");
                return;
            } else {
                System.out.println("Invalid option. Please select a valid menu option.");
                continue;
            }

        }

    }

    public void writeToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Player player : players) {
                String line = String.format("%s,%s,%d,%.2f,%s,%s,%s,%d\n",
                        player.getName(), player.getCountry(), player.getAge(), player.getHeight(),
                        player.getClub(), player.getPosition(),
                        player.getJerseyNumber() != null ? player.getJerseyNumber().toString() : "", player.getWeeklySalary());
                writer.write(line);
            }
            System.out.println("Data successfully written to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
    public List<Player> getPlayers(){
         return players;
    }
    public boolean isInMarket(String name){
          List<Player> sn = searchByName(name);

          return sn.get(0).getInMarket();
    }
    
}
