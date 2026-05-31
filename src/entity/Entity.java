package entity;

import main.GamePanel;
import utility.Template;

import java.awt.*;

public class Entity extends Template {

    // ATTRIBS
    public int speed;
    public String direction = "down";

    // COUNTERS
    protected int spriteCount = 0;
    protected int spriteNum = 0;
    protected int animNum;


    public Entity(GamePanel gp, Graphics2D g2) {
        super(gp, g2);
    }

    // HELPERS
    protected void movement() {
        if (direction.equals("up")) {
            posY -= speed;
        } if (direction.equals("down")) {
            posY += speed;
        } if (direction.equals("left")) {
            posX -= speed;
        } if (direction.equals("right")) {
            posX += speed;
        }

        spriteCount++;
        if (spriteCount > 7) {
            spriteNum++;
            spriteNum %= animNum;
            spriteCount = 0;
        }
    }
}
