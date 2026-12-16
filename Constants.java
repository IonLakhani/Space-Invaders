import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Constants {

    // Canvas Dimensions
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 1000;

    // Panel + Frame

    public static JPanel panel = new JPanel();
    public static JFrame frame = new JFrame();

    // Player Variables
    public static int lives = 3;
    public static int countdown = 35;
    public static int tick = 2000;
    public static double counter = 0;
    public static int ticker = 1;
    public static int tickerTarget = 384;
    public static int countdownSubtract = 1;

    public static int powerUpticker = 1;
    public static int powerUptickerTarget = 400;

    // Player LinkedList

    // Target Variables
    public static int targetHEIGHT = HEIGHT / 12;
    public static int targetWIDTH = WIDTH / 12;

    // Game Objects

    public static EnemyController enemyController = new EnemyController();
    public static PlayerController playerController = new PlayerController();
    public static Text text = new Text();
    public static Player player = new Player();
    public static Shooter shooter = new Shooter();
    public static Timer timer;
    public static HeartsController heartsController = new HeartsController();
    public static ClockController clockController = new ClockController();
    public static PowerUpController powerUpController = new PowerUpController();
    public static LevelDisplayController levelDisplayController = new LevelDisplayController();

    // Collision Variables
    public static ArrayList<Bullet> bulletList = new ArrayList<>();

    // PowerUp Variables
    public static int speed = 12;
    public static int level = 1;
    public static int constantsMod = 180;
}
