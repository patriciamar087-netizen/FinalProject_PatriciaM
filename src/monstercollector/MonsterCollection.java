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

    /*
    Author: Patricia

    Algorithm: Recursive Monster Counter

    Counts the total number of monsters in the collection
    using recursion.

    Time Complexity: O(n)
    */
    public int countMonstersRecursive() {
        return countHelper(0);
    }

    /*
    Author: Patricia

    Recursive helper method.

    Base Case:
    When the index reaches the end of the list,
    there are no more monsters to count.

    Recursive Case:
    Count the current monster and continue
    counting the remaining monsters.
    */
    private int countHelper(int index) {

        // Base case
        if (index >= monsters.size()) {
            return 0;
        }

        // Recursive case
        return 1 + countHelper(index + 1);
    }

    // Return the monster list
    public ArrayList<Monster> getMonsters() {
        return monsters;
    }
}