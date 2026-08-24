package creational.prototype.characterprototype;

import java.util.ArrayList;

public class MAGE implements Character {
    private String name;
    private int health;
    private int mana;
    private int level;
    private ArrayList<String> abilities;
    private ArrayList<String> equipment;

    public MAGE(String name, int health, int mana, int level, ArrayList<String> abilities, ArrayList<String> equipment) {
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.level = level;
        this.abilities = new ArrayList<String>(abilities);
        this.equipment = new ArrayList<String>(equipment);
    }

    public void SetName(String name){
        this.name = name;
    }
    public void SetHealth(int health){
        this.health = health;
    }
    public void SetMana(int mana){
        this.mana = mana;
    }

    public void SetLevel(int level){
        this.level = level;
    }

    public void SetAbilities(ArrayList<String> abilities){
        this.abilities = abilities;
    }

    public void SetEquipment(ArrayList<String> equipment){
        this.equipment = equipment;
    }


    @Override
    public MAGE clone() {
        return new MAGE(this.name,this.health,this.mana,this.level,this.abilities,this.equipment);
    }
}
