import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import Prosjekt.CharacterManager;
import Prosjekt.CharacterPointValidator;
import Prosjekt.ValidationException;

public class UpdateCharacterTest {
    @Test
    public void testUpdateCharacter() throws ValidationException {
        CharacterManager characterManager = new CharacterManager(new CharacterPointValidator());
        Character character = new Character("Test Character", 5, 5, 5, 5, 5, 5, 5, 5);
        characterManager.addCharacter(character);

        Character updatedCharacter = new Character("Updated Character", 6, 6, 6, 6, 6, 6, 6, 6);
        characterManager.updateCharacter(updatedCharacter);

        assertTrue(characterManager.getCharacters().contains(updatedCharacter));
    }

}
