package creational.prototype.characterprototype;


import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Create prototype data
        ArrayList<String> warriorAbilities = new ArrayList<>();
        warriorAbilities.add("Slash");
        warriorAbilities.add("Shield Bash");

        ArrayList<String> warriorEquipment = new ArrayList<>();
        warriorEquipment.add("Sword");
        warriorEquipment.add("Armor");

        // Create prototype
        WARRIOR warriorPrototype = new WARRIOR(
                "Warrior",
                200,
                50,
                1,
                warriorAbilities,
                warriorEquipment
        );

        // Create registry
        CharacterRegistry registry = new CharacterRegistry();

        // Register prototype
        registry.register("warrior",  warriorPrototype);

        // Create two warriors from same prototype
        Character warrior1 = registry.get("warrior");
        Character warrior2 = registry.get("warrior");

        System.out.println("warrior1 == warrior2 : " + (warrior1 == warrior2));

        System.out.println(
                "warrior registered : " +
                        registry.contains("warrior")
        );

        // Remove prototype
        registry.remove("warrior");

        System.out.println(
                "warrior registered after remove : " +
                        registry.contains("warrior")
        );
    }
}