import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Random;

// need to somehow create new bullets when the player presses space bar, and have them move upwards 
// and disappear when they reach the top of the screen

/*

Bullet firing doesn't reset or spawn properly: Pressing Space sets spacePressed = true, 
which never resets when a bullet hits an enemy or leaves the screen, and keyReleased in Shooter is empty.
Track active bullets in a list (or reset a single bullet's position to the player when fired/hit).

*/
public class EnemyController extends JPanel {

    static Enemy[][] enemies = new Enemy[4][8];
    boolean initialize;

    private double x;
    private double y;

    private int level;
    private boolean levelPassed;
    private int nullCounter;

    private final Random random = new Random();
    private int[] columnTimers = new int[enemies[0].length];

    private ArrayList<Bullet> shots = new ArrayList<>();

    public EnemyController() {

        setOpaque(false);

        this.x = 0.0;
        this.y = 0.0;

        this.level = 1;
        this.levelPassed = false;
        this.nullCounter = 0;

        for (int i = 0; i < enemies.length; i++) {
            this.y += 50.0;
            this.x = 200.0;

            for (int j = 0; j < enemies[i].length; j++) {
                Enemy enemy = new Enemy(this.x, this.y);
                enemies[i][j] = enemy;
                this.x += 80.0;

            }
        }

        for (int j = 0; j < columnTimers.length; j++) {

            columnTimers[j] = 30 + random.nextInt(Constants.tick); // staggered start: 30–119 ticks

        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);

        // paint all of the enemies
        for (int i = 0; i < enemies.length; i++) {
            for (int j = 0; j < enemies[i].length; j++) {

                if (enemies[i][j] == null) {
                    continue;
                } // if the enemy is null, skip it
                Rectangle2D rect = new Rectangle2D.Double(enemies[i][j].x, enemies[i][j].y, enemies[i][j].width,
                        enemies[i][j].height);
                g2d.fill(rect);

            }
        }

        // paint all of the bullets shot
        for (int i = 0; i < shots.size(); i++) {
            Ellipse2D ellipse = new Ellipse2D.Double(shots.get(i).x, shots.get(i).y, shots.get(i).width,
                    shots.get(i).height);
            g2d.fill(ellipse);
        }
    }

    // checks and repaints the enemies based on hits
    public void update() {

        shoot(shots, enemies);
        shift(enemies);

        // call shoot once you have the condition
        nullCounter = 0;

        Enemy[][] hits = collision(EnemyController.enemies);
        EnemyController.enemies = hits;

        for (int i = 0; i < EnemyController.enemies.length; i++) {
            for (int j = 0; j < EnemyController.enemies[i].length; j++) {

                if (EnemyController.enemies[i][j] == null)
                    nullCounter++;

            }
        }

        if (nullCounter == 32) {

            level++;

            levelPassed = true;

            Text.levelPassed = levelPassed;

            reset(EnemyController.enemies);

            if (level == 3) {
                Text.victory = true;
            }

            nullCounter = 0;
        }
    }

    // checks if the bullet has collided with any of the enemies
    public Enemy[][] collision(Enemy[][] e) {

        for (int z = 0; z < Constants.bulletList.size(); z++) { // iterates through the list of bullets
            Bullet b = Constants.bulletList.get(z);

            Rectangle2D bulletBox = new Rectangle2D.Double(b.x, b.y, b.width, b.height);

            for (int i = 0; i < e.length; i++) {
                for (int j = 0; j < e[i].length; j++) {

                    if (e[i][j] == null) {
                        continue;
                    }

                    if (bulletBox.intersects(e[i][j].x, e[i][j].y, e[i][j].width, e[i][j].height)) {
                        e[i][j] = null;
                        Constants.bulletList.remove(z); // remove the bullet that hit the enemy
                        z--; // adjust the index after removal
                        break; // exit the inner loop since the bullet has been removed

                    }
                }
            }
        }
        return e;
    }

    // resets the enemy array
    public Enemy[][] reset(Enemy[][] e) {

        for (int j = 0; j < columnTimers.length; j++) {

            columnTimers[j] = 30 + random.nextInt(Constants.tick);

        }

        double x1 = 200;
        double y1 = 50;

        for (int i = 0; i < enemies.length; i++) {
            y1 += 50.0;
            x1 = 200.0;

            for (int j = 0; j < enemies[i].length; j++) {
                Enemy enemy = new Enemy(x1, y1);
                e[i][j] = enemy;
                x1 += 80.0;

            }
        }

        return (e);

    }

    // shoots bullet from enemies (need condition still)
    // removes lives + bullets if collides with player
    public void shoot(ArrayList<Bullet> shots, Enemy[][] enemies) {

        if (enemies == null || enemies.length == 0 || enemies[0].length == 0) {
            return;
        }

        int cols = enemies[0].length;
        if (columnTimers == null || columnTimers.length != cols) {
            columnTimers = new int[cols];
            for (int j = 0; j < cols; j++) {
                columnTimers[j] = 30 + random.nextInt(90);
            }
        }

        // Only the lowest non-null enemy in each column can fire, on its own timer
        for (int j = 0; j < cols; j++) {
            if (columnTimers[j] > 0) {
                columnTimers[j]--;
                continue;
            }

            Enemy lowestEnemy = null;
            for (int i = enemies.length - 1; i >= 0; i--) {
                if (enemies[i][j] != null) {
                    lowestEnemy = enemies[i][j];
                    break;
                }
            }

            if (lowestEnemy != null) {
                Bullet b = new Bullet();
                b.width = 5.0;
                b.height = 8.0;
                b.x = lowestEnemy.x + (lowestEnemy.width / 2.0) - (b.width / 2.0);
                b.y = lowestEnemy.y + lowestEnemy.height + 2.0;
                b.shot = new Ellipse2D.Double(b.x, b.y, b.width, b.height);
                shots.add(b);
            }

            // Different random interval per column (e.g., 50 to 149 ticks)
            columnTimers[j] = 50 + random.nextInt(100);
        }

        Rectangle2D playerBox = new Rectangle2D.Double(
                Constants.player.x,
                Constants.player.y,
                Constants.player.width,
                Constants.player.height);

        // Move downward, remove off-screen bullets, and check player hits
        for (int i = shots.size() - 1; i >= 0; i--) {
            Bullet b = shots.get(i);
            b.y += 3.0;

            if (b.y >= Constants.HEIGHT || b.y <= 0) {
                shots.remove(i);
                continue;
            }

            Rectangle2D bulletBox = new Rectangle2D.Double(b.x, b.y, b.width, b.height);
            if (bulletBox.intersects(playerBox)) {
                Constants.lives--;
                shots.remove(i);
                if (Constants.lives <= 0) {
                    Text.defeat = true;
                }
            }
        }
    }

    // shift the enemies down
    public void shift(Enemy[][] e) {

        for (int i = 0; i < e.length; i++) {
            for (int j = 0; j < e[i].length; j++) {

                if (Constants.counter % Constants.constantsMod == 0 && e[i][j] != null) {

                    e[i][j].y += 35;
                    Constants.ticker++;

                }

                if (Constants.ticker >= Constants.tickerTarget) {
                    Constants.ticker = 1;
                    Text.defeat = true;

                }
            }

        }
    }

}
