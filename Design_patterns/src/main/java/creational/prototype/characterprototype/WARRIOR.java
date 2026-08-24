package creational.prototype.characterprototype;

import creational.prototype.notificationservice.NotifyClonable;
import lombok.AllArgsConstructor;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


//I Should check for naming convention
//It should a small s in Setter s.......
public class WARRIOR implements Character {

    private String name;
    private int health;
    private int mana;
    private int level;
    private ArrayList<String> abilities;
    private ArrayList<String> equipment;

    public WARRIOR(String name, int health, int mana, int level, ArrayList<String> abilities, ArrayList<String> equipment) {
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
        this.abilities = new ArrayList<>(abilities);;
    }

    public void SetEquipment(ArrayList<String> equipment){
        this.equipment = new ArrayList<>(equipment);
    }


    @Override
    public WARRIOR clone() {
        return new WARRIOR(this.name,this.health,this.mana,this.level,this.abilities,this.equipment);
    }
}
