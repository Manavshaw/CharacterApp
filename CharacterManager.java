package Prosjekt;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {
    private List<Character> characters;
    private CharacterValidator validator;

    public CharacterManager(CharacterValidator validator) {
        this.characters = new ArrayList<>();
        this.validator = validator;
    }

    public List<Character> getCharacters() {
        return characters;
    }

    public void addCharacter(Character character) throws ValidationException {
        validator.validate(character);
        characters.add(character);
    }

    public void removeCharacter(Character character) {
        characters.remove(character);
    }

    public void removeCharacter(int index) {
        characters.remove(index);
    }

    public void updateCharacter(Character character) throws ValidationException {
        validator.validate(character);

        int index = characters.indexOf(character);
        if (index >= 0) {
            characters.set(index, character);
        }
    }
}

// public List<Character> getTopCharactersByStat(Comparator<Character>
// comparator, int count) {
// List<Character> sortedCharacters = new ArrayList<>(characters);
// sortedCharacters.sort(comparator);

// if (sortedCharacters.size() < count) {
// count = sortedCharacters.size();
// }

// return sortedCharacters.subList(0, count);
// }

// public double getAverageCharacterStat(Function<Character, Integer>
// statFunction) {
// double sum = 0;
// for (Character character : characters) {
// sum += statFunction.apply(character);
// }
// return sum / characters.size();
// }

// public int getTotalArmor() {
// int totalArmor = 0;
// for (Character character : characters) {
// totalArmor += character.getArmor();
// }
// return totalArmor;
// }
// }
