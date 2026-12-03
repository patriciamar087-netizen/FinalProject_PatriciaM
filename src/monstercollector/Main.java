package monstercollector;

/*
Author: Patricia

Description:
Starts the Monster Collector Adventure game.
*/

public class Main {

    public static void main(String[] args) {

        // Load monsters from CSV file
        SaveManager saveManager = new SaveManager();

        System.out.println("Loading monsters from CSV...\n");

        for (Monster monster : saveManager.loadMonsters("monsters.csv")) {
            System.out.println(monster);
        }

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
        System.out.println("\nPlayer: " + player.getName());
        System.out.println("Level: " + player.getLevel());

        System.out.println("\nMonster Collection:");

        // Display player's monsters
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

        // Create game map
        GameMap gameMap = new GameMap();

        // Add monster encounters
        gameMap.addEncounter(dragon);
        gameMap.addEncounter(slime);
        gameMap.addEncounter(phoenix);

        System.out.println("\nExploring the world...");

        // Process encounters in queue order
        while (gameMap.hasEncounters()) {

            Monster wildMonster = gameMap.nextEncounter();

            System.out.println("Encountered: "
                    + wildMonster.getName());
        }

        // Create monster database
        MonsterDatabase database = new MonsterDatabase();

        // Add monsters to database
        database.addMonster(dragon);
        database.addMonster(slime);
        database.addMonster(phoenix);

        System.out.println("\nSearching HashMap Database...");

        Monster databaseMonster = database.findMonster("Phoenix");

        if (databaseMonster != null) {
            System.out.println("Found: " + databaseMonster);
        }

        // Create battle history
        BattleHistory history = new BattleHistory();

        // Add battle records
        history.addBattle("Dragon defeated Slime");
        history.addBattle("Phoenix defeated Goblin");
        history.addBattle("Dragon defeated Wolf");

        // Display battle history
        history.displayHistory();
    }
}