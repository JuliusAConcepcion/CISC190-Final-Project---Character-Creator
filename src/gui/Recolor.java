
package gui;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Recolor {

    public static BufferedImage changeSkinColor(
            BufferedImage original,
            Color skinColor) {

        BufferedImage result = new BufferedImage(
                original.getWidth(),
                original.getHeight(),
                BufferedImage.TYPE_INT_ARGB
        );

        float[] targetHSB = Color.RGBtoHSB(
                skinColor.getRed(),
                skinColor.getGreen(),
                skinColor.getBlue(),
                null
        );

        for (int x = 0; x < original.getWidth(); x++) {
            for (int y = 0; y < original.getHeight(); y++) {

                int pixel = original.getRGB(x, y);
                Color originalColor = new Color(pixel, true);

                if (originalColor.getAlpha() == 0) {
                    result.setRGB(x, y, pixel);
                    continue;
                }

                float[] originalHSB = Color.RGBtoHSB(
                        originalColor.getRed(),
                        originalColor.getGreen(),
                        originalColor.getBlue(),
                        null
                );

                // Preserve original shading
                float shading = originalHSB[2];

                // Keep dark colors visible
                float brightness = targetHSB[2] *
                        (0.55f + shading * 0.45f);

                int newRGB = Color.HSBtoRGB(
                        targetHSB[0],
                        targetHSB[1],
                        brightness
                );

                int alpha = originalColor.getAlpha();

                int finalPixel = (alpha << 24) |
                        (newRGB & 0x00FFFFFF);

                result.setRGB(x, y, finalPixel);
            }
        }

        return result;
    }
}
