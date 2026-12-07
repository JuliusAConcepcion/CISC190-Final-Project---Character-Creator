package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class HairChanger extends JPanel{
    private BufferedImage currentHair;
    private JFrame frame;
    public HairChanger(JFrame frame) throws IOException, FontFormatException {

        this.frame = frame;
        setLayout(null);
        setOpaque(false);

        int frameW = 1200;
        int frameH = 800;

        int midFrameW = frameW / 2;
        int midFrameH = frameH / 2;

        //Font Import
        Font Silkscreen = Font.createFont(
                Font.TRUETYPE_FONT,
                new File("fonts/Silkscreen-bold.ttf")
        ).deriveFont(30f);

        ImageIcon[] hairs = {
                new ImageIcon("pics/hair/NoHair.png"),
                new ImageIcon("pics/hair/BuzzedHair.png"),
                new ImageIcon("pics/hair/LongHair.png"),
                new ImageIcon("pics/hair/MowhawkHair.png"),
                new ImageIcon("pics/hair/PotentialHair.png"),
                new ImageIcon("pics/hair/TiedUpHair.png"),
                new ImageIcon("pics/hair/VegetaHair.png"),
        };

        int[] selectedHair = {0};

        ImageIcon h = hairs[selectedHair[0]];
        currentHair = loadHair(selectedHair[0]);
//        BufferedImage h = ImageIO.read(new File("pics/Body.png"));
//        BufferedImage bdColor = changeSkinColor(h, hairs[selectedHair[0]]);
        int hairW = 39;
        int hairH = 61;
        Image hScale = h.getImage().getScaledInstance(hairW * 15, hairH * 15, Image.SCALE_SMOOTH);
        ImageIcon hScaled = new ImageIcon(hScale);
        JLabel hair = new JLabel(hScaled);
        hair.setBounds((frameW / 2) - ((hairW * 15) / 2) + 5, (frameH / 2) - ((hairH * 15) / 2), hairW * 15, hairH * 15);

        //Left Arrow
        JButton hLeftArrow = new JButton("<");
        hLeftArrow.setFont(Silkscreen);
        hLeftArrow.setForeground(Color.WHITE);
        {
            hLeftArrow.setBorderPainted(false);      // Removes the border
            hLeftArrow.setContentAreaFilled(false);  // Removes the grey background fill
            hLeftArrow.setFocusPainted(false);       // Removes the focus ring when clicked
            hLeftArrow.setOpaque(false);             // Makes the button background transparent
        }
        hLeftArrow.setBounds((frameW / 2) - 300, (frameH / 2) - 250, 100, 100);

        hLeftArrow.addActionListener(raClicked -> {
            hLeftArrow.setForeground(Color.gray);
            hLeftArrow.setBounds((frameW / 2) - 300, ((frameH / 2) + 5) - 250, 100, 100);

            Timer pressDelay = new Timer(150, pressWait -> {

                hLeftArrow.setForeground(Color.white);
                hLeftArrow.setBounds((frameW / 2) - 300, (frameH / 2) - 250, 100, 100);

                Timer returnDelay = new Timer(100, returnWait -> {
                    selectedHair[0]--;

                    // Loop to the last color
                    if (selectedHair[0] < 0) {
                        selectedHair[0] = hairs.length - 1;
                    }
//                    BufferedImage newBd = changeSkinColor(h, hairs[selectedHair[0]]);
                    currentHair = loadHair(selectedHair[0]);

                    Image scaledHair = hairs[selectedHair[0]].getImage().getScaledInstance(hairW * 15, hairH * 15, Image.SCALE_SMOOTH);

                    hair.setIcon(new ImageIcon(scaledHair));
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();

            });
            pressDelay.setRepeats(false);
            pressDelay.start();

        });
        //Right Arrow
        JButton hRightArrow = new JButton(">");
        hRightArrow.setFont(Silkscreen);
        hRightArrow.setForeground(Color.WHITE);
        {
            hRightArrow.setBorderPainted(false);      // Removes the border
            hRightArrow.setContentAreaFilled(false);  // Removes the grey background fill
            hRightArrow.setFocusPainted(false);       // Removes the focus ring when clicked
            hRightArrow.setOpaque(false);             // Makes the button background transparent
        }
        hRightArrow.setBounds((frameW / 2) + 200, (frameH / 2)- 250, 100, 100);

        hRightArrow.addActionListener(raClicked ->
           {
            hRightArrow.setForeground(Color.gray);
            hRightArrow.setBounds((frameW / 2) + 200, ((frameH / 2) + 5)- 250, 100, 100);

            Timer pressDelay = new Timer(150, pressWait -> {

                hRightArrow.setForeground(Color.white);

                hRightArrow.setBounds((frameW / 2) + 200, (frameH / 2)- 250, 100, 100);

                Timer returnDelay = new Timer(100, returnWait -> {
                    selectedHair[0]++;

                    // Loop to the last color
                    if (selectedHair[0] >= hairs.length) {
                        selectedHair[0] = 0;
                    }
//                    BufferedImage newBd = changeSkinColor(h, hairs[selectedHair[0]]);
                    currentHair = loadHair(selectedHair[0]);

                    Image scaledHair = hairs[selectedHair[0]].getImage().getScaledInstance(hairW * 15, hairH * 15, Image.SCALE_SMOOTH);

                    hair.setIcon(new ImageIcon(scaledHair));
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();

            });
            pressDelay.setRepeats(false);
            pressDelay.start();

        });

        // Add Components
        this.add(hair);
        this.add(hLeftArrow);
        this.add(hRightArrow);

    }
    private BufferedImage loadHair(int index) {
        try {
            return ImageIO.read(new File(
                    "pics/hair/" + new String[]{
                            "NoHair.png",
                            "BuzzedHair.png",
                            "LongHair.png",
                            "MowhawkHair.png",
                            "PotentialHair.png",
                            "TiedUpHair.png",
                            "VegetaHair.png"
                    }[index]
            ));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public BufferedImage getCurrentHair() {
        return currentHair;
    }
}
