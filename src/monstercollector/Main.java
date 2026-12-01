package monstercollector;

/*
Patricia

Starts the Monster Collector Adventure game.
*/

public class Main {

    public static void main(String[] args) {

        // Create player
        Player player = new Player("Patricia");

        // Create monsters
        Monster dragon = new Monster("Dragon", 100, 25, 5, "Rare");
        Monster slime = new Monster("Slime", 30, 5, 1, "Common");

        // Add monsters to player's collection
        player.addMonster(dragon);
        player.addMonster(slime);

        // Display player information
        System.out.println("Player: " + player.getName());
        System.out.println("Level: " + player.getLevel());

        System.out.println("\nMonster Collection:");

        // Display player monsters
        for (Monster monster : player.getMonsters()) {
            System.out.println(monster);
        }

        // Create a monster collection manager
        MonsterCollection collection = new MonsterCollection();

        // Add monsters to the collection
        collection.addMonster(dragon);
        collection.addMonster(slime);

        System.out.println("\nSearching for Dragon...");

        // Search for a monster by name
        Monster result = collection.searchMonster("Dragon");

        // Display result if found
        if (result != null) {
            System.out.println("Found: " + result);
        } else {
            System.out.println("Monster not found.");
        }
    }
}