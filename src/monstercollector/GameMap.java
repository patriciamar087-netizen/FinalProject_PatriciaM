package monstercollector;

import java.util.LinkedList;
import java.util.Queue;

/*
Patricia
Manages monster encounters during exploration.
Uses a queue to store monsters in encounter order.
*/

public class GameMap {

    // Queue of wild monsters
    private Queue<Monster> encounterQueue;

    // Create an empty encounter queue
    public GameMap() {
        encounterQueue = new LinkedList<>();
    }

    // Add a monster encounter
    public void addEncounter(Monster monster) {
        encounterQueue.add(monster);
    }

    // Get the next monster encounter
    public Monster nextEncounter() {
        return encounterQueue.poll();
    }

    // Check if encounters remain
    public boolean hasEncounters() {
        return !encounterQueue.isEmpty();
    }
}