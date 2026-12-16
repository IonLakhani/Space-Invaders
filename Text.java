import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

public class Text extends JPanel {

    static boolean levelPassed; // should be called if all of the enemies are defeated;
    static boolean victory; // if you pass three levels;
    static boolean defeat; // if you get hit three times by a bullet;

    static String message;

    static int x;
    static int y;

    public Text() {

        Text.levelPassed = false;
        Text.victory = false;
        Text.defeat = false;

        Text.message = "";

        Text.x = 10;
        Text.y = 400;

        setOpaque(false);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString(Text.message, x, y);
    }

    public void update() {

        if (Text.victory && Text.levelPassed) {

            message = "Victory";
            Constants.level = 4;

            if (Text.x == Constants.WIDTH) {

                Text.message = "";
                Text.x = 10;
                Text.victory = false;
                Text.levelPassed = false;
                Constants.level = 4;

            }
        }

        else if (Text.levelPassed) {

            message = "Level Cleared!";
            Constants.tick -= 150;
            Constants.speed -= 3;
            EnemyController.enemies = Constants.enemyController.reset(EnemyController.enemies);
            Constants.level++;
            Constants.constantsMod -= 10;

            // resetting the enemies
            // when levelPassed
            // clear the bulletList
            // refill the enemies

            if (Text.x == Constants.WIDTH) {

                Text.message = ""; // reset text + position + boolean values;
                Text.x = 10;
                Text.levelPassed = false;
                // call the reinitialize enemies method;

            }
        }

        else if (Text.defeat) {

            message = "You Lost!";
            Constants.level = 0;

            if (Text.x == Constants.WIDTH) {

                Text.message = "";
                Text.x = 10;
                Text.defeat = false;
                Constants.timer.stop();

            }
        }

        if (Text.x != Constants.WIDTH) {
            Text.x += 10;
        } // Iterates the text off the screen

    }
}
