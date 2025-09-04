package com.mycompany.seriestracker;

import java.util.Scanner;

public class SeriesTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display welcome message and ask if user wants to start
        System.out.println("LATEST SERIES - 2025");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String startChoice = scanner.nextLine();

        if (!startChoice.equals("1")) {
            System.out.println("Exiting Series Tracker. Goodbye!");
            System.exit(0); // Exit program if user does not choose 1
        }

        boolean exit = false;

        // Main menu loop
        while (!exit) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("1 Capture a new series");
            System.out.println("2 Search for a series");
            System.out.println("3 Update Series settings");
            System.out.println("4 Delete a series");
            System.out.println("5 Print series report - 2025");
            System.out.println("6 Exit application");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            // Call corresponding SeriesModel methods based on user input
            if (choice.equals("1")) {
                SeriesModel.captureSeries(scanner);
            } else if (choice.equals("2")) {
                SeriesModel.searchSeries(scanner);
            } else if (choice.equals("3")) {
                SeriesModel.updateSeriesSettings(scanner);
            } else if (choice.equals("4")) {
                SeriesModel.deleteSeries(scanner);
            } else if (choice.equals("5")) {
                SeriesModel.printSeriesReport();
            } else if (choice.equals("6")) {
                System.out.println("Exiting Series Tracker. Goodbye!");
                exit = true; // Exit loop and program
            } else {
                System.out.println("Invalid choice! Please enter 1-6.");
            }
        }
    }
}

