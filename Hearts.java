import java.awt.geom.Ellipse2D;

public class Hearts {

    double x;
    double y;
    double width;
    double height;

    Ellipse2D heart;

    public Hearts(double x, double y) {

        this.x = x;
        this.y = y;

        this.width = 25;
        this.height = 25;

        heart = new Ellipse2D.Double(x, y, width, height);

    }

}
