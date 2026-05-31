package main;

import controls.KeyHandler;
import controls.MouseHandler;
import entity.Player;
import utility.UImage;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel implements Runnable {

    // SCREEN
    private final Dimension screen =  Toolkit.getDefaultToolkit().getScreenSize();
    public int screenWidth = screen.width;
    public int screenHeight = screen.height;

    // TICK SPEED
    public int TICK = 60;

    // SETTINGS
    public final KeyHandler key = new KeyHandler();
    public final MouseHandler mouse = new MouseHandler();
    Thread gameThread;
    BufferedImage tempScreen;
    Graphics2D g2;

    // ENTITIES
    public Player player;

    public void setupClass() {

        player = new Player(this, g2);
    }



    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.addKeyListener(key);
        this.addMouseListener(mouse);
        this.addMouseMotionListener(mouse);
        this.addMouseWheelListener(mouse);
    }

    public void setupGame() {

        tempScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        g2 = (Graphics2D) tempScreen.getGraphics();

        setupClass();
    }

    public void startThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    // DO NOT TOUCH!!!!!!!!!!!!!!!!!!!!!!!
    @Override
    public void run() {
        double drawInterval = 1000000000.0 / TICK;
        double delta = 0;
        long lastTime = System.nanoTime();

        while (gameThread != null) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                g2.setColor(Color.BLACK);
                g2.fillRect(0, 0, getWidth(), getHeight());
                draw();
                drawOnScreen();
                delta--;
            }
        }
    }
    // DO NOT TOUCH!!!!!!!!!!!!!!!!!!!!!!!!

    // YOU CAN ADD UPDATES TO THE DRAW ITSELF, BUT IT IS BETTER TO DO IT SEPARATELY
    public void update() {

        player.update();
    }

    // EVERY DRAW CALL GOES HERE
    public void draw() {

        player.draw();
    }

    private void drawOnScreen() {
        Graphics g = getGraphics();
        g.drawImage(tempScreen, 0, 0, screenWidth, screenHeight, null);
        g.dispose();
    }
}
