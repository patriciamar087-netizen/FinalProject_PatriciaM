package monstercollector;

/*
Author: Patricia

Description:
Starts the Monster Collector Adventure game.
*/

public class Main {

    public static void main(String[] args) {

        // Create player
        Player player = new Player("Patricia");

        // Create monsters
        Monster dragon = new Monster("Dragon", 100, 25, 5, "Rare");
        Monster slime = new Monster("Slime", 30, 5, 1, "Common");
        Monster phoenix = new Monster("Phoenix", 80, 20, 8, "Legendary");

        // Add monsters to player's collection
        player.addMonster(dragon);
        player.addMonster(slime);
        player.addMonster(phoenix);

        // Display player information
        System.out.println("Player: " + player.getName());
        System.out.println("Level: " + player.getLevel());

        System.out.println("\nMonster Collection:");

        // Display player monsters
        for (Monster monster : player.getMonsters()) {
            System.out.println(monster);
        }

        // Create monster collection manager
        MonsterCollection collection = new MonsterCollection();

        // Add monsters to collection
        collection.addMonster(dragon);
        collection.addMonster(slime);
        collection.addMonster(phoenix);

        // Search for a monster
        System.out.println("\nSearching for Dragon...");

        Monster result = collection.searchMonster("Dragon");

        if (result != null) {
            System.out.println("Found: " + result);
        } else {
            System.out.println("Monster not found.");
        }

        // Sort monsters by level
        System.out.println("\nSorting Monsters by Level...");

        collection.sortByLevel();

        for (Monster monster : collection.getMonsters()) {
            System.out.println(monster);
        }

        // Create battle system
        BattleSystem battleSystem = new BattleSystem();

        // Start a battle
        battleSystem.battle(dragon, slime);
    }
}