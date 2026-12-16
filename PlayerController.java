import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PlayerController extends JPanel implements KeyListener{

    private boolean rightPressed;
    private boolean leftPressed;
    private Timer timer;

    public PlayerController() {

        setFocusable(true);
        addKeyListener(this);

        timer = new Timer(15, new ActionListener() {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (rightPressed) { Constants.player.x += 10; }
            if (leftPressed) { Constants.player.x -= 10; }

            if (Constants.player.x < 0) { Constants.player.x = 0; }
            if (Constants.player.x > 1000 - Constants.player.width) { Constants.player.x = 1000 - Constants.player.width; }

            repaint();

            // edge case: if the player goes off the screen
            // stop their motion
        
        }});

        timer.start();

    }

      @Override
      public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_RIGHT){ rightPressed = true; }
        if (key == KeyEvent.VK_LEFT) { leftPressed = true; }

      }

      @Override
      public void keyReleased(KeyEvent e) {

        this.rightPressed = false;
        this.leftPressed = false;

      }

     @Override
     public void keyTyped(KeyEvent e) {}

    @Override 
        protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);

        Rectangle2D playerCopy = new Rectangle2D.Double(Constants.player.x, Constants.player.y, Constants.player.width, Constants.player.height);
        Constants.player.user = playerCopy;

        g2d.fill(Constants.player.user);
        
        
        }
    
    


}


      
/*

setFocusable(true);
addKeyListener(this);



*/