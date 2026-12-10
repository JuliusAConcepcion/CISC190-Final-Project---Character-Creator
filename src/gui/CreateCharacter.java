package gui;
import character.GameCharacter;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static gui.Recolor.changeSkinColor;

public class CreateCharacter extends  JPanel{
    String name = "";
    GameCharacter character = new GameCharacter();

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
        playerName.setBounds(0,-50,frameW,200);{
            playerName.setFont(Silkscreen);
            playerName.setForeground(Color.WHITE);
            playerName.setHorizontalAlignment(SwingConstants.CENTER);
            playerName.setVerticalAlignment(SwingConstants.CENTER);
        }

        //Done Button
        ImageIcon doneBut = new ImageIcon("pics/Button.png");
        int ButtonW = 81;
        int ButtonH = 28;
        Image doneButScale = doneBut.getImage().getScaledInstance(ButtonW * 2, ButtonH * 2, Image.SCALE_SMOOTH);
        ImageIcon doneButScaled = new ImageIcon(doneButScale);
        JLabel doneText = new JLabel("Done");{
            doneText.setFont(Silkscreen);
            doneText.setForeground(Color.WHITE);
            doneText.setHorizontalAlignment(SwingConstants.CENTER);
            doneText.setVerticalAlignment(SwingConstants.CENTER);
        }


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

        // Stats
        int statYstart = 100;
        int statButX = 125;
        JLabel dmgL = new JLabel(    "Damage:  " + character.dmg);{
            dmgL.setFont(Silkscreen.deriveFont(18f));
            dmgL.setForeground(Color.WHITE);
            dmgL.setBounds(10, statYstart+10, 300, 40);
            dmgL.setVisible(false);
        }
        JButton dmgB = new JButton("+");{
            dmgB.setFont(Silkscreen.deriveFont(18f));
            dmgB.setForeground(Color.WHITE);
            dmgB.setBounds(statButX+10, statYstart+10, 100, 40);
            dmgB.setBorderPainted(false);      // Removes the border
            dmgB.setContentAreaFilled(false);  // Removes the grey background fill
            dmgB.setFocusPainted(false);       // Removes the focus ring when clicked
            dmgB.setOpaque(false);
            dmgB.setVisible(false);
        }
        JLabel healthL = new JLabel( "Health:   " + character.health);{
            healthL.setFont(Silkscreen.deriveFont(18f));
            healthL.setForeground(Color.WHITE);
            healthL.setBounds(10, statYstart+50, 300, 40);
            healthL.setVisible(false);
        }
        JButton healthB = new JButton("+");{
            healthB.setFont(Silkscreen.deriveFont(18f));
            healthB.setForeground(Color.WHITE);
            healthB.setBounds(statButX+10, statYstart+50, 100, 40);
            healthB.setBorderPainted(false);
            healthB.setContentAreaFilled(false);
            healthB.setFocusPainted(false);
            healthB.setOpaque(false);
            healthB.setVisible(false);
        }
        JLabel staminaL = new JLabel("Stamina: " + character.stamina);{
            staminaL.setFont(Silkscreen.deriveFont(18f));
            staminaL.setForeground(Color.WHITE);
            staminaL.setBounds(10, statYstart+90, 300, 40);
            staminaL.setVisible(false);
        }
        JButton staminaB = new JButton("+");{
            staminaB.setFont(Silkscreen.deriveFont(18f));
            staminaB.setForeground(Color.WHITE);
            staminaB.setBounds(statButX+10, statYstart+90, 100, 40);
            staminaB.setBorderPainted(false);
            staminaB.setContentAreaFilled(false);
            staminaB.setFocusPainted(false);
            staminaB.setOpaque(false);
            staminaB.setVisible(false);
        }
        JLabel manaL = new JLabel(   "Mana:     " + character.mana);{
            manaL.setFont(Silkscreen.deriveFont(18f));
            manaL.setForeground(Color.WHITE);
            manaL.setBounds(10, statYstart+130, 300, 40);
            manaL.setVisible(false);
        }
        JButton manaB = new JButton("+");{
            manaB.setFont(Silkscreen.deriveFont(18f));
            manaB.setForeground(Color.WHITE);
            manaB.setBounds(statButX+10, statYstart+130, 100, 40);
            manaB.setBorderPainted(false);
            manaB.setContentAreaFilled(false);
            manaB.setFocusPainted(false);
            manaB.setOpaque(false);
            manaB.setVisible(false);
        }
        JLabel speedL = new JLabel(  "Speed:    " + character.speed);{
            speedL.setFont(Silkscreen.deriveFont(18f));
            speedL.setForeground(Color.WHITE);
            speedL.setBounds(10, statYstart+170, 300, 40);
            speedL.setVisible(false);
        }
        JButton speedB = new JButton("+");{
            speedB.setFont(Silkscreen.deriveFont(18f));
            speedB.setForeground(Color.WHITE);
            speedB.setBounds(statButX+10, statYstart+170, 100, 40);
            speedB.setBorderPainted(false);
            speedB.setContentAreaFilled(false);
            speedB.setFocusPainted(false);
            speedB.setOpaque(false);
            speedB.setVisible(false);
        }
        JLabel pointsL = new JLabel( "Points:  " + character.extraPoints);{
            pointsL.setFont(Silkscreen.deriveFont(18f));
            pointsL.setForeground(Color.WHITE);
            pointsL.setBounds(10, statYstart+210, 300, 40);
            pointsL.setVisible(false);
        }

