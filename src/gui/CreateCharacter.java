package gui;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static gui.Recolor.changeSkinColor;

public class CreateCharacter extends  JPanel{
    String name = "";

    private JFrame frame;

    public CreateCharacter(JFrame frame)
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
        bgL.setBounds(0, 0, frameW,frameH );

        //User Input Name
        JTextField nameIn = new JTextField(20);
        JLabel askName = new JLabel("Enter Your Character's Name");
        //Font Import
        Font Silkscreen = Font.createFont(
                Font.TRUETYPE_FONT,
                new File("fonts/Silkscreen-bold.ttf")
        ).deriveFont(30f);
        askName.setFont(Silkscreen);
        nameIn.setFont(Silkscreen);

        askName.setBounds(0, 0, frameW,200 );
        askName.setForeground(Color.WHITE);
        askName.setHorizontalAlignment(SwingConstants.CENTER);
        askName.setVerticalAlignment(SwingConstants.CENTER);
        nameIn.setBounds(midFrameW - 200, 200, 400, 40);
        nameIn.setHorizontalAlignment(JTextField.CENTER);
        nameIn.setForeground(Color.black);

        //Sets playerName
        JLabel playerName = new JLabel();
        playerName.setBounds(0,-50,frameW,200);
        playerName.setFont(Silkscreen);
        playerName.setForeground(Color.WHITE);
        playerName.setHorizontalAlignment(SwingConstants.CENTER);
        playerName.setVerticalAlignment(SwingConstants.CENTER);

        //Done Button
        ImageIcon doneBut = new ImageIcon("pics/Button.png");
        int ButtonW = 81;
        int ButtonH = 28;
        Image doneButScale = doneBut.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon doneButScaled = new ImageIcon(doneButScale);
        JLabel doneText = new JLabel("Done");
        doneText.setFont(Silkscreen);
        doneText.setForeground(Color.WHITE);
        doneText.setHorizontalAlignment(SwingConstants.CENTER);
        doneText.setVerticalAlignment(SwingConstants.CENTER);


        //ButtonPressed
        ImageIcon doneButP = new ImageIcon("pics/ButtonPressed.png");
        Image doneButScaleP = doneButP.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon doneButScaledP = new ImageIcon(doneButScaleP);

        JButton doneButton = new JButton(doneButScaled);{
            doneButton.setBorderPainted(false);      // Removes the border
            doneButton.setContentAreaFilled(false);  // Removes the grey background fill
            doneButton.setFocusPainted(false);       // Removes the focus ring when clicked
            doneButton.setOpaque(false);             // Makes the button background transparent
        }
        doneButton.setBounds(midFrameW - ButtonW, 300, ButtonW * 2, ButtonH * 2);
        doneText.setBounds(midFrameW - ButtonW, 300 - 5, ButtonW * 2, ButtonH * 2);

        //Create Character Screen
        //skinChanger
        SkinColorChanger skinChanger = new SkinColorChanger(this.frame);
        skinChanger.setBounds(0, 0, frameW, frameH);
        skinChanger.setVisible(false);

        //hairChanger
        HairChanger hairChanger = new HairChanger(this.frame);
        hairChanger.setBounds(0,0,frameW,frameH);
        hairChanger.setVisible(false);

        //eyeChanger
        EyeChanger eyeChanger = new EyeChanger(this.frame);
        eyeChanger.setBounds(0,0,frameW,frameH);
        eyeChanger.setVisible(false);

        doneButton.addActionListener(e -> {

            doneButton.setIcon(doneButScaledP);
            doneText.setBounds(midFrameW - ButtonW, 300, ButtonW * 2, ButtonH * 2);


            Timer pressDelay = new Timer(150, pressWait -> {

                // Spring button back up
                doneButton.setIcon(doneButScaled);
                doneText.setBounds(midFrameW - ButtonW, 300 - 5, ButtonW * 2, ButtonH * 2);

                // Wait another moment before changing screens
                Timer returnDelay = new Timer(100, returnWait -> {

                    name = nameIn.getText();
                    playerName.setText(name);
                    playerName.setVisible(true);

                    this.remove(nameIn);
                    this.remove(askName);
                    this.remove(doneButton);
                    this.remove(doneText);


                    skinChanger.setVisible(true);
                    hairChanger.setVisible(true);
                    eyeChanger.setVisible(true);

                    this.revalidate();
                    this.repaint();

                });

                returnDelay.setRepeats(false);
                returnDelay.start();

            });

            pressDelay.setRepeats(false);
            pressDelay.start();

        });

        //BackButton
        BackButton back = new BackButton(this.frame);
        back.setBounds(50, frameH - 150, ButtonW * 2, ButtonH * 2);
        back.setOpaque(false);

        //saveButton
        SaveButton save = new SaveButton(this.frame);
        save.setBounds((frameW - ButtonW * 2) - 50, frameH - 150, ButtonW * 2, ButtonH * 2);
        save.setOpaque(false);
        save.setSaveAction(() -> {

            try {

                BufferedImage body = skinChanger.getCurrentBody();
                BufferedImage hair = hairChanger.getCurrentHair();
                BufferedImage eyes = eyeChanger.getCurrentEyes();

                BufferedImage combined = new BufferedImage(body.getWidth(), body.getHeight(), BufferedImage.TYPE_INT_ARGB);

                Graphics2D g2 = combined.createGraphics();

                g2.drawImage(body, 0, 0, null);
                g2.drawImage(hair, 0, 0, null);
                g2.drawImage(eyes, 0, 0, null);

                g2.dispose();

                sys.SaveCharacter.saveImage(combined, name);

            } catch (IOException ex) {
                ex.printStackTrace();
            }

        });

        this.add(askName);

        this.add(hairChanger);
        this.add(eyeChanger);
        this.add(skinChanger);

        this.add(back);
        this.add(save);
        this.add(nameIn);
        this.add(doneText);
        this.add(doneButton);
        this.add(playerName);
        this.add(bgL);

        this.setVisible(true);

    }

}
