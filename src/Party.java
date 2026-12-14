import java.lang.reflect.Array;
import java.util.ArrayList;

public class Party {

    private ArrayList<Hero> heroes = new ArrayList<>();
    private ArrayList<Merchant> merchants = new ArrayList<>();

    public Party(ArrayList<Hero> heroes, ArrayList<Merchant> merchants) {
        this.heroes = heroes;
        this.merchants = merchants;
    }

    public String getWarriors() {

        String end = "";

        for (Hero hero : heroes) {
            if (hero.getHeroClass().equalsIgnoreCase("Warrior")) {
                end += hero.toString() + "\n";
            }
        }

        return end;

    }

    public String getMages() {

        String end = "";

        for (int i = 0; i < heroes.size(); i++) {
            if (heroes.get(i).getHeroClass().equalsIgnoreCase("Mage")) {
                end += heroes.get(i).toString() + "\n";
            }
        }

        return end;

    }

    public int totalAttack(int power) {

        int totalPower = 0;

        for (Hero hero : heroes) {
            totalPower += hero.attack(power);
        }

        return totalPower;

    }

    public String useSpecials() {

        String end = "";

        for (int i = 0; i < heroes.size(); i++) {
            end += heroes.get(i).useSpecial() + "\n";
        }

        return end;
    }

    @Override
    public String toString() {

        String heroList = "";
        String merchantList = "";

        for (int i = 0; i < heroes.size(); i++) {
            heroList += heroes.get(i).toString() + "\n";
        }

        for (int i = 0; i < merchants.size(); i++) {
            merchantList += merchants.get(i).toString() + "\n";
        }

        return "HEROES" + "\n" + heroList + "\n" + "MERCHANTS" + "\n" + merchantList;

    }
}
