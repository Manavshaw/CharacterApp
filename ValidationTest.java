
import org.junit.jupiter.api.Test;

import Prosjekt.CharacterManager;
import Prosjekt.CharacterPointValidator;
import Prosjekt.ValidationException;

public class ValidationTest {
    @Test(expected = ValidationException.class)
    public void testAddCharacterValidationException() throws ValidationException {
        CharacterManager characterManager = new CharacterManager(new CharacterPointValidator());
        Character invalidCharacter = new Character("Invalid Character", 11, 0, 0, 0, 0, 0, 0, 0);

        characterManager.addCharacter(invalidCharacter);
    }

}
