package monstercollector;

import java.util.ArrayList;

/*
 * Patricia

Stores information about the player
and the monsters they collect.
*/

public class Player {

    // Player name
    private String name;

    // Player level
    private int level;

    // List of monsters owned by the player
    private ArrayList<Monster> monsters;

    // Create a new player
    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.monsters = new ArrayList<>();
    }

    // Add a monster to the player's collection
    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    // Return the player's monster collection
    public ArrayList<Monster> getMonsters() {
        return monsters;
    }

    // Return the player's name
    public String getName() {
        return name;
    }

    // Return the player's level
    public int getLevel() {
        return level;
    }

    // Increase player level
    public void levelUp() {
        level++;
    }
}