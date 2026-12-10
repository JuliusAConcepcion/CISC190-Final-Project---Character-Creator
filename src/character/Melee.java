package character;

public class Melee extends GameCharacter {
    int hBoost = 8;
    int sdBoost = 8;
    String startWeap = "Sword";

    public Melee() {
        role = "Melee";
        health += hBoost;
        speed += sdBoost;

    }

}
