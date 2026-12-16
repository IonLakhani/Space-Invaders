import javax.swing.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Constants {

    // Canvas Dimensions
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 1000;

    // Target Panel Booleans
    public static boolean targetPanel1;
    public static boolean targetPanel2;
    public static boolean targetPanel3;
    public static boolean targetPanel4;

    // Game Variables
    public static int level;
    public static double time;
    public static double x_position;
    public static double y_position;

    // Panel + Frame
   
    public static JPanel panel = new JPanel();

    public static ArrayList <JPanel> targetPanels = new ArrayList<JPanel> ();
    public static JFrame frame = new JFrame("Space Invaders");
    public static JPanel targetPanelContainer = new JPanel(new GridLayout(4,1));

    // Player Variables
    public static int playerHEIGHT = HEIGHT/50;
    public static int playerWIDTH = WIDTH/50;
    //Player LinkedList

    // Target Variables
    public static int targetHEIGHT = HEIGHT/12;
    public static int targetWIDTH = WIDTH/12;

    //Game Objects
    public static Bullet bullet;
    public static Enemy enemy;


    public static EnemyController enemyController;
    public static PlayerController playerController;
    
    public static Shooter shooter;
    public static Player player;

    public static Timer timer;
  



    // make a static timer for every class to access and use. 
    // This will be used to control the game loop and the speed of the game.

    // make a static object for every single class to access and use. 
    // This will be used to control the game via acess to the same object, its methods, and its attributes.

}
