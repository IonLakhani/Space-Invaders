import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// find a different way to write the main class;
// write the update methods for the player controller and shooter classes in a way that they can be called in the main class without having to create an instance of the player controller and shooter classes in the main class.
// write the shooter class that allows the player to shoot bullets when the space bar is pressed. 
// The bullets should move upwards and disappear when they reach the top of the screen.
//  The player should be able to shoot multiple bullets at once. 
// The bullets should be represented as small circles that are drawn on the screen.
//  The player should be able to move left and right using the arrow keys. 
// The player should be represented as a rectangle that is drawn on the screen. 
// The player should not be able to move off the screen. 
// The player should start in the middle of the screen at the bottom.
// The player should be able to shoot bullets from the center of the player.

// Create the enemies that move downwards every x amount of time
// if they go past a certain threshold the player loses
// They also shoot bullets at a random time interval within a certain range of time intervals
// they dissapear if they are collided with


public class Main {

    public static void main(String[] args) {


        SwingUtilities.invokeLater(() -> {

            Dimension size = new Dimension(Constants.WIDTH, Constants.HEIGHT);

            // Game panels
            StarrySky sky = new StarrySky(500);
            
            // Every panel needs the same fixed size, or OverlayLayout shrinks it
            for (JPanel p : new JPanel[] { sky, Constants.playerController }) {
                p.setPreferredSize(size);
                p.setMinimumSize(size);
                p.setMaximumSize(size);
            }

            // Only the backdrop is opaque
            Constants.playerController.setOpaque(false);

            // Overlay container: first added = drawn on top
            JPanel container = new JPanel();
            container.setLayout(new OverlayLayout(container));
            container.setBackground(Color.BLACK);
            container.add(Constants.playerController); // top
            container.add(sky);              // bottom

        Constants.timer = new Timer(15, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            Constants.playerController.update(); // update method is the movement of the player
            Constants.shooter.update(); // update method is the movement of the bullets

            container.repaint();
        }
    });

Constants.timer.start();

            // Frame setup (reusing the frame from Constants)
            JFrame frame = Constants.frame;
            frame.setTitle("Starry Sky");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(container);
            frame.pack();                    // sizes the window to fit the container
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Must come after setVisible, or the arrow keys won't register
            Constants.playerController.requestFocusInWindow();
        });
    }
}