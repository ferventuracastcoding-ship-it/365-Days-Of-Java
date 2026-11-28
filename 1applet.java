import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Color;

public class HelloApplet extends Applet {

    public void init() {
        setBackground(Color.BLACK);
    }

    public void paint(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawString("Hello, Java Applet!", 50, 50);

        g.setColor(Color.CYAN);
        g.drawRect(40, 70, 200, 100);

        g.setColor(Color.YELLOW);
        g.fillOval(100, 90, 80, 80);
    }
}
