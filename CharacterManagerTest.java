
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Prosjekt.CharacterManager;
import Prosjekt.CharacterPointValidator;
import Prosjekt.CharacterValidator;
import Prosjekt.ValidationException;

import static org.junit.jupiter.api.Assertions.*;

public class CharacterManagerTest {
    private CharacterManager manager;
    private CharacterValidator validator;

    @BeforeEach
    public void setup() {
        validator = new CharacterPointValidator();
        manager = new CharacterManager(validator);
    }

    @Test
    public void testAddValidCharacter() throws ValidationException {
        Character validCharacter = new Character("Valid Character", 5, 5, 5, 5, 5, 1, 1, 1);
        manager.addCharacter(validCharacter);
        assertTrue(manager.getCharacters().contains(validCharacter));
    }

    @Test
    public void testAddInvalidCharacter() {
        Character invalidCharacter = new Character("Invalid Character", 0, 0, 0, 0, 0, 0, 0, 0);
        assertThrows(ValidationException.class, () -> manager.addCharacter(invalidCharacter));
    }

    @Test
    public void testRemoveCharacter() throws ValidationException {
        Character validCharacter = new Character("Valid Character", 5, 5, 5, 5, 5, 1, 1, 1);
        manager.addCharacter(validCharacter);
        manager.removeCharacter(validCharacter);
        assertFalse(manager.getCharacters().contains(validCharacter));
    }

    @Test
    public void testUpdateCharacter() throws ValidationException {
        Character validCharacter = new Character("Valid Character", 5, 5, 5, 5, 5, 1, 1, 1);
        manager.addCharacter(validCharacter);
        validCharacter.setName("Updated Name");
        manager.updateCharacter(validCharacter);
        assertTrue(manager.getCharacters().contains(validCharacter));
    }

    @Test
    public void testUpdateInvalidCharacter() throws ValidationException {
        Character validCharacter = new Character("Valid Character", 5, 5, 5, 5, 5, 1, 1, 1);
        manager.addCharacter(validCharacter);
        validCharacter.setStrength(0);
        assertThrows(ValidationException.class, () -> manager.updateCharacter(validCharacter));
    }
}
    
}
