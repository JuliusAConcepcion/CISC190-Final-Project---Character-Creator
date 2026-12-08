
package sys;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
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
        File[] files = folder.listFiles();

        if (files == null) return new String[0];

        String[] names = new String[files.length];

        for (int i = 0; i < files.length; i++) {
            names[i] = files[i].getName().replace(".png", "");
        }

        return names;
    }
}
