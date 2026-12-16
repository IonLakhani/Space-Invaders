import javax.swing.JPanel;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class PowerUpController extends JPanel {

    ArrayList<String> powerUps = new ArrayList<>();
    ArrayList<PowerUps> upgrades = new ArrayList<>(); // arraylist of all power ups available
    Random random = new Random();

    int x;
    int y;
    int width;
    int height;
    int level;

    public PowerUpController() {

        this.x = random.nextInt(601);
        this.y = random.nextInt(601);

        this.width = 15;
        this.height = 15;

        this.level = 3;

        powerUps.add("speed boost");
        powerUps.add("extra life");
        powerUps.add("faster shooting speed");

    }

    int d = 0;

    public void update() {

        // create a new powerUp every six seconds
        if (Constants.powerUpticker == Constants.powerUptickerTarget) {

            int index = random.nextInt(powerUps.size());
            Constants.powerUpticker = 1;
            upgrades.add(new PowerUps(random.nextInt(601), random.nextInt(601), powerUps.get(index)));

        }

        // if they intersect the player activate the powerup
        for (int i = 0; i < upgrades.size(); i++) {
            Rectangle2D hitbox = new Rectangle2D.Double(upgrades.get(i).x, upgrades.get(i).y, upgrades.get(i).width,
                    upgrades.get(i).height);
            Rectangle2D playerBox = new Rectangle2D.Double(Constants.player.x, Constants.player.y,
                    Constants.player.width, Constants.player.height);

            if (hitbox.intersects(playerBox)) {

                d++;

                if (upgrades.get(i).type == "speed boost") {
                    Constants.speed = 13;
                }

                if (upgrades.get(i).type == "extra life") {
                    Constants.lives++;
                }

                if (upgrades.get(i).type == "faster shooting speed") {
                    Constants.countdownSubtract += 1;
                }

                upgrades.remove(i);
            }

        }

        // moving the circle randomly
        for (int i = 0; i < upgrades.size(); i++) {

            int direction = random.nextInt(2) * 2 - 1;
            int translationX = random.nextInt(5);
            int translationY = random.nextInt(5);

            upgrades.get(i).x += (translationX * direction);
            direction = random.nextInt(2) * 2 - 1;
            upgrades.get(i).y += (translationY);

        }

    }

    // Painting the powerups
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLUE);

        for (int i = 0; i < upgrades.size(); i++) {

            Ellipse2D powerUp = new Ellipse2D.Double(upgrades.get(i).x, upgrades.get(i).y, 15, 15);
            g2d.fill(powerUp);

        }

        g2d.setColor(Color.WHITE);
        for (int i = 0; i < d; i++) {

            Ellipse2D markerBorder = new Ellipse2D.Double(46 + i * 50, 46, 28, 28);
            g2d.fill(markerBorder);

        }

        g2d.setColor(Color.BLUE);
        for (int i = 0; i < d; i++) {

            Ellipse2D marker = new Ellipse2D.Double(49 + i * 50, 49, 22, 22);
            g2d.fill(marker);

        }
    }
}
