package Prosjekt;

import java.util.HashMap;
import java.util.Map;

public class CharacterPointValidator implements CharacterValidator {
    private static final int MIN_ATTRIBUTE_VALUE = 1;
    private static final int MAX_ATTRIBUTE_VALUE = 10;

    @Override
    public void validate(Character character) throws ValidationException {
        Map<String, Integer> attributes = new HashMap<>();
        attributes.put("Strength", character.getStrength());
        attributes.put("Speed", character.getSpeed());
        attributes.put("Endurance", character.getEndurance());
        attributes.put("Intelligence", character.getIntelligence());
        attributes.put("Charisma", character.getCharisma());
        attributes.put("Hitpoints", character.getHitpoints());
        attributes.put("Level", character.getLevel());
        attributes.put("Armor", character.getArmor());

        for (Map.Entry<String, Integer> entry : attributes.entrySet()) {
            String attribute = entry.getKey();
            int value = entry.getValue();
            if (value < MIN_ATTRIBUTE_VALUE || value > MAX_ATTRIBUTE_VALUE) {
                throw new ValidationException(
                        attribute + " must be between " + MIN_ATTRIBUTE_VALUE + " and " + MAX_ATTRIBUTE_VALUE + ".");
            }
        }
    }
}

// her velger jeg å bruke Hashmap og attributter for å
// iterere gjennom parametrene til karakteren istendenfor å
// gjenta
// if -setninger. Dette effektiviserer koden.