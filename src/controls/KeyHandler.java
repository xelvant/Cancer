package controls;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    // KEYBINDS
    public boolean W, S, A, D, Shift, Ctrl, Space, F;

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) W = true;
        if (code == KeyEvent.VK_S) S = true;
        if (code == KeyEvent.VK_A) A = true;
        if (code == KeyEvent.VK_D) D = true;
        if (code == KeyEvent.VK_SHIFT) Shift = true;
        if (code == KeyEvent.VK_CONTROL) Ctrl = true;
        if (code == KeyEvent.VK_SPACE) Space = true;
        if (code == KeyEvent.VK_F) F = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) W = false;
        if (code == KeyEvent.VK_S) S = false;
        if (code == KeyEvent.VK_A) A = false;
        if (code == KeyEvent.VK_D) D = false;
        if (code == KeyEvent.VK_SHIFT) Shift = false;
        if (code == KeyEvent.VK_CONTROL) Ctrl = false;
        if (code == KeyEvent.VK_SPACE) Space = false;
        if (code == KeyEvent.VK_F) F = false;
    }
}
