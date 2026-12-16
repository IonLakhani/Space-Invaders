import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class LevelDisplayController extends JPanel {

    int x;
    int y;
    String title;
    LevelDisplay leveldisplay;

    public LevelDisplayController() {

        this.x = 400;
        this.y = 50;
        this.title = "Level: " + Constants.level;
        leveldisplay = new LevelDisplay(x, y, title);

    }

    public void update() {
        title = "Level: " + Constants.level;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 24));
        g.drawString(title, x, y);

    }

}
