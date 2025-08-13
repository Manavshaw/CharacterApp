package Prosjekt;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class FileHandler {

    public static List<Character> loadCharactersFromFile(String filePath) {
        List<Character> characters = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] characterData = line.split(",");
                String name = characterData[0];
                int strength = Integer.parseInt(characterData[1]);
                int speed = Integer.parseInt(characterData[2]);
                int endurance = Integer.parseInt(characterData[3]);
                int intelligence = Integer.parseInt(characterData[4]);
                int charisma = Integer.parseInt(characterData[5]);
                int level = Integer.parseInt(characterData[6]);
                int armor = Integer.parseInt(characterData[7]);
                int hitpoints = Integer.parseInt(characterData[8]);

                Character character = new Character(name, strength, speed, endurance, intelligence, charisma, level,
                        armor, hitpoints);
                characters.add(character);
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return characters;
    }

    public static void writeCharactersToFile(List<Character> characters, String filePath) {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(filePath))) {

            for (Character character : characters) {
                writer.write(character.getName() + "," + character.getStrength() + "," + character.getSpeed() + ","
                        + character.getEndurance()
                        + "," + character.getIntelligence() + "," + character.getCharisma() + "," + character.getLevel()
                        + "," + character.getArmor() + "," + character.getHitpoints());
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }
}