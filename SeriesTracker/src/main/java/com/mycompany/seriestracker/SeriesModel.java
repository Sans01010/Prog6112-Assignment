package com.mycompany.seriestracker;

public class SeriesModel {

    // Array to store up to 100 series
    private static SeriesModel[] seriesList = new SeriesModel[100];

    private static int seriesCount = 0;

    private int seriesId;
    private String name;
    private String genre;
    private int ageRestriction;
    private int numEpisodes;

    // Constructor to initialize a new series object
    // Title: Constructor example in Java
    // Author: ChatGPT
    // Date: 04/09/2025
    // Version: GPT-4
    // Available https://chatgpt.com/c/68b995cd-9e44-832f-b2c2-402bf58dc4e9 
    public SeriesModel(int seriesId, String name, String genre, int ageRestriction, int numEpisodes) {
        this.seriesId = seriesId;
        this.name = name;
        this.genre = genre;
        this.ageRestriction = ageRestriction;
        this.numEpisodes = numEpisodes;
    }

    // Getter for seriesId
    public int getSeriesId() {
        return seriesId;
    }

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter for genre
    public String getGenre() {
        return genre;
    }

    // Getter and setter for ageRestriction
    public int getAgeRestriction() {
        return ageRestriction;
    }

    public void setAgeRestriction(int ageRestriction) {
        this.ageRestriction = ageRestriction;
    }

    // Getter and setter for numEpisodes
    public int getNumEpisodes() {
        return numEpisodes;
    }

    public void setNumEpisodes(int numEpisodes) {
        this.numEpisodes = numEpisodes;
    }

    // Method to capture new series data from the user
    public static void captureSeries(java.util.Scanner scanner) {
        System.out.println("\nCapture a new series:");
        System.out.print("Enter the series id: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        // Ensure valid age restriction between 2 and 18
        // Title: Age restriction validation java
        // Author: ChatGPT
        // Date: 04/09/2025
        // Version: GPT-4
        // Available: https://chatgpt.com/c/68b99440-bd50-8326-b6e1-014a8eb32dce 
        int age;
        while (true) {
            System.out.print("Enter the series age restriction (2-18): ");
            age = Integer.parseInt(scanner.nextLine());
            if (age >= 2 && age <= 18) {
                break;
            }
            System.out.println("Invalid age! Must be between 2 and 18.");
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        int episodes = Integer.parseInt(scanner.nextLine());

        // Add new series to the array and increment count
        seriesList[seriesCount++] = new SeriesModel(id, name, "", age, episodes);
        System.out.println("Series processed successfully!!!");

        // Option to return to menu or exit
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting Series Tracker. Goodbye!");
            System.exit(0);
        }
    }

    // Method to search for a series by its ID
    public static void searchSeries(java.util.Scanner scanner) {
        System.out.print("Enter the series id to search: ");
        int searchId = Integer.parseInt(scanner.nextLine());
        boolean found = false;

        // Loop through series list to find matching ID
        for (int i = 0; i < seriesCount; i++) {
            if (seriesList[i].getSeriesId() == searchId) {
                System.out.println("\n" + seriesList[i].toString());
                found = true;
                break;
            }
        }

        // If series not found
        if (!found) {
            System.out.println("Series with Series Id: " + searchId + " was not found!");
        }

        // Option to return to menu or exit
        System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting Series Tracker. Goodbye!");
            System.exit(0);
        }
    }

    // Method to update an existing series' settings
    public static void updateSeriesSettings(java.util.Scanner scanner) {
        System.out.print("Enter the series id to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        boolean found = false;

        for (int i = 0; i < seriesCount; i++) {
            if (seriesList[i].getSeriesId() == id) {
                found = true;

                // Update series name if input is provided
                System.out.print("Enter new series name (leave blank to keep current): ");
                String newName = scanner.nextLine();
                if (!newName.trim().isEmpty()) {
                    seriesList[i].setName(newName);
                }

                // Update age restriction with validation
                int newAge;
                while (true) {
                    System.out.print("Enter new age restriction (2-18): ");
                    newAge = Integer.parseInt(scanner.nextLine());
                    if (newAge >= 2 && newAge <= 18) {
                        seriesList[i].setAgeRestriction(newAge);
                        break;
                    }
                    System.out.println("Invalid age! Must be between 2 and 18.");
                }

                // Update number of episodes
                System.out.print("Enter new number of episodes: ");
                int newEpisodes = Integer.parseInt(scanner.nextLine());
                seriesList[i].setNumEpisodes(newEpisodes);

                System.out.println("Series settings updated successfully!");
                break;
            }
        }

        // If series not found
        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    // Method to delete a series from the list
    public static void deleteSeries(java.util.Scanner scanner) {
        System.out.print("Enter the series id to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        boolean found = false;

        for (int i = 0; i < seriesCount; i++) {
            if (seriesList[i].getSeriesId() == id) {
                found = true;
                System.out.print("Are you sure you want to delete this series? (Y) for yes, (N) for No: ");
                String confirm = scanner.nextLine();

                if (confirm.equalsIgnoreCase("Y")) {
                    // Shift remaining series to fill deleted slot
                    for (int j = i; j < seriesCount - 1; j++) {
                        seriesList[j] = seriesList[j + 1];
                    }
                    seriesList[--seriesCount] = null;
                    System.out.println("Series with Series Id: " + id + " has been successfully deleted!");
                } else if (confirm.equalsIgnoreCase("N")) {
                    System.out.println("Deletion cancelled. Returning to menu.");
                } else {
                    System.out.println("Invalid input! Returning to menu.");
                }
                break;
            }
        }

        // If series is not found
        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    // Print a report of all series in the tracker
    public static void printSeriesReport() {
        System.out.println("\n--- SERIES REPORT - 2025 ---");
        for (int i = 0; i < seriesCount; i++) {
            System.out.println(seriesList[i].toString());
        }
    }

    // Custom string representation of a series
    @Override
    public String toString() {
        return "SERIES ID: " + seriesId
                + "  SERIES NAME: " + name
                + "  SERIES AGE RESTRICTION: " + ageRestriction
                + "  SERIES NUMBER OF EPISODES: " + numEpisodes;
    }
}
