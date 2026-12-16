import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import java.awt.*;
import javax.swing.Timer;
import javax.swing.JPanel;

public class StarrySky extends JPanel {
  
    private ArrayList <Star> Sky = new ArrayList<>();
    private Random random = new Random();    

public StarrySky(int count){

    setBackground(Color.BLACK);

    for (int i = 0; i < count; i++){

        int x = random.nextInt(980);
        int y = random.nextInt(980);
        int width = 1;
        int height = 1;       
        float change = random.nextFloat();
        float brightness = random.nextFloat();
        float speed = (random.nextFloat() * 0.03f) + 0.01f;
        
        Sky.add(new Star(

            x,
            y,
            count,
            width,
            height,
            brightness,
            change,
            speed

        ));

        }

            Timer timer = new Timer(33, new ActionListener() {

        @Override 
        public void actionPerformed(ActionEvent e){

            for (Star s: Sky){
                
                s.brightness += s.brightness_Change;
                s.y += 5;

                if (s.y >= 1000){
                    s.y = random.nextInt(980);
                    s.x = random.nextInt(980);
                }

                if (s.brightness>= 1.0f){
                    s.brightness = 1.0f;
                    s.brightness_Change *= -1;
                }

                else if (s.brightness <= 0.1f){
                    s.brightness = 0.1f;
                    s.brightness_Change *= -1;
                }



            }

            repaint();
        }

        
    });

        timer.start();

    }

    

    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        for (Star s : Sky){

            g2d.setColor(new Color (1.0f, 1.0f, 0.9f,s.brightness));
            g2d.fillOval(s.x, s.y, s.width, s.height);

        }
    }
}
