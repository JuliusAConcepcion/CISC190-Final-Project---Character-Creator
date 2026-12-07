package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class BackButton extends  JPanel{

    private JFrame frame;

    public BackButton(JFrame frame)
            throws IOException, FontFormatException {

            this.frame = frame;


            this.setLayout(null);

            int frameW = 1200;
            int frameH = 800;

            int midFrameW = frameW / 2;
            int midFrameH = frameH / 2;

            //Font Import
            Font Silkscreen = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new File("fonts/Silkscreen-bold.ttf")
            ).deriveFont(30f);

            //Button
            ImageIcon backBut = new ImageIcon("pics/Button.png");
            int ButtonW = 81;
            int ButtonH = 28;
            Image backButScale = backBut.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
            ImageIcon backButScaled = new ImageIcon(backButScale);
            JLabel backText = new JLabel("Back");
            backText.setFont(Silkscreen);
            backText.setForeground(Color.WHITE);
            backText.setHorizontalAlignment(SwingConstants.CENTER);
            backText.setVerticalAlignment(SwingConstants.CENTER);

            //ButtonPressed
            ImageIcon backButP = new ImageIcon("pics/ButtonPressed.png");
            Image backButScaleP = backButP.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
            ImageIcon backButScaledP = new ImageIcon(backButScaleP);

            JButton backButton = new JButton(backButScaled);{
                backButton.setBorderPainted(false);      // Removes the border
                backButton.setContentAreaFilled(false);  // Removes the grey background fill
                backButton.setFocusPainted(false);       // Removes the focus ring when clicked
                backButton.setOpaque(false);             // Makes the button background transparent
                this.setBorder(null);
            }
            backButton.setBounds(0, 0, ButtonW * 2, ButtonH * 2);
            backText.setBounds(0, - 5, ButtonW * 2, ButtonH * 2);

            backButton.addActionListener(e -> {

                backButton.setIcon(backButScaledP);
                backText.setBounds(0, 0, ButtonW * 2, ButtonH * 2);


                Timer pressDelay = new Timer(150, pressWait -> {

                    // Spring button back up
                    backButton.setIcon(backButScaled);
                    backText.setBounds(0,  - 5, ButtonW * 2, ButtonH * 2);

                    // Wait another moment before changing screens
                    Timer returnDelay = new Timer(100, returnWait -> {

                            try {
                                frame.setContentPane(new StartMenu(this.frame));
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
            this.add(backText);
            this.add(backButton);

            this.setVisible(true);

        }

}

