import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.OverlayLayout;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Main {

    // add upgrades

    // make the levels get harder (speed + shooting speed)

    // make the shapes of the enemies complex

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Dimension size = new Dimension(Constants.WIDTH, Constants.HEIGHT);

            StarrySky sky = new StarrySky(500);

            // Give every overlaid panel identical bounds so OverlayLayout keeps them
            // aligned
            JPanel[] gamePanels = {
                    sky,
                    Constants.enemyController,
                    Constants.shooter,
                    Constants.playerController,
                    Constants.text,
                    Constants.clockController,
                    Constants.heartsController,
                    Constants.levelDisplayController,
                    Constants.powerUpController
            };

            for (JPanel panel : gamePanels) {
                panel.setPreferredSize(size);
                panel.setMinimumSize(size);
                panel.setMaximumSize(size);
                panel.setAlignmentX(0f);
                panel.setAlignmentY(0f);

            }

            Constants.enemyController.setOpaque(false);
            Constants.shooter.setOpaque(false);
            Constants.playerController.setOpaque(false);
            Constants.text.setOpaque(false);
            Constants.heartsController.setOpaque(false);
            Constants.clockController.setOpaque(false);
            Constants.levelDisplayController.setOpaque(false);
            Constants.powerUpController.setOpaque(false);

            // OverlayLayout draws earlier components on top of later ones
            JPanel container = new JPanel();
            container.setLayout(new OverlayLayout(container));
            container.setBackground(Color.BLACK);

            container.add(Constants.text);
            container.add(Constants.playerController);
            container.add(Constants.shooter);
            container.add(Constants.enemyController);
            container.add(Constants.clockController);
            container.add(Constants.powerUpController);
            container.add(Constants.heartsController);
            container.add(Constants.levelDisplayController);
            container.add(sky);

            Constants.timer = new Timer(15, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Constants.playerController.update();
                    Constants.shooter.update();
                    Constants.enemyController.update();
                    Constants.text.update();
                    Constants.heartsController.update();
                    Constants.clockController.update();
                    Constants.powerUpController.update();
                    Constants.levelDisplayController.update();

                    container.repaint();

                    Constants.counter++;
                    Constants.powerUpticker++;
                    Constants.countdown -= Constants.countdownSubtract;
                }
            });

            Constants.timer.start();

            JFrame frame = Constants.frame;
            frame.setTitle("Space Invaders");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(container);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Request focus after the frame is visible so keyboard input works
            Constants.playerController.requestFocusInWindow();
        });
    }
}