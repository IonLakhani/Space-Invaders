import java.awt.geom.Ellipse2D;

public class Bullet{

    // Keep Fields Public for Access in PlayerController 
    Ellipse2D shot;

    double x; // upper left x-coordinate
    double y; // upper left y-coordinate
    double width; // width of the bullet
    double height; // height of the bullet

        public Bullet(){

            this.x = Constants.player.x + (Constants.player.width / 2) - 2.5; // center the bullet on the player
            this.y = Constants.player.y - Constants.player.height;

            this.width = 5.0;
            this.height = 5.0;

            Ellipse2D ellipse = new Ellipse2D.Double(x, y, width, height);
            this.shot = ellipse;
                        
        }
}