import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Ellipse2D;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Shooter extends JPanel implements KeyListener {

    // Keep Fields Public for Access in PlayerController 
    Bullet bullet = new Bullet();
    Player player = new Player();
    Timer timer;
    boolean spacePressed;

   public Shooter() {

        setFocusable(true);
        addKeyListener(this);
        setOpaque(false); 

        timer = new Timer(15, new ActionListener() {

        @Override
        public void actionPerformed(ActionEvent e) {

    
            if (spacePressed && bullet.y > 0) {

                bullet.y -= 10;
            }

            repaint();

    
        }});

        timer.start();

    }
    
      public void keyPressed(KeyEvent e) {

            if (e.getKeyCode() == KeyEvent.VK_SPACE){
            spacePressed = true;

          }
      }

    public void keyReleased(KeyEvent e) {}

    public void keyTyped(KeyEvent e) {}


      @Override 
        protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.YELLOW);

        Ellipse2D bulletShape = new Ellipse2D.Double(bullet.x, bullet.y, bullet.width, bullet.height);
        bullet.shot = bulletShape;

        g2d.fill(bullet.shot);
    

    
    }
}
