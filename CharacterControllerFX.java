package Prosjekt;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CharacterControllerFX {
    private CharacterManager characterManager;
    @FXML
    private TableView<Character> tableView; // definerer Tableview

    @FXML
    private TableColumn<Character, String> nameColumn; // definerer de ulike kolonnene i fxml fil formatet
    @FXML
    private TableColumn<Character, Integer> levelColumn;
    @FXML
    private TableColumn<Character, Integer> armorColumn;
    @FXML
    private TableColumn<Character, Integer> hitpointsColumn;
    @FXML
    private TableColumn<Character, Integer> strengthColumn;
    @FXML
    private TableColumn<Character, Integer> intelligenceColumn;
    @FXML
    private TableColumn<Character, Integer> speedColumn;
    @FXML
    private TableColumn<Character, Integer> enduranceColumn;
    @FXML
    private TableColumn<Character, Integer> charismaColumn;

    @FXML
    private TextField nameField; // definerer de ulike tekstfeltene i scenebuilder hvor jeg kan skrive inn tekst
    @FXML
    private TextField levelField;
    @FXML
    private TextField armorField;
    @FXML
    private TextField hitpointsField;
    @FXML
    private TextField strengthField;
    @FXML
    private TextField intelligenceField;
    @FXML
    private TextField speedField;
    @FXML
    private TextField enduranceField;
    @FXML
    private TextField charismaField;

    @FXML
    private Button addButton; // Definerer knappene jeg kan trykke på, hvor disse utløser forskjellige
                              // handlinger
    @FXML
    private Button removeButton;
    @FXML
    private Button updateButton;
    @FXML
    private Button saveButton;
    @FXML
    private Button loadButton;

    public void setCharacterManager(CharacterManager characterManager) {
        this.characterManager = characterManager;
        populateTable();
    }

    public CharacterManager getCharacterManager() {
        return characterManager;
    }

    @FXML
    private void initialize() {
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        levelColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getLevel()));
        armorColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getArmor()));
        hitpointsColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getHitpoints()));
        strengthColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getStrength()));
        intelligenceColumn
                .setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getIntelligence()));
        speedColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getSpeed()));
        enduranceColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEndurance()));
        charismaColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCharisma()));

    }

    private void populateTable() {
        ObservableList<Character> characterList = FXCollections.observableArrayList(characterManager.getCharacters());
        tableView.setItems(characterList);
    }

    @FXML
    private void addCharacter() {
        String name = nameField.getText();
        int level = Integer.parseInt(levelField.getText());
        int armor = Integer.parseInt(armorField.getText());
        int hitpoints = Integer.parseInt(hitpointsField.getText());
        int strength = Integer.parseInt(strengthField.getText());
        int intelligence = Integer.parseInt(intelligenceField.getText());
        int speed = Integer.parseInt(speedField.getText());
        int endurance = Integer.parseInt(enduranceField.getText());
        int charisma = Integer.parseInt(charismaField.getText());

        Character character = new Character(name, strength, speed, endurance, intelligence, charisma, level, armor,
                hitpoints);
        try {
            characterManager.addCharacter(character);
            populateTable(); // Oppdater tabellen for å vise den nye karakteren
        } catch (ValidationException e) {
            System.err.println("Error adding character: " + e.getMessage());
        }
    }

    @FXML
    private void removeCharacter() {
        Character selectedCharacter = tableView.getSelectionModel().getSelectedItem();
        if (selectedCharacter != null) {
            characterManager.removeCharacter(selectedCharacter);
            populateTable(); // oppdaterer tabellen etter fjerning
        }
    }

    @FXML
    private void updateCharacter() {
        Character selectedCharacter = tableView.getSelectionModel().getSelectedItem();
        if (selectedCharacter != null) {
            try {
                String newName = nameField.getText();
                int newLevel = Integer.parseInt(levelField.getText());
                int newArmor = Integer.parseInt(armorField.getText());
                int newHitpoints = Integer.parseInt(hitpointsField.getText());
                int newStrength = Integer.parseInt(strengthField.getText());
                int newIntelligence = Integer.parseInt(intelligenceField.getText());
                int newSpeed = Integer.parseInt(speedField.getText());
                int newEndurance = Integer.parseInt(enduranceField.getText());
                int newCharisma = Integer.parseInt(charismaField.getText());

                selectedCharacter.setName(newName);
                selectedCharacter.setLevel(newLevel);
                selectedCharacter.setArmor(newArmor);
                selectedCharacter.setHitpoints(newHitpoints);
                selectedCharacter.setStrength(newStrength);
                selectedCharacter.setIntelligence(newIntelligence);
                selectedCharacter.setSpeed(newSpeed);
                selectedCharacter.setEndurance(newEndurance);
                selectedCharacter.setCharisma(newCharisma);

                tableView.refresh(); // Oppdaterer raden som er endret i tabellen
            } catch (NumberFormatException e) {
                System.err.println("Error updating character: " + e.getMessage());

            }
        }

    }
}