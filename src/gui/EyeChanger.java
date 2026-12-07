package gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class EyeChanger extends JPanel{
    private BufferedImage currentEyes;
    private JFrame frame;
    public EyeChanger(JFrame frame) throws IOException, FontFormatException {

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

        ImageIcon[] eyes = {
                new ImageIcon("pics/eyes/NoEyes.png"),
                new ImageIcon("pics/eyes/AngryEyes.png"),
                new ImageIcon("pics/eyes/HappyEyes.png"),
                new ImageIcon("pics/eyes/LazyEyes.png"),
                new ImageIcon("pics/eyes/SurprisedEyes.png"),
                new ImageIcon("pics/eyes/WorriedEyes.png"),
        };

        int[] selectedEyes = {0};

        ImageIcon e = eyes[selectedEyes[0]];
//        BufferedImage h = ImageIO.read(new File("pics/Body.png"));
//        BufferedImage bdColor = changeSkinColor(h, hairs[selectedHair[0]]);
        int eyeW = 39;
        int eyeH = 61;
        Image eScale = e.getImage().getScaledInstance(eyeW * 15, eyeH * 15, Image.SCALE_SMOOTH);
        currentEyes = loadEyes(selectedEyes[0]);
        ImageIcon eScaled = new ImageIcon(eScale);
        JLabel eye = new JLabel(eScaled);
        eye.setBounds((frameW / 2) - ((eyeW * 15) / 2) + 5, (frameH / 2) - ((eyeH * 15) / 2), eyeW * 15, eyeH * 15);

        //Left Arrow
        JButton eLeftArrow = new JButton("<");
        eLeftArrow.setFont(Silkscreen);
        eLeftArrow.setForeground(Color.WHITE);
        {
            eLeftArrow.setBorderPainted(false);      // Removes the border
            eLeftArrow.setContentAreaFilled(false);  // Removes the grey background fill
            eLeftArrow.setFocusPainted(false);       // Removes the focus ring when clicked
            eLeftArrow.setOpaque(false);             // Makes the button background transparent
        }
        eLeftArrow.setBounds((frameW / 2) - 300, (frameH / 2) - 150, 100, 100);

        eLeftArrow.addActionListener(raClicked -> {
            eLeftArrow.setForeground(Color.gray);
            eLeftArrow.setBounds((frameW / 2) - 300, ((frameH / 2) + 5) - 150, 100, 100);

            Timer pressDelay = new Timer(150, pressWait -> {

                eLeftArrow.setForeground(Color.white);
                eLeftArrow.setBounds((frameW / 2) - 300, (frameH / 2) - 150, 100, 100);

                Timer returnDelay = new Timer(100, returnWait -> {
                    selectedEyes[0]--;

                    // Loop to the last color
                    if (selectedEyes[0] < 0) {
                        selectedEyes[0] = eyes.length - 1;
                    }
                    currentEyes = loadEyes(selectedEyes[0]);
//                    BufferedImage newBd = changeSkinColor(h, hairs[selectedHair[0]]);

                    Image scaledHair = eyes[selectedEyes[0]].getImage().getScaledInstance(eyeW * 15, eyeH * 15, Image.SCALE_SMOOTH);

                    eye.setIcon(new ImageIcon(scaledHair));
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();

            });
            pressDelay.setRepeats(false);
            pressDelay.start();

        });
        //Right Arrow
        JButton eRightArrow = new JButton(">");
        eRightArrow.setFont(Silkscreen);
        eRightArrow.setForeground(Color.WHITE);
        {
            eRightArrow.setBorderPainted(false);      // Removes the border
            eRightArrow.setContentAreaFilled(false);  // Removes the grey background fill
            eRightArrow.setFocusPainted(false);       // Removes the focus ring when clicked
            eRightArrow.setOpaque(false);             // Makes the button background transparent
        }
        eRightArrow.setBounds((frameW / 2) + 200, (frameH / 2)- 150, 100, 100);

        eRightArrow.addActionListener(raClicked ->
           {
            eRightArrow.setForeground(Color.gray);
            eRightArrow.setBounds((frameW / 2) + 200, ((frameH / 2) + 5)- 150, 100, 100);

            Timer pressDelay = new Timer(150, pressWait -> {

                eRightArrow.setForeground(Color.white);

                eRightArrow.setBounds((frameW / 2) + 200, (frameH / 2)- 150, 100, 100);

                Timer returnDelay = new Timer(100, returnWait -> {
                    selectedEyes[0]++;

                    // Loop to the last color
                    if (selectedEyes[0] >= eyes.length) {
                        selectedEyes[0] = 0;
                    }
                    currentEyes = loadEyes(selectedEyes[0]);
//                    BufferedImage newBd = changeSkinColor(h, hairs[selectedHair[0]]);

                    Image scaledHair = eyes[selectedEyes[0]].getImage().getScaledInstance(eyeW * 15, eyeH * 15, Image.SCALE_SMOOTH);

                    eye.setIcon(new ImageIcon(scaledHair));
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();

            });
            pressDelay.setRepeats(false);
            pressDelay.start();

        });

        // Add Components
        this.add(eye);
        this.add(eLeftArrow);
        this.add(eRightArrow);

    }
    private BufferedImage loadEyes(int index) {
        try {
            return ImageIO.read(new File(
                    "pics/eyes/" + new String[]{
                            "NoEyes.png",
                            "AngryEyes.png",
                            "HappyEyes.png",
                            "LazyEyes.png",
                            "SurprisedEyes.png",
                            "WorriedEyes.png"
                    }[index]
            ));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public BufferedImage getCurrentEyes() {
        return currentEyes;
    }
}
