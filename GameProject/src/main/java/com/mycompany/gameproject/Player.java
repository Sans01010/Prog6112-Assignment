package com.mycompany.rpg;
//This class has the main functions of the game like displaying the text

import java.util.Scanner;

public class Player extends Combatant {

    public Player(String name, int health, int attackDamage) {
        super(name, health, attackDamage);
    }

    public static void startGame() {
        try (Scanner scanner = new Scanner(System.in)) {
            Player player = new Player("Player", 50, 20);
            // This sets up an array of enemies, each with their names, health and attack damage
            Combatant[] enemies = new Combatant[6];
            enemies[0] = new Combatant("Gremlin", 100, 50);
            enemies[1] = new Combatant("Skeleton", 250, 100);
            enemies[2] = new Combatant("Demon Lord", 500, 150);
            enemies[3] = new Combatant("Dragon King", 1000, 800);
            enemies[4] = new Combatant("Great Ogre", 1500, 1200);
            enemies[5] = new Combatant("GOD", 2000, 2000);

            boolean running = true;
            while (running) {
// This will display the text for the Main Menu and options for the player to see
                System.out.println("===== Main Menu =====");
                System.out.println("1. Fight");
                System.out.println("2. Train");
                System.out.println("3. Exit Application");
                System.out.print("Enter option: ");
                int menuChoice = scanner.nextInt();

                switch (menuChoice) {
                    case 1:
                        boolean inFightMenu = true;
                        while (inFightMenu) {
                            System.out.println("===== Choose Opponent =====");
                            System.out.println("1. Fight Gremlin (Health: 100, Attack Damage: 50)");
                            System.out.println("2. Fight Skeleton (Health: 250, Attack Damage: 100)");
                            System.out.println("3. Fight Demon Lord (Health: 500, Attack Damage: 150)");
                            System.out.println("4. Fight Dragon King (Health: 1000, Attack Damage: 800)");
                            System.out.println("5. Fight Great Ogre (Health: 1500, Attack Damage: 1200)");
                            System.out.println("6. Fight GOD (Health: 2000, Attack Damage: 2000)");
                            System.out.println("7. Back To Menu");
                            System.out.print("Enter option: ");
                            int fightChoice = scanner.nextInt();

                            // This code starts a fight with a chosen enemy and begins a
                            //loop where the player attacks the enemy repeatedly until the fight is over.
                            // Title: Text-based game attack loops
                            // Author: ChatGPT
                            // Date: 04/09/2025
                            // Version: GPT-4
                            // Available: https://chatgpt.com/c/68b98472-af0c-8325-b710-dafe03e90189  
                            if (fightChoice >= 1 && fightChoice <= 6) {

                                Combatant template = enemies[fightChoice - 1];
                                Combatant enemy = new Combatant(template.getName(), template.getHealth(), template.getAttackDamage());
                                boolean battleOver = false;
                                while (!battleOver) {
                                    enemy.takeDamage(player.getAttackDamage());
                                    System.out.println(player.getName() + " attacks " + enemy.getName() + " for " + player.getAttackDamage() + " damage. " + enemy.getName() + " health: " + enemy.getHealth());
                                    if (!enemy.isAlive()) {
                                        System.out.println("You win, press 1 to go back to menu");
                                        waitForOne(scanner);
                                        battleOver = true;
                                        break;
                                    }
                                    player.takeDamage(enemy.getAttackDamage());
                                    System.out.println(enemy.getName() + " attacks " + player.getName() + " for " + enemy.getAttackDamage() + " damage. " + player.getName() + " health: " + player.getHealth());
                                    if (!player.isAlive()) {
                                        System.out.println("Game over, press 1 to go back to menu");
                                        waitForOne(scanner);
                                        player.setHealth(50);
                                        player.setAttackDamage(20);
                                        battleOver = true;
                                    }
                                }
                                // The code below closes the fight menu after a 
                                // battle or when choosing option 7 and shows "Invalid option" for wrong numbers entered.
                                // Title: Invalid option handling
                                // Author: ChatGPT
                                // Date: 04/09/2025
                                // Version: GPT-4
                                // Available: https://chatgpt.com/c/68b98986-0170-832e-aa33-328ac7db5720 

                                inFightMenu = false;
                            } else if (fightChoice == 7) {
                                inFightMenu = false;
                            } else {
                                System.out.println("Invalid option");
                            }
                        }
                        break;
                    case 2:     // The code below displays the training option texts to player
                        boolean inTrainingMenu = true;
                        while (inTrainingMenu) {
                            System.out.println("===== Training =====");
                            System.out.println("Current Health: " + player.getHealth());
                            System.out.println("Current Attack Damage: " + player.getAttackDamage());
                            System.out.println("1. Train Health");
                            System.out.println("2. Train Attack Damage");
                            System.out.println("3. Back To Menu");
                            System.out.print("Enter option: ");
                            int trainChoice = scanner.nextInt();

                            switch (trainChoice) {
                                case 1:
                                    boolean inHealthTraining = true;
                                    while (inHealthTraining) {
                                        System.out.println("Health: " + player.getHealth() + " | Attack Damage: " + player.getAttackDamage());
                                        System.out.println("1. Do Pushups (+30 Health)");
                                        System.out.println("2. Back To Training Menu");
                                        System.out.print("Enter option: ");
                                        int pushChoice = scanner.nextInt();
                                        switch (pushChoice) {
                                            case 1:
                                                int next = player.getHealth() + 30;
                                                player.setHealth(next);
                                                System.out.println("Health increased to " + player.getHealth());
                                                break;
                                            case 2:
                                                inHealthTraining = false;
                                                break;
                                            default:
                                                System.out.println("Invalid option");
                                                break;
                                        }
                                    }
                                    break;
                                case 2:
                                    boolean inDamageTraining = true;
                                    while (inDamageTraining) {
                                        System.out.println("Health: " + player.getHealth() + " | Attack Damage: " + player.getAttackDamage());
                                        System.out.println("1. Attack Dummy (+25 Attack Damage)");
                                        System.out.println("2. Back To Training Menu");
                                        System.out.print("Enter option: ");
                                        int dmgChoice = scanner.nextInt();
                                        switch (dmgChoice) {
                                            case 1:
                                                int next = player.getAttackDamage() + 25;
                                                player.setAttackDamage(next);
                                                System.out.println("Attack Damage increased to " + player.getAttackDamage());
                                                break;
                                            case 2:
                                                inDamageTraining = false;
                                                break;
                                            default:
                                                System.out.println("Invalid option");
                                                break;
                                        }
                                    }
                                    break;
                                case 3:
                                    inTrainingMenu = false;
                                    break;
                                default:
                                    System.out.println("Invalid option");
                                    break;
                            }
                        }
                        break;
                    case 3:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option");
                        break;
                }
            }
            System.out.println("Application closed");
        }
    }

    // This code below waits for the player to enter the number 1
    private static void waitForOne(Scanner scanner) {
        int value = 0;
        while (value != 1) {
            System.out.print("Enter 1: ");
            value = scanner.nextInt();
        }
    }
}
