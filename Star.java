public class Star {

    int star_Count;
    int width;
    int height;
    int x;
    int y;
    float brightness;
    float brightness_Change;
    float twinkle_Speed;


    public Star(int x, int y, int star_Count, int star_Height, int star_Width, float brightness, float brightness_Change, float twinkle_Speed){

        this.x = x;
        this.y = y;
        this.star_Count = star_Count;
        this.height = star_Height;
        this.width = star_Width;

        this.brightness = brightness;
        this.brightness_Change = brightness_Change;
        this.twinkle_Speed = twinkle_Speed;

        }
    }
