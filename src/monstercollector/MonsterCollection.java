package monstercollector;

import java.util.ArrayList;

/*
Patricia

Manages the player's monster collection.
*/

public class MonsterCollection {

    // List of collected monsters
    private ArrayList<Monster> monsters;

    // Create an empty collection
    public MonsterCollection() {
        monsters = new ArrayList<>();
    }

    // Add a monster to the collection
    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    // Display all monsters
    public void displayMonsters() {

        for (Monster monster : monsters) {
            System.out.println(monster);
        }
    }

    // Search for a monster by name
    public Monster searchMonster(String name) {

        for (Monster monster : monsters) {

            if (monster.getName().equalsIgnoreCase(name)) {
                return monster;
            }
        }

        return null;
    }
}