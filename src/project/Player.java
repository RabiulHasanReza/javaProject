package project;

import java.io.Serializable;

public class Player implements Serializable{
    private String name;
    private String club;
    private int age;
    private String country;
    private String position;
    private double height;
    private long weeklySalary;
    private Integer jerseyNumber;
    private boolean inMarket;
    
    public Player(String name, String country, int age, double height, String club, String position, Integer jerseyNumber, long weeklySalary) {
        this.name = name;
        this.country = country;
        this.age = age;
        this.height = height;
        this.club = club;
        this.position = position;
        this.jerseyNumber = jerseyNumber; // Can be null if not provided
        this.weeklySalary = weeklySalary;
        this.inMarket=false;
    }


     public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClub() {
        return club;
    }

    public void setClub(String club) {
        this.club = club;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public long  getWeeklySalary() {
        return weeklySalary;
    }

    public void setWeeklySalary(long weeklySalary) {
        this.weeklySalary = weeklySalary;
    }

    public Integer getJerseyNumber() {
        return jerseyNumber;
    }

    public void setJerseyNumber(Integer jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public void setInmarket(boolean t){
        this.inMarket=t;
    }
    public boolean getInMarket(){
        return inMarket;
    }
    public boolean isOwnedBy(String clubName) {
        return club != null && club.equalsIgnoreCase(clubName);
    }
    @Override
     public String toString() {
        return 
        "name= " + name + '\n' +
        "country= " + country + '\n' +
        "age= " + age + '\n'+
        "height= " + height + '\n' +
        "club= " + club + '\n' +
        "role= " + position + '\n' +
        "jerseyNumber= " + jerseyNumber + '\n' +
        "salary= " + weeklySalary +
        '\n';
     }

     public String toString2() {
       
    return String.format(
        "%s, %d, %s, %.2f, %s, %s, %d, %d",
        name, age, country, height, club, position, jerseyNumber, weeklySalary
    );
   }

     public static Player fromString(String playerString) {
        if (playerString == null || playerString.isEmpty()) {
            throw new IllegalArgumentException("Invalid player string");
        }
    
        // Split the string by comma and ensure there are exactly 8 fields
        String[] parts = playerString.split(",", -1); // -1 ensures empty fields are included
        if (parts.length != 8) {
            throw new IllegalArgumentException("Player string must have exactly 8 fields: name, age, country, height, club, position, jerseyNumber, weeklySalary");
        }
    
        try {
            String name = parts[0].trim();
            int age = Integer.parseInt(parts[1].trim());
            String country = parts[2].trim();
            double height = Double.parseDouble(parts[3].trim());
            String club = parts[4].trim();
            String position = parts[5].trim();
            Integer jerseyNumber = Integer.parseInt(parts[6].trim());
            long weeklySalary = Long.parseLong(parts[7].trim());
    
            // Create and return the Player object
            return new Player(name, country, age, height, club, position, jerseyNumber, weeklySalary);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in player string", e);
        }
    }
    
}
