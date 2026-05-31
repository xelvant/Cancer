package utility;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class UImage {

    Graphics2D g2;
    private final String path;
    public int width, height;

    public UImage(String path) {
        this.path = path;
    }
    public String getPath() {
        return path;
    }
    public BufferedImage load(String name, int width, int height) {
        this.width = width;
        this.height = height;
        return scaleImage(name, width, height, 0);
    }
    public BufferedImage load(String name, int width, int height, int rotation) {
        this.width = width;
        this.height = height;
        return scaleImage(name, width, height, rotation);
    }
    public BufferedImage rotate(BufferedImage image, int pointX, int pointY, int rotation) {
        int diagonal = (int) Math.sqrt(width * width + height * height);
        BufferedImage rotatedImage = new BufferedImage(diagonal, diagonal, image.getType());
        g2 = rotatedImage.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.rotate(Math.toRadians(rotation), pointX, pointY);
        g2.drawImage(image, (diagonal - width) / 2, (diagonal - height) / 2, null);
        g2.dispose();
        return rotatedImage;
    }
    public BufferedImage scaleImage(String name, int width, int height, int rotation) {
        BufferedImage scale = null;
        try {
            BufferedImage scaledImage = ImageIO.read(getClass().getResourceAsStream("/" + path + "/" + name + ".png"));
            int diagonal = (int) Math.sqrt(width * width + height * height);
            scale = new BufferedImage(diagonal, diagonal, scaledImage.getType());
            g2 = scale.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            g2.rotate(Math.toRadians(rotation), diagonal / 2.0, diagonal / 2.0);
            g2.drawImage(scaledImage, 0, 0, width, height, null);
            g2.dispose();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return scale;
    }
}
