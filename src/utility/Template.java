package utility;

import controls.KeyHandler;
import controls.MouseHandler;
import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Template {

    // COPY THIS CLASS AND CHANGE THE CONSTRUCTOR NAME

    // EVERY CLASS SHOULD(AT LEAST) CONTAIN THE CONTENTS OF THIS CLASS
    protected String path;

    GamePanel gp;
    KeyHandler key;
    MouseHandler mouse;
    Graphics2D g2;
    UImage uImage;
    public Template(GamePanel gp, Graphics2D g2) { // SELF EXPLANATORY
        this.gp = gp;
        this.g2 = g2;
        this.key = gp.key;
        this.mouse = gp.mouse;

        setPath();
        getSprites();
    }
    public void update() {} // TRY TO KEEP UPDATES HERE
    public void draw() {} // TRY TO KEEP DRAWING HERE
    protected void getSprites() {} // ADD YOUR SPRITES HERE, USE "UImage" CLASS AND CALL "load" TO LOAD AND SCALE AND ROTATE YOUR IMAGES
    protected void drawImage(BufferedImage image, int x, int y) {g2.drawImage(image, x, y, null);} // TO MAKE LIFE EASIER, NO "g2" AND "null" CALL
    // YOU CAN ALSO ROTATE YOUR IMAGE ON THE FLY, JUST MAKE A COUNTER AND CALL "load.(your_image, count)" // THE COUNT IS THE ROTATION IN DEGREES
    protected void setPath() {
        uImage = new UImage(path);
    }
}