        dmgB.addActionListener(dmgBClicked -> {
            dmgB.setForeground(Color.gray);
            dmgB.setBounds(statButX+10, (statYstart+10) + 5, 100, 40);

            Timer pressDelay = new Timer(150, pressWait -> {

                dmgB.setForeground(Color.white);
                dmgB.setBounds(statButX+10, statYstart+10, 100, 40);

                Timer returnDelay = new Timer(100, returnWait -> {
                    if (character.addPoint("damage")) {
                        dmgL.setText("Damage:  " + character.dmg);
                        pointsL.setText("Points:  " + character.extraPoints);
                    }
                    this.repaint();

                });
                returnDelay.setRepeats(false);
                returnDelay.start();
            });
            pressDelay.setRepeats(false);
            pressDelay.start();
        });
        healthB.addActionListener(healthBClicked -> {
            healthB.setForeground(Color.gray);
            healthB.setBounds(statButX+10, statYstart+50+5, 100, 40);

            Timer pressDelay = new Timer(150, pressWait -> {
                healthB.setForeground(Color.white);
                healthB.setBounds(statButX+10, statYstart+50, 100, 40);

                Timer returnDelay = new Timer(100, returnWait -> {
                    if (character.addPoint("health")) {
                        healthL.setText("Health:   " + character.health);
                        pointsL.setText("Points:  " + character.extraPoints);
                    }
                    this.repaint();
                });

                returnDelay.setRepeats(false);
                returnDelay.start();
            });

            pressDelay.setRepeats(false);
            pressDelay.start();
        });
        staminaB.addActionListener(staminaBClicked -> {
            staminaB.setForeground(Color.gray);
            staminaB.setBounds(statButX+10, statYstart+90+5, 100, 40);

            Timer pressDelay = new Timer(150, pressWait -> {
                staminaB.setForeground(Color.white);
                staminaB.setBounds(statButX+10, statYstart+90, 100, 40);

                Timer returnDelay = new Timer(100, returnWait -> {
                    if (character.addPoint("stamina")) {
                        staminaL.setText("Stamina: " + character.stamina);
                        pointsL.setText("Points:  " + character.extraPoints);
                    }
                    this.repaint();
                });

                returnDelay.setRepeats(false);
                returnDelay.start();
            });

            pressDelay.setRepeats(false);
            pressDelay.start();
        });
        manaB.addActionListener(manaBClicked -> {
            manaB.setForeground(Color.gray);
            manaB.setBounds(statButX+10, statYstart+130+5, 100, 40);

            Timer pressDelay = new Timer(150, pressWait -> {
                manaB.setForeground(Color.white);
                manaB.setBounds(statButX+10, statYstart+130, 100, 40);

                Timer returnDelay = new Timer(100, returnWait -> {
                    if (character.addPoint("mana")) {
                        manaL.setText("Mana:     " + character.mana);
                        pointsL.setText("Points:  " + character.extraPoints);
                    }
                    this.repaint();
                });

                returnDelay.setRepeats(false);
                returnDelay.start();
            });

            pressDelay.setRepeats(false);
            pressDelay.start();
        });
        speedB.addActionListener(speedBClicked -> {
            speedB.setForeground(Color.gray);
            speedB.setBounds(statButX+10, statYstart+170+5, 100, 40);

            Timer pressDelay = new Timer(150, pressWait -> {
                speedB.setForeground(Color.white);
                speedB.setBounds(statButX+10, statYstart+170, 100, 40);

                Timer returnDelay = new Timer(100, returnWait -> {
                    if (character.addPoint("speed")) {
                        speedL.setText("Speed:    " + character.speed);
                        pointsL.setText("Points:  " + character.extraPoints);
                    }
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
        save.setBounds(0, 0, frameW, frameH);
        save.setOpaque(false);
        save.setVisible(false);

        //Choose Role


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
                sys.SaveCharacter.saveStats(name,character);

            } catch (IOException ex) {
                System.out.println("Save Error");
            }

        });

        doneButton.addActionListener(e -> {

            doneButton.setIcon(doneButScaledP);
            doneText.setBounds(midFrameW - ButtonW, 300, ButtonW * 2, ButtonH * 2);


            Timer pressDelay = new Timer(150, pressWait -> {

                // Spring button back up
                doneButton.setIcon(doneButScaled);
                doneText.setBounds(midFrameW - ButtonW, 300 - 5, ButtonW * 2, ButtonH * 2);

                // Wait before changing screens
                Timer returnDelay = new Timer(100, returnWait -> {

                    name = nameIn.getText();
                    playerName.setText(name);
                    playerName.setVisible(true);

                    save.setVisible(true);

                    this.remove(nameIn);
                    this.remove(askName);
                    this.remove(doneButton);
                    this.remove(doneText);


                    skinChanger.setVisible(true);
                    hairChanger.setVisible(true);
                    eyeChanger.setVisible(true);

                    dmgL.setVisible(true);
                    dmgB.setVisible(true);

                    healthL.setVisible(true);
                    healthB.setVisible(true);

                    staminaL.setVisible(true);
                    staminaB.setVisible(true);

                    manaL.setVisible(true);
                    manaB.setVisible(true);

                    speedL.setVisible(true);
                    speedB.setVisible(true);

                    pointsL.setVisible(true);

                    this.revalidate();
                    this.repaint();

                });

                returnDelay.setRepeats(false);
                returnDelay.start();

            });

            pressDelay.setRepeats(false);
            pressDelay.start();

        });

        this.add(askName);

        this.add(hairChanger);
        this.add(eyeChanger);
        this.add(skinChanger);

        this.add(dmgL);
        this.add(dmgB);

        this.add(healthL);
        this.add(healthB);

        this.add(staminaL);
        this.add(staminaB);

        this.add(manaL);
        this.add(manaB);

        this.add(speedL);
        this.add(speedB);

        this.add(pointsL);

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
