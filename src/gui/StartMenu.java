package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class StartMenu extends JPanel{

    private JFrame frame;

    public StartMenu(JFrame frame)
            throws IOException, FontFormatException {

        this.frame = frame;
        this.setLayout(null);

        int frameW = 1200;
        int frameH = 800;

        int midFrameW = frameW / 2;
        int midFrameH = frameH / 2;

        //Background
        ImageIcon bg = new ImageIcon("pics/Background.png");
        Image bgScale = bg.getImage().getScaledInstance(frameW, frameH, Image.SCALE_SMOOTH);
        ImageIcon bgScaled = new ImageIcon(bgScale);
        JLabel bgL = new JLabel(bgScaled);
        bgL.setBounds(0, 0, frameW, frameH);

        //Font Import
        Font Silkscreen = Font.createFont(
                Font.TRUETYPE_FONT,
                new File("fonts/Silkscreen-bold.ttf")
        ).deriveFont(30f);

        JLabel wel = new JLabel("Welcome!");
        wel.setBounds(0,0,frameW, 200);
        wel.setForeground(Color.WHITE);
        wel.setFont(Silkscreen);
        wel.setFont(Silkscreen.deriveFont(80f));
        wel.setHorizontalAlignment(SwingConstants.CENTER);
        wel.setVerticalAlignment(SwingConstants.CENTER);

        //Create New Character
        //Button
        ImageIcon cncBut = new ImageIcon("pics/Button.png");
        int ButtonW = 81;
        int ButtonH = 28;
        Image cncButScale = cncBut.getImage().getScaledInstance(ButtonW * 8, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon cncButScaled = new ImageIcon(cncButScale);
        JLabel cncText = new JLabel("Create New Character");
        cncText.setFont(Silkscreen);
        cncText.setForeground(Color.WHITE);
        cncText.setHorizontalAlignment(SwingConstants.CENTER);
        cncText.setVerticalAlignment(SwingConstants.CENTER);

        //ButtonPressed
        ImageIcon cncButP = new ImageIcon("pics/ButtonPressed.png");
        Image cncButScaleP = cncButP.getImage().getScaledInstance(ButtonW * 8, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon cncButScaledP = new ImageIcon(cncButScaleP);

        JButton cncButton = new JButton(cncButScaled);{
            cncButton.setBorderPainted(false);      // Removes the border
            cncButton.setContentAreaFilled(false);  // Removes the grey background fill
            cncButton.setFocusPainted(false);       // Removes the focus ring when clicked
            cncButton.setOpaque(false);             // Makes the button background transparent
        }
        cncButton.setBounds(midFrameW / 2, 300, (ButtonW * 8) - 20, ButtonH * 2);
        cncText.setBounds(midFrameW / 2, 300 - 5, (ButtonW * 8) - 20, ButtonH * 2);

        cncButton.addActionListener(e -> {

            cncButton.setIcon(cncButScaledP);
            cncText.setBounds(midFrameW / 2, 300, ButtonW * 8 - 20, ButtonH * 2);

            Timer pressDelay = new Timer(150, pressWait -> {

                // Spring button back up
                cncButton.setIcon(cncButScaled);
                cncText.setBounds(midFrameW / 2, 300 - 5, ButtonW * 8 - 20, ButtonH * 2);

                // Wait another moment before changing screens
                Timer returnDelay = new Timer(100, returnWait -> {

                    try {
                        frame.setContentPane(new CreateCharacter(this.frame));
                        frame.revalidate();
                        frame.repaint();
                    } catch (IOException | FontFormatException ex) {
                        ex.printStackTrace();
                    }

                });

                returnDelay.setRepeats(false);
                returnDelay.start();

            });

            pressDelay.setRepeats(false);
            pressDelay.start();

        });

        //Select Character
        ImageIcon scBut = new ImageIcon("pics/Button.png");

        Image scButScale = scBut.getImage().getScaledInstance(ButtonW * 8, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon scButScaled = new ImageIcon(scButScale);
        JLabel scText = new JLabel("Preview Character");
        scText.setFont(Silkscreen);
        scText.setForeground(Color.WHITE);
        scText.setHorizontalAlignment(SwingConstants.CENTER);
        scText.setVerticalAlignment(SwingConstants.CENTER);

        //ButtonPressed
        ImageIcon scButP = new ImageIcon("pics/ButtonPressed.png");
        Image scButScaleP = scButP.getImage().getScaledInstance(ButtonW * 8, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon scButScaledP = new ImageIcon(scButScaleP);

        JButton scButton = new JButton(scButScaled);{
            scButton.setBorderPainted(false);      // Removes the border
            scButton.setContentAreaFilled(false);  // Removes the grey background fill
            scButton.setFocusPainted(false);       // Removes the focus ring when clicked
            scButton.setOpaque(false);             // Makes the button background transparent
        }
        scButton.setBounds(midFrameW / 2, 400, (ButtonW * 8) - 20, ButtonH * 2);
        scText.setBounds(midFrameW / 2, 400 - 5, (ButtonW * 8) - 20, ButtonH * 2);

        scButton.addActionListener(e -> {

            scButton.setIcon(scButScaledP);
            scText.setBounds(midFrameW / 2, 400, ButtonW * 8 - 20, ButtonH * 2);

            Timer pressDelay = new Timer(150, pressWait -> {

                // Spring button back up
                scButton.setIcon(scButScaled);
                scText.setBounds(midFrameW / 2, 400 - 5, ButtonW * 8 - 20, ButtonH * 2);

                // Wait another moment before changing screens
                Timer returnDelay = new Timer(100, returnWait -> {

                    try {
                        frame.setContentPane(new PreviewCharacter(this.frame));
                        frame.revalidate();
                        frame.repaint();
                    } catch (IOException | FontFormatException ex) {
                        ex.printStackTrace();
                    }

                });

                returnDelay.setRepeats(false);
                returnDelay.start();

            });

            pressDelay.setRepeats(false);
            pressDelay.start();

        });


        //add to frame
        this.add(cncText);
        this.add(cncButton);
        this.add(scText);
        this.add(scButton);
        this.add(wel);
        this.add(bgL);

        this.setVisible(true);

    }
}
