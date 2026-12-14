import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Merchant mira = new Merchant("Mira", 4, "Health Potions");
        Merchant grub = new Merchant("Grub", -2, "Rusty Keys");
        Hero aria = new Hero("Aria", 5, "Warrior", 1);
        Hero zed = new Hero("Zed", 3, "Mage", 2);
        Hero bo = new Hero("Bo", 2, "Ninja", 3);
        Champion kai = new Champion("Kai", 9, "Mage", 4, "Meteor Storm");
        Champion rook = new Champion("Rook", 8, "Paladin", 5, "Shield Slam");

        ArrayList<GameCharacter> everyone =
                new ArrayList<GameCharacter>();
        everyone.add(mira);
        everyone.add(aria);
        everyone.add(kai);
        for (GameCharacter c : everyone) {
            System.out.println(c.getName()
                    + " the " + c.getRole()
                    + " attacks for "
                    + c.attack(5));
        }


    }
}
