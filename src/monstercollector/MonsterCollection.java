package monstercollector;

import java.util.ArrayList;

/*
Author: Patricia

Description:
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

    // Sort monsters from highest level to lowest
    public void sortByLevel() {
        monsters.sort((m1, m2) -> m2.getLevel() - m1.getLevel());
    }

    // Return the monster list
    public ArrayList<Monster> getMonsters() {
        return monsters;
    }
}