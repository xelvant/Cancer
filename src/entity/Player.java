package entity;

import main.GamePanel;
import utility.Template;
import utility.UImage;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity {

    public Player(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    protected void setDefaults() {
        spritePath = "office";
        posX = 0;
        posY = 0;
        speed = 4;
        animNum = 2;
    }

    protected void getSprites() {

        sprites = new BufferedImage[] {
                uImage.load("cryotheatre", 100, 100)
        };
    }

    public void update() {
        if (key.W || key.S || key.A || key.D) {
            if (key.W) direction = "up";
            if (key.S) direction = "down";
            if (key.A) direction = "left";
            if (key.D) direction = "right";

            movement();
        }
    }

    public void draw() {
        drawImage(sprites[0], posX, posY);
    }
}
