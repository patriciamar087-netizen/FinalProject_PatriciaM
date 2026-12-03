package monstercollector;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/*
Author: Patricia

Description:
Loads monsters from a CSV file.
*/

public class SaveManager {

    // Load monsters from CSV file
    public ArrayList<Monster> loadMonsters(String fileName) {

        ArrayList<Monster> monsters = new ArrayList<>();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(fileName));

            // Skip header row
            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                int health = Integer.parseInt(data[1]);
                int attack = Integer.parseInt(data[2]);
                int level = Integer.parseInt(data[3]);
                String rarity = data[4];

                monsters.add(
                        new Monster(
                                name,
                                health,
                                attack,
                                level,
                                rarity));
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }

        return monsters;
    }
}