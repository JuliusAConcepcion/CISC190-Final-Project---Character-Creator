package apps;

import gui.CreateCharacter;
import gui.StartMenu;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;


public class Main {
    public static void main(String[] args) throws IOException, FontFormatException {
        JFrame cFrame = new JFrame("Create Your Character!");
        cFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        int frameW = 1200;
        int frameH = 800;
        int midFrameW = frameW / 2;
        int midFrameH = frameH / 2;
        cFrame.setSize(frameW,frameH);
        cFrame.setLayout(null);
        cFrame.setResizable(false);


        cFrame.setContentPane(new StartMenu(cFrame)); //set to StartMenu

        cFrame.setVisible(true);
    }
}