import java.awt.geom.Rectangle2D;


// player controller will move the player via actionlistener

public class Player{

    // Keep Fields Public for Access in PlayerController 
    Rectangle2D user;

    double x; // upper left x-coordinate
    double y; // upper left y-coordinate
    double width; // width of character
    double height; // height of character

        public Player(){

            this.x = 475.0;
            this.y = 800.0;

            this.width = 80.0;
            this.height = 10.0;

            Rectangle2D rect = new Rectangle2D.Double(x, y, width, height);
            this.user = rect;
                        
        }
}