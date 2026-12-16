import java.awt.geom.Rectangle2D;

public class Enemy { // one row of enemies

    Rectangle2D enemy;
    
    double x; // upper left x-coordinate
    double y; // upper left y-coordinate
    double width; // width of the enemy
    double height; // height of the enemy

        public Enemy(double x, double y){

            this.width = 30.0; // leave 10 units of space between each enemy in the row
            this.height = 30.0; 
            this.x = x;
            this.y = y;

                Rectangle2D rect = new Rectangle2D.Double(x, y, width, height);
                this.enemy = rect;
     
        }
}

