import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;

public class HeartsController extends JPanel {

    ArrayList<Hearts> lives = new ArrayList<>();

    double x;
    double y;

    public HeartsController() {

        this.y = 750;
        this.x = 50;

        for (int i = 0; i < Constants.lives; i++) {
            lives.add(new Hearts(x + i * 50, y));
        }

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);

        for (Hearts h : lives) {
            g2d.fill(new Ellipse2D.Double(h.x - 4, h.y - 4, h.width + 8, h.height + 8));
        }

        g2d.setColor(Color.RED);
        for (int i = 0; i < lives.size(); i++) {
            g2d.fill(lives.get(i).heart);
        }

    }

    public void update() {

        ArrayList<Hearts> livesCopy = new ArrayList<>();

        for (int i = 0; i < Constants.lives; i++) {
            livesCopy.add(new Hearts(x + i * 50, y));
        }

        lives = livesCopy;

    }

}
