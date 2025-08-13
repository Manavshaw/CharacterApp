import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import Prosjekt.CharacterManager;
import Prosjekt.CharacterPointValidator;
import Prosjekt.ValidationException;

public class RemoveCharacterTest {
    @Test
    public void testRemoveCharacter() throws ValidationException {
        CharacterManager characterManager = new CharacterManager(new CharacterPointValidator());
        Character character = new Character("Test Character", 5, 5, 5, 5, 5, 5, 5, 5);
        characterManager.addCharacter(character);

        int initialSize = characterManager.getCharacters().size();
        characterManager.removeCharacter(character);
        int finalSize = characterManager.getCharacters().size();

        assertEquals(initialSize - 1, finalSize);
    }

}
