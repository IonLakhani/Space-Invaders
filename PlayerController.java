import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class PlayerController extends JPanel implements KeyListener {

  private boolean rightPressed;
  private boolean leftPressed;
  private boolean spacePressed;

  public PlayerController() {

    setFocusable(true);
    addKeyListener(this);
    setOpaque(false);

  }

  public void update() {

    if (rightPressed) {
      if (Constants.player.x < Constants.WIDTH - Constants.player.width) {
        Constants.player.x += Constants.speed;
      }
    }
    if (leftPressed) {
      if (Constants.player.x > 0) {
        Constants.player.x -= Constants.speed;
      }
    }
    if (spacePressed) {
      Constants.shooter.spacePressed = true;
    } else {
      Constants.shooter.spacePressed = false;
    }

  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;
    g2d.setColor(Color.WHITE);

    Rectangle2D playerCopy = new Rectangle2D.Double(Constants.player.x, Constants.player.y, Constants.player.width,
        Constants.player.height);
    Constants.player.user = playerCopy;

    g2d.fill(Constants.player.user);

  }

  @Override
  public void keyPressed(KeyEvent e) {

    int key = e.getKeyCode();
    if (key == KeyEvent.VK_RIGHT) {
      rightPressed = true;
    }
    if (key == KeyEvent.VK_LEFT) {
      leftPressed = true;
    }
    if (key == KeyEvent.VK_SPACE) {
      spacePressed = true;
    }

  }

  @Override
  public void keyReleased(KeyEvent e) {

    int key = e.getKeyCode();
    if (key == KeyEvent.VK_RIGHT) {
      rightPressed = false;
    }
    if (key == KeyEvent.VK_LEFT) {
      leftPressed = false;
    }
    if (key == KeyEvent.VK_SPACE) {
      spacePressed = false;
    }

  }

  @Override
  public void keyTyped(KeyEvent e) {
  }

}