package monstercollector;

/*
Author: Patricia

Description:
Handles battles between monsters.
*/

public class BattleSystem {

    // Start a battle between two monsters
    public void battle(Monster monster1, Monster monster2) {

        // Create temporary health values
        int health1 = monster1.getHealth();
        int health2 = monster2.getHealth();

        System.out.println("\nBattle Start!");
        System.out.println(monster1.getName() + " vs " + monster2.getName());

        // Continue battling while both monsters are alive
        while (health1 > 0 && health2 > 0) {

            // Monster 1 attacks
            health2 -= monster1.getAttack();

            System.out.println(monster1.getName() +
                    " attacks for " +
                    monster1.getAttack() +
                    " damage.");

            // Stop if monster 2 is defeated
            if (health2 <= 0) {
                break;
            }

            // Monster 2 attacks
            health1 -= monster2.getAttack();

            System.out.println(monster2.getName() +
                    " attacks for " +
                    monster2.getAttack() +
                    " damage.");
        }

        // Display winner
        if (health1 > 0) {
            System.out.println("\nWinner: " +
                    monster1.getName());
        } else {
            System.out.println("\nWinner: " +
                    monster2.getName());
        }
    }
}