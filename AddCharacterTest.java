package exampleproject;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import Prosjekt.CharacterManager;
import Prosjekt.CharacterPointValidator;
import Prosjekt.ValidationException;

public class AddCharacterTest {
    @Test
    public void testAddCharacter() throws ValidationException {
        CharacterManager characterManager = new CharacterManager(new CharacterPointValidator());
        Character character = new Character("Test Character", 5, 5, 5, 5, 5, 5, 5, 5);

        int initialSize = characterManager.getCharacters().size();
        characterManager.addCharacter(character);
        int finalSize = characterManager.getCharacters().size();

        assertEquals(initialSize + 1, finalSize);
    }

}
