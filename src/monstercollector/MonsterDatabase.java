package monstercollector;

import java.util.HashMap;

/*
Patricia
Stores monsters using a HashMap.
Allows fast lookup by monster name.
*/

public class MonsterDatabase {

    // HashMap stores monster name and monster object
    private HashMap<String, Monster> monsters;

    // Create an empty database
    public MonsterDatabase() {
        monsters = new HashMap<>();
    }

    // Add a monster to the database
    public void addMonster(Monster monster) {
        monsters.put(monster.getName(), monster);
    }

    // Find a monster by name
    public Monster findMonster(String name) {
        return monsters.get(name);
    }
}