package monstercollector;

/*
Patricia Martinez
Stores information about a monster.
*/

public class Monster {

    // Monster information
    private String name;
    private int health;
    private int attack;
    private int level;
    private String rarity;

    // Create a new monster
    public Monster(String name, int health, int attack, int level, String rarity) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.level = level;
        this.rarity = rarity;
    }

    // Return the monster's name
    public String getName() {
        return name;
    }

    // Return health points
    public int getHealth() {
        return health;
    }

    // Return attack power
    public int getAttack() {
        return attack;
    }

    // Return monster level
    public int getLevel() {
        return level;
    }

    // Return monster rarity
    public String getRarity() {
        return rarity;
    }

    // Display monster information
    @Override
    public String toString() {
        return name +
                " | HP: " + health +
                " | Attack: " + attack +
                " | Level: " + level +
                " | Rarity: " + rarity;
    }
}