package sys;

import gui.CreateCharacter;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class SaveCharacter {

    public static File saveImage(BufferedImage characterImage, String characterName) throws IOException {

        // Create saves folder
        File savesFolder = new File("saves");

        characterName = CreateCharacter.getCurrentName();

        File outputFile = new File(savesFolder, characterName + ".png");

        ImageIO.write(characterImage, "png", outputFile);

        return outputFile;

    }
}
