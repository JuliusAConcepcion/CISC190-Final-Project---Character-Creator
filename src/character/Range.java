package character;

public class Range extends GameCharacter {
    int dBoost = 8;
    int sBoost = 5;
    String startWeap = "Bow";

    public Range() {
        role = "Range";
        dmg += dBoost;
        stamina += sBoost;

    }
}
