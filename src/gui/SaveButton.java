package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class SaveButton extends  JPanel{

    private JFrame frame;
    private Runnable saveAction;

    public void setSaveAction(Runnable saveAction) {
        this.saveAction = saveAction;
    }

    public SaveButton(JFrame frame)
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
            ImageIcon saveBut = new ImageIcon("pics/Button.png");
            int ButtonW = 81;
            int ButtonH = 28;
            Image saveButScale = saveBut.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
            ImageIcon backButScaled = new ImageIcon(saveButScale);
            JLabel saveText = new JLabel("Save");
            saveText.setFont(Silkscreen);
            saveText.setForeground(Color.WHITE);
            saveText.setHorizontalAlignment(SwingConstants.CENTER);
            saveText.setVerticalAlignment(SwingConstants.CENTER);

            //ButtonPressed
            ImageIcon saveButP = new ImageIcon("pics/ButtonPressed.png");
            Image saveButScaleP = saveButP.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
            ImageIcon saveButScaledP = new ImageIcon(saveButScaleP);

            JButton saveButton = new JButton(backButScaled);{
                saveButton.setBorderPainted(false);      // Removes the border
                saveButton.setContentAreaFilled(false);  // Removes the grey background fill
                saveButton.setFocusPainted(false);       // Removes the focus ring when clicked
                saveButton.setOpaque(false);             // Makes the button background transparent
                this.setBorder(null);
            }
            saveButton.setBounds(0, 0, ButtonW * 2, ButtonH * 2);
            saveText.setBounds(0, - 5, ButtonW * 2, ButtonH * 2);

            saveButton.addActionListener(e -> {

                saveButton.setIcon(saveButScaledP);
                saveText.setBounds(0, 0, ButtonW * 2, ButtonH * 2);


                Timer pressDelay = new Timer(150, pressWait -> {

                    // Spring button back up
                    saveButton.setIcon(backButScaled);
                    saveText.setBounds(0,  - 5, ButtonW * 2, ButtonH * 2);

                    // Wait another moment before changing screens
                    Timer returnDelay = new Timer(100, returnWait -> {
                        if (saveAction != null) {
                            saveAction.run();
                        }
                        
                    });

                    returnDelay.setRepeats(false);
                    returnDelay.start();

                });

                pressDelay.setRepeats(false);
                pressDelay.start();

            });

            //add to frame
            this.add(saveText);
            this.add(saveButton);

            this.setVisible(true);

        }

}

