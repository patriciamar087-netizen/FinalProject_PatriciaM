package monstercollector;

import java.util.LinkedList;

/*
 Patricia
Stores previous battle results using a LinkedList.
*/

public class BattleHistory {

    // List of battle records
    private LinkedList<String> history;

    // Create empty battle history
    public BattleHistory() {
        history = new LinkedList<>();
    }

    // Add a battle result
    public void addBattle(String result) {
        history.add(result);
    }

    // Display battle history
    public void displayHistory() {

        System.out.println("\nBattle History:");

        for (String battle : history) {
            System.out.println(battle);
        }
    }
}
