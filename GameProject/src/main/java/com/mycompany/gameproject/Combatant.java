package com.mycompany.rpg;
//This class is a blueprint for players and enemies. 
//It stores their name, health and attack damage.
// It also provides methods to update stats, take damage and check if they are still alive.

public class Combatant {

    private final String name;
    private int health;
    private int attackDamage;

    public Combatant(String name, int health, int attackDamage) {
        this.name = name;
        this.health = health;
        this.attackDamage = attackDamage;
    }
// Below I used getters methods 

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackDamage() {
        return attackDamage;
    }
// I used setters for these method 

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttackDamage(int attackDamage) {
        this.attackDamage = attackDamage;
    }

    // If combatant takes damage, will - damage from health
    public void takeDamage(int damage) {
        this.health = this.health - damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
// Shows if combatant is alive if health is above 0

    public boolean isAlive() {
        return this.health > 0;
    }
}
