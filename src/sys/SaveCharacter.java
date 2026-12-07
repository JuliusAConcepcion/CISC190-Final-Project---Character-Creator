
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
}
