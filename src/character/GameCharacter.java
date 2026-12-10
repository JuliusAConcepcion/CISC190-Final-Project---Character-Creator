package character;

public class GameCharacter {

    String role;
    public int dmg;
    public int health;
    public int stamina;
    public int mana;
    public int speed;
    public int extraPoints;

    public GameCharacter(){

        role = "N/A";
        health = 5;
        stamina = 5;
        dmg = 5;
        mana = 5;
        speed = 5;
        extraPoints = 10;

    }
    public boolean addPoint(String stat) {

        if (extraPoints <= 0) {
            return false;
        }

        switch (stat.toLowerCase()) {
            case "damage":
                dmg++;
                break;
            case "health":
                health++;
                break;
            case "stamina":
                stamina++;
                break;
            case "mana":
                mana++;
                break;
            case "speed":
                speed++;
                break;
            default:
                return false;
        }

        extraPoints--;
        return true;
    }

}
