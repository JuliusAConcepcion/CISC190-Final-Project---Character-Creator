
package sys;

import character.GameCharacter;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SaveCharacter {

    public static File saveImage(BufferedImage characterImage, String characterName) throws IOException {

        // Create saves folder
        File savesFolder = new File("saves");

        String name = characterName.trim().replaceAll("[\\\\/:*?\"<>|]", "_");

        File outputFile = new File(savesFolder, name + ".png");

        ImageIO.write(characterImage, "png", outputFile);

        return outputFile;
    }
    public static String[] getSavedCharacters() {
        File folder = new File("saves");

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".png"));

        if (files == null) return new String[0];

        String[] names = new String[files.length];

        for (int i = 0; i < files.length; i++) {
            names[i] = files[i].getName().replace(".png", "");
        }

        return names;
    }

    public static void saveStats(String characterName, GameCharacter character) throws IOException {

        File savesFolder = new File("saves");

        String name = characterName.trim().replaceAll("[\\\\/:*?\"<>|]", "_");

        FileWriter writer = new FileWriter("saves/" + name + ".txt");

        writer.write("Dmg: " + character.dmg + "\n");
        writer.write("Health: " + character.health + "\n");
        writer.write("Stamina: " + character.stamina + "\n");
        writer.write("Mana: " + character.mana + "\n");
        writer.write("Speed: " + character.speed + "\n");
        writer.write("Bonus Points: " + character.extraPoints + "\n");

        writer.close();
    }


}
