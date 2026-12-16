import java.awt.geom.Rectangle2D;
import java.util.ArrayList;



public class Enemy { // one row of enemies

    Rectangle2D enemy;
    ArrayList <Enemy> enemies = new ArrayList<>();
    
    double x; // upper left x-coordinate
    double y; // upper left y-coordinate
    double width; // width of the bullet
    double height; // height of the bullet

        public Enemy(Rectangle2D enemy){

            this.width = 30.0; // leave 10 units of space between each enemy in the row
            this.height = 30.0; 

            for (int i = 0; i < Constants.WIDTH / 50; i++){ // 50 units of space between each enemy in the row

                this.x = (i * 50) + 10; // leave 10 units of space on the left side of the screen
                this.y = 50.0; // leave 50 units of space on the top of the screen

                Rectangle2D rect = new Rectangle2D.Double(x, y, width, height);
                this.enemy = rect;

                enemies.add(new Enemy(rect));
            }     
        }
}

