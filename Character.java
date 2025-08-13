package Prosjekt;

public class Character {
    private String name;
    private int strength;
    private int speed;
    private int endurance;
    private int intelligence;
    private int charisma;
    private int level;
    private int armor;
    private int hitpoints;

    public Character(String name, int strength, int speed, int endurance, int intelligence, int charisma, int level,
            int armor, int hitpoints) {
        this.name = name;
        this.strength = strength;
        this.speed = speed;
        this.endurance = endurance;
        this.intelligence = intelligence;
        this.charisma = charisma;
        this.level = level;
        this.armor = armor;
        this.hitpoints = hitpoints;
    }

    // Getters og setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getEndurance() {
        return endurance;
    }

    public void setEndurance(int endurance) {
        this.endurance = endurance;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public int getCharisma() {
        return charisma;
    }

    public void setCharisma(int charisma) {
        this.charisma = charisma;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getHitpoints() {
        return hitpoints;
    }

    public void setHitpoints(int hitpoints) {
        this.hitpoints = hitpoints;
    }

    @Override
    public String toString() {
        return name;
    }
}
