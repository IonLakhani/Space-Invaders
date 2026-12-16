import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import javax.swing.JPanel;

public class Shooter extends JPanel {

    boolean spacePressed; // change to false when it hits an enemy

    public Shooter() {

        setFocusable(true);
        setOpaque(false);

    }

    public void update() {

        if (spacePressed && Constants.countdown <= 0) {

            Constants.bulletList.add(new Bullet());
            Constants.countdown = 28;

        }

        for (int i = 0; i < Constants.bulletList.size(); i++) { // Iterate through the list

            if (Constants.bulletList.get(i).y > 0)
                Constants.bulletList.get(i).y -= 10; // keep it moving

            else
                Constants.bulletList.remove(i);

        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.YELLOW);

        // make for loop to paint all bullets

        for (int i = 0; i < Constants.bulletList.size(); i++) {

            Bullet b = Constants.bulletList.get(i);

            Ellipse2D bulletShape = new Ellipse2D.Double(b.x, b.y, b.width, b.height);
            Constants.bulletList.get(i).shot = bulletShape;

            g2d.fill(Constants.bulletList.get(i).shot);

        }
    }
}
