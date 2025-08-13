package Prosjekt;

import java.util.List;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterApp extends Application {
    private CharacterManager characterManager;

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Initialiserer character manager og validator
        CharacterValidator validator = new CharacterPointValidator();
        characterManager = new CharacterManager(validator);

        // Laster inn karakterer fra fil
        List<Character> characters = FileHandler.loadCharactersFromFile("heisann.dat");
        characterManager.getCharacters().addAll(characters);

        // Laster inn FXML-fil
        FXMLLoader loader = new FXMLLoader(getClass().getResource("character.fxml"));
        Parent root = loader.load();

        // Setter opp controller for FXML-fil
        CharacterControllerFX controller = loader.getController();
        controller.setCharacterManager(characterManager);

        // Setter opp stage
        primaryStage.setTitle("Character App");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    @Override
    public void stop() throws Exception {
        // Skriver karakterer til fil
        FileHandler.writeCharactersToFile(characterManager.getCharacters(),
                "heisann.dat");
    }

    public static void main(String[] args) {
        launch(args);
    }
}