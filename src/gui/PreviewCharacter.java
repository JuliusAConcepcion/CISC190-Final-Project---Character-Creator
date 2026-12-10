package gui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class PreviewCharacter extends JPanel {

    private JFrame frame;

    public PreviewCharacter(JFrame frame)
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

        //Ask pick character
        JLabel askCh = new JLabel("Select Character");
        askCh.setFont(Silkscreen);
        askCh.setBounds(0, 0, frameW,200 );
        askCh.setForeground(Color.WHITE);
        askCh.setHorizontalAlignment(SwingConstants.CENTER);
        askCh.setVerticalAlignment(SwingConstants.CENTER);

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
        doneButton.setBounds(midFrameW - ButtonW, 200, ButtonW * 2, ButtonH * 2);
        doneText.setBounds(midFrameW - ButtonW, 200 - 5, ButtonW * 2, ButtonH * 2);

        //dropdown
        JComboBox<String> characterDropdown = new JComboBox<>(
                sys.SaveCharacter.getSavedCharacters()
        );

        characterDropdown.setBounds(midFrameW - 200, 350, 400, 50);
        characterDropdown.setFont(Silkscreen.deriveFont(20f));

        int bodyW = 39;
        int bodyH = 61;

        JLabel characterPreview = new JLabel();
        characterPreview.setBounds((midFrameW / 2) + 5, 0, frameW, frameH);

        JTextArea characterStats = new JTextArea();
        characterStats.setBounds(40, midFrameH - 100, 300, 200);{
            characterStats.setFont(Silkscreen.deriveFont(20f));
            characterStats.setForeground(Color.WHITE);
            characterStats.setOpaque(false);
            characterStats.setEditable(false);
            characterStats.setLineWrap(false);
            characterStats.setVisible(false);
        }


        doneButton.addActionListener(e -> {

            doneButton.setIcon(doneButScaledP);
            doneText.setBounds(midFrameW - ButtonW, 200, ButtonW * 2, ButtonH * 2);

            Timer pressDelay = new Timer(150, pressWait -> {

                // Spring button back up
                doneButton.setIcon(doneButScaled);
                doneText.setBounds(midFrameW - ButtonW, 200 - 5, ButtonW * 2, ButtonH * 2);

                // Wait before changing screens
                Timer returnDelay = new Timer(100, returnWait -> {

                    this.remove(doneButton);
                    this.remove(doneText);
                    this.remove(characterDropdown);

                    String name = (String) characterDropdown.getSelectedItem();

                    askCh.setText(name);

                    if (name != null) {
                        ImageIcon ch = new ImageIcon("saves/" + name + ".png");
                        Image chScaled = ch.getImage().getScaledInstance(bodyW * 15, bodyH * 15, Image.SCALE_SMOOTH);

                        try{
                            Scanner sc = new Scanner(new File("saves/" + name + ".txt"));

                            int counter = 0;
                            String stats = "";
                            while(sc.hasNextLine()){
                                stats += sc.nextLine() + "\n";
                            }
                            characterStats.setText(stats);
                            sc.close();

                        }catch(IOException ex){
                            JOptionPane.showMessageDialog(this, "Could not load character stats!");
                        }

                        characterPreview.setIcon(new ImageIcon(chScaled));
                        characterStats.setVisible(true);
                    }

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

        this.add(askCh);

        this.add(characterPreview);
        this.add(characterStats);

        this.add(characterDropdown);
        this.add(doneText);
        this.add(doneButton);
        this.add(back);
        this.add(bgL);
        this.setVisible(true);


    }
}
