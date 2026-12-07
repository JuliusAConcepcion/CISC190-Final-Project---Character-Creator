package gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static gui.Recolor.changeSkinColor;

public class SkinColorChanger extends JPanel{
    private BufferedImage currentBody;
    private JFrame frame;
    public SkinColorChanger(JFrame frame) throws IOException, FontFormatException {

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

        Color[] skinColors = {
                new Color(255, 255, 255),
                new Color(255, 220, 177),
                new Color(220, 170, 120),
                new Color(150, 100, 65),
                new Color(65, 40, 25),
                new Color(70, 150, 255),
                new Color(230, 65, 65),
                new Color(75, 190, 100),
                new Color(255, 220, 65),
                new Color(155, 90, 220),
                new Color(255, 135, 190),
                new Color(18, 18, 22),
        };

        int[] selectedSkin = {0};

        BufferedImage bd = ImageIO.read(new File("pics/Body.png"));
        BufferedImage bdColor = changeSkinColor(bd, skinColors[selectedSkin[0]]);
        currentBody = bdColor;

        int bodyW = 39;
        int bodyH = 61;
        Image bdScale = bdColor.getScaledInstance(bodyW * 15, bodyH * 15, Image.SCALE_SMOOTH);
        ImageIcon bdScaled = new ImageIcon(bdScale);
        JLabel body = new JLabel(bdScaled);
        body.setBounds((frameW / 2) - ((bodyW * 15) / 2) + 5, (frameH / 2) - ((bodyH * 15) / 2), bodyW * 15, bodyH * 15);

        //Left Arrow
        JButton bdLeftArrow = new JButton("<");
        bdLeftArrow.setFont(Silkscreen);
        bdLeftArrow.setForeground(Color.WHITE);
        {
            bdLeftArrow.setBorderPainted(false);      // Removes the border
            bdLeftArrow.setContentAreaFilled(false);  // Removes the grey background fill
            bdLeftArrow.setFocusPainted(false);       // Removes the focus ring when clicked
            bdLeftArrow.setOpaque(false);             // Makes the button background transparent
        }
        bdLeftArrow.setBounds((frameW / 2) - 300, frameH / 2, 100, 100);

        bdLeftArrow.addActionListener(raClicked -> {
            bdLeftArrow.setForeground(Color.gray);
            bdLeftArrow.setBounds((frameW / 2) - 300, (frameH / 2) + 5, 100, 100);

            Timer pressDelay = new Timer(150, pressWait -> {

                bdLeftArrow.setForeground(Color.white);
                bdLeftArrow.setBounds((frameW / 2) - 300, (frameH / 2), 100, 100);

                Timer returnDelay = new Timer(100, returnWait -> {
                    selectedSkin[0]--;

                    // Loop to the last color
                    if (selectedSkin[0] < 0) {
                        selectedSkin[0] = skinColors.length - 1;
                    }
                    BufferedImage newBd = changeSkinColor(bd, skinColors[selectedSkin[0]]);
                    currentBody = newBd;

                    Image scaledBody = newBd.getScaledInstance(bodyW * 15, bodyH * 15, Image.SCALE_SMOOTH);

                    body.setIcon(new ImageIcon(scaledBody));
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();

            });
            pressDelay.setRepeats(false);
            pressDelay.start();

        });
        //Right Arrow
        JButton bdRightArrow = new JButton(">");
        bdRightArrow.setFont(Silkscreen);
        bdRightArrow.setForeground(Color.WHITE);{
            bdRightArrow.setBorderPainted(false);      // Removes the border
            bdRightArrow.setContentAreaFilled(false);  // Removes the grey background fill
            bdRightArrow.setFocusPainted(false);       // Removes the focus ring when clicked
            bdRightArrow.setOpaque(false);             // Makes the button background transparent
        }
        bdRightArrow.setBounds((frameW / 2) + 200, frameH / 2, 100, 100);

        bdRightArrow.addActionListener(raClicked ->{
            bdRightArrow.setForeground(Color.gray);{
                bdRightArrow.setBorderPainted(false);      // Removes the border
                bdRightArrow.setContentAreaFilled(false);  // Removes the grey background fill
                bdRightArrow.setFocusPainted(false);       // Removes the focus ring when clicked
                bdRightArrow.setOpaque(false);             // Makes the button background transparent
            }
            bdRightArrow.setBounds((frameW / 2) + 200, (frameH / 2) + 5, 100, 100);

            Timer pressDelay = new Timer(150, pressWait -> {

                bdRightArrow.setForeground(Color.white);{
                    bdRightArrow.setBorderPainted(false);      // Removes the border
                    bdRightArrow.setContentAreaFilled(false);  // Removes the grey background fill
                    bdRightArrow.setFocusPainted(false);       // Removes the focus ring when clicked
                    bdRightArrow.setOpaque(false);             // Makes the button background transparent
                }
                bdRightArrow.setBounds((frameW / 2) + 200, (frameH / 2), 100, 100);

                Timer returnDelay = new Timer(100, returnWait -> {
                    selectedSkin[0]++;

                    // Loop to the last color
                    if (selectedSkin[0] >= skinColors.length) {
                        selectedSkin[0] = 0;
                    }
                    BufferedImage newBd = changeSkinColor(bd, skinColors[selectedSkin[0]]);
                    currentBody = newBd;

                    Image scaledBody = newBd.getScaledInstance(bodyW * 15, bodyH * 15, Image.SCALE_SMOOTH);

                    body.setIcon(new ImageIcon(scaledBody));
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();

            });
            pressDelay.setRepeats(false);
            pressDelay.start();

        });

        // Add Components
        this.add(body);
        this.add(bdLeftArrow);
        this.add(bdRightArrow);

    }
    public BufferedImage getCurrentBody() {
        return currentBody;

    }

}
