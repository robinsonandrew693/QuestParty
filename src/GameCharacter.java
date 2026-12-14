public class GameCharacter {

    private int level;
    private String name;

    public GameCharacter(String name, int level) {
        if (level < 1) {
            this.level = 1;
        }
        else {
            this.level = level;
        }
        this.name = name;
    }

    public int attack(int power) {
        if (power < 1) {
            return 2;
        }
        if (power > 10) {
            return 10 * 2;
        }
        else {
            return power * 2;
        }
    }

    public String getRole() {
        return "Adventurer";
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public String toString() {
        return getName() + " (Lv " + level + ") - " + getRole();
    }

}
