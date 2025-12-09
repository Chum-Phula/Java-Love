package ThreadExample;

import javax.swing.*;
import java.awt.*;

public class ThreadPanel extends JPanel implements Runnable {

    int y = 200;
    String text = "Hello World!";
    Font font = new Font("Arial", Font.BOLD, 20);

    public ThreadPanel() {
        new Thread(this).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(font);

        // Get width/height of panel
        int w = getWidth();
        int h = getHeight();

        // Get text size
        FontMetrics fm = g.getFontMetrics();

        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getAscent();

        // CENTER X (horizontal)
        int x = (w - textWidth) / 2;

        // Use your animated y for vertical position
        int drawY = y;

        g.drawString(text, x, drawY);
    }

    @Override
    public void run() {
        while (true) {

            y -= 5;

            if (y < 0) {
                y = getHeight();
            }

            repaint();

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
