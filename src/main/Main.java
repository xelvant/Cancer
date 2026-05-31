package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();
        InputStream is = Main.class.getResourceAsStream("/icon.png");
        Image icon;
        try {
            icon = ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        window.setIconImage(icon);

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setUndecorated(true);
        window.setTitle("Cancer");

        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setupGame();
        gamePanel.startThread();
    }
}
