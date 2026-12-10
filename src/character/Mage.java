package character;

public class Mage extends GameCharacter {
    int mBoost = 8;
    int dBoost = 3;
    String startWep = "Staff";

    public Mage() {
        role = "Mage";
        mana += mBoost;
        dmg += dBoost;

    }
}
