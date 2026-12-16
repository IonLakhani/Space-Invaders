import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

public class ClockController extends JPanel {

    int x;
    int y;
    String time;
    Clock clock;

    private final long startTime = System.currentTimeMillis();

    public ClockController() {

        clock = new Clock();
        this.x = 750;
        this.y = 750;
        this.time = "0";

    } // fix clock error

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 24));
        g.drawString(time, x, y);

    }

    public void update() {

        long elapsed = System.currentTimeMillis() - startTime;
        elapsed = elapsed / 1000;

        long min = elapsed / 60;
        long sec = elapsed % 60;

        time = min + ":" + sec;

    }

}
